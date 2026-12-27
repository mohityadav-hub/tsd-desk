#!/usr/bin/env python3
"""Generate TSD Desk Pro branding (logo + launcher icons) with PIL."""
import math, os
from PIL import Image, ImageDraw, ImageFont, ImageFilter

HERE = os.path.dirname(os.path.abspath(__file__))
RES = os.path.join(HERE, '..', 'decompiled', 'res')
FONT_BOLD = '/system/fonts/DroidSans-Bold.ttf'

TEAL = (45, 212, 191, 255)
TEAL_SOFT = (94, 234, 212, 255)
WHITE = (245, 252, 250, 255)
ORANGE = (255, 107, 0, 255)
ORANGE_LIGHT = (255, 150, 46, 255)
AMBER = (245, 158, 11, 255)


def lerp(c1, c2, t):
    return tuple(int(round(c1[i] + (c2[i] - c1[i]) * t)) for i in range(3))


def gradient_bg(size, top=(14, 59, 50), mid=(7, 35, 31), bottom=(3, 19, 17)):
    im = Image.new('RGBA', (size, size), (0, 0, 0, 0))
    d = ImageDraw.Draw(im)
    for y in range(size):
        t = y / (size - 1)
        if t < 0.5:
            c = lerp(top, mid, t / 0.5)
        else:
            c = lerp(mid, bottom, (t - 0.5) / 0.5)
        d.line([(0, y), (size, y)], fill=c + (255,))
    return im


def vgrad_fill(size, box, mask, top, bottom):
    """Return RGBA layer with a vertical gradient inside mask."""
    w, h = size
    layer = Image.new('RGBA', (w, h), (0, 0, 0, 0))
    grad = Image.new('RGBA', (w, h), (0, 0, 0, 0))
    d = ImageDraw.Draw(grad)
    y0, y1 = box[1], box[3]
    for y in range(y0, y1 + 1):
        t = (y - y0) / max(1, y1 - y0)
        c = lerp(top, bottom, t)
        d.line([(0, y), (w, y)], fill=c + (255,))
    layer.paste(grad, (0, 0), mask)
    return layer


def arc_text(img, text, font, radius, center, color, bottom=False, spacing=0.0):
    """Draw text along a circle. radius/center in pixels of the target image."""
    cx, cy = center
    advs = [font.getlength(ch) for ch in text]
    total = sum(advs) + spacing * (len(text) - 1)
    ang_total = total / radius
    start = -ang_total / 2.0
    cur = 0.0
    for ch, adv in zip(text, advs):
        mid_off = cur + adv / 2.0
        ang = start + mid_off / radius
        if bottom:
            phi = ang
            px = cx + radius * math.sin(phi)
            py = cy + radius * math.cos(phi)
            deg = math.degrees(phi)
        else:
            theta = ang
            px = cx + radius * math.sin(theta)
            py = cy - radius * math.cos(theta)
            deg = -math.degrees(theta)
        # render glyph on temp canvas
        pad = 12
        bb = font.getbbox(ch)
        gw = max(1, bb[2] - bb[0]) + pad * 2
        gh = max(1, bb[3] - bb[1]) + pad * 2
        side = int(max(gw, gh) * 1.45) + 8
        tmp = Image.new('RGBA', (side, side), (0, 0, 0, 0))
        td = ImageDraw.Draw(tmp)
        td.text((side / 2, side / 2), ch, font=font, fill=color, anchor='mm')
        rot = tmp.rotate(deg, resample=Image.BICUBIC, expand=False)
        # account for glyph vertical center offset relative to anchor 'mm' (hhea/2 vs visual)
        img.alpha_composite(rot, (int(round(px - side / 2)), int(round(py - side / 2))))
        cur += adv + spacing


def draw_badge(S=2048):
    """Render the circular badge (transparent outside circle radius 511/1024)."""
    u = S / 1024.0

    def P(v):
        return int(round(v * u))

    def B(x0, y0, x1, y1):
        return [P(x0), P(y0), P(x1), P(y1)]

    img = Image.new('RGBA', (S, S), (0, 0, 0, 0))
    bg = gradient_bg(S)
    mask = Image.new('L', (S, S), 0)
    ImageDraw.Draw(mask).ellipse(B(1, 1, 1023, 1023), fill=255)
    img.paste(bg, (0, 0), mask)
    d = ImageDraw.Draw(img, 'RGBA')

    # rings
    d.ellipse(B(14, 14, 1010, 1010), outline=TEAL, width=P(13))
    d.ellipse(B(52, 52, 972, 972), outline=(240, 252, 248, 230), width=P(5))
    d.ellipse(B(76, 76, 948, 948), outline=(45, 212, 191, 80), width=P(2.5))

    # arc texts
    top_font = ImageFont.truetype(FONT_BOLD, P(76))
    arc_text(img, 'TSD  •  SSB', top_font, P(394), (P(512), P(512)), WHITE, bottom=False, spacing=P(4))

    bottom_font = ImageFont.truetype(FONT_BOLD, P(92))
    arc_text(img, 'TSD DESK PRO', bottom_font, P(386), (P(512), P(512)), WHITE, bottom=True, spacing=P(3))

    d = ImageDraw.Draw(img, 'RGBA')

    # ---------- lightning bolt ----------
    bolt = [(540, 214), (476, 300), (512, 300), (484, 372), (556, 272), (518, 272), (552, 214)]
    bolt_px = [(P(x), P(y)) for x, y in bolt]
    # soft glow
    glow = Image.new('RGBA', (S, S), (0, 0, 0, 0))
    ImageDraw.Draw(glow).polygon(bolt_px, fill=(45, 212, 191, 170))
    glow = glow.filter(ImageFilter.GaussianBlur(P(7)))
    img.alpha_composite(glow)
    d = ImageDraw.Draw(img, 'RGBA')
    d.polygon(bolt_px, fill=TEAL)
    # bolt highlight
    d.line([(P(540), P(218)), (P(494), P(290))], fill=(180, 250, 240, 200), width=P(4))

    # ---------- train ----------
    # roof gear
    d.rounded_rectangle(B(376, 352, 648, 404), radius=P(18), fill=(16, 54, 47, 255), outline=(45, 212, 191, 140), width=P(4))
    # pantograph / horns
    d.line([(P(408), P(352)), (P(394), P(326)), (P(420), P(326))], fill=(140, 213, 202, 255), width=P(7), joint='curve')
    d.line([(P(616), P(352)), (P(630), P(326)), (P(604), P(326))], fill=(140, 213, 202, 255), width=P(7), joint='curve')
    # roof center lamp
    d.rounded_rectangle(B(488, 360, 536, 384), radius=P(9), fill=(220, 255, 250, 240))
    d.rounded_rectangle(B(498, 366, 526, 378), radius=P(6), fill=TEAL)

    # train body with orange gradient
    body_mask = Image.new('L', (S, S), 0)
    ImageDraw.Draw(body_mask).rounded_rectangle(B(346, 392, 678, 724), radius=P(74), fill=255)
    body = vgrad_fill((S, S), B(346, 392, 678, 724), body_mask, (255, 152, 46), (232, 86, 0))
    img.alpha_composite(body)
    d = ImageDraw.Draw(img, 'RGBA')
    # body side shading (subtle inner stroke)
    d.rounded_rectangle(B(346, 392, 678, 724), radius=P(74), outline=(150, 52, 0, 150), width=P(5))

    # windshield frame
    d.rounded_rectangle(B(372, 420, 652, 596), radius=P(54), fill=(9, 30, 27, 255), outline=(12, 62, 53, 255), width=P(5))
    # windshield glass gradient
    ws_mask = Image.new('L', (S, S), 0)
    ImageDraw.Draw(ws_mask).rounded_rectangle(B(386, 434, 638, 580), radius=P(42), fill=255)
    ws = vgrad_fill((S, S), B(386, 434, 638, 580), ws_mask, (24, 78, 70), (7, 24, 21))
    img.alpha_composite(ws)
    d = ImageDraw.Draw(img, 'RGBA')
    # glass reflection
    refl = Image.new('RGBA', (S, S), (0, 0, 0, 0))
    rd = ImageDraw.Draw(refl)
    rd.polygon([(P(410), P(446)), (P(462), P(440)), (P(420), P(566)), (P(396), P(560))], fill=(255, 255, 255, 34))
    rd.polygon([(P(486), P(440)), (P(510), P(437)), (P(468), P(570)), (P(446), P(570))], fill=(255, 255, 255, 22))
    refl.putalpha(Image.composite(refl.getchannel('A'), Image.new('L', (S, S), 0), ws_mask))
    img.alpha_composite(refl)
    d = ImageDraw.Draw(img, 'RGBA')
    # center divider
    d.line([(P(512), P(434)), (P(512), P(580))], fill=(224, 255, 250, 120), width=P(3))
    # top visor highlight
    d.arc(B(378, 396, 646, 470), 200, 340, fill=(255, 208, 150, 190), width=P(7))

    # headlights (slanted bars with glow)
    left_l = [(P(366), P(618)), (P(432), P(632)), (P(430), P(660)), (P(368), P(642))]
    right_l = [(P(658), P(618)), (P(592), P(632)), (P(594), P(660)), (P(656), P(642))]
    glow2 = Image.new('RGBA', (S, S), (0, 0, 0, 0))
    gd = ImageDraw.Draw(glow2)
    gd.polygon(left_l, fill=(94, 234, 212, 200))
    gd.polygon(right_l, fill=(94, 234, 212, 200))
    glow2 = glow2.filter(ImageFilter.GaussianBlur(P(9)))
    img.alpha_composite(glow2)
    d = ImageDraw.Draw(img, 'RGBA')
    d.polygon(left_l, fill=(230, 255, 250, 255), outline=TEAL)
    d.polygon(right_l, fill=(230, 255, 250, 255), outline=TEAL)
    d.line([(P(378), P(627)), (P(424), P(638))], fill=(255, 255, 255, 255), width=P(6))
    d.line([(P(646), P(627)), (P(600), P(638))], fill=(255, 255, 255, 255), width=P(6))

    # front center emblem / coupler
    d.rounded_rectangle(B(474, 600, 550, 646), radius=P(14), fill=(255, 196, 120, 110))
    d.ellipse(B(494, 610, 530, 640), fill=(255, 244, 224, 255))
    # lower bumper band
    d.rounded_rectangle(B(388, 668, 636, 706), radius=P(16), fill=(196, 68, 0, 255))
    d.line([(P(404), P(687)), (P(620), P(687))], fill=(255, 176, 96, 160), width=P(4))

    # cowcatcher
    cow = [(P(366), P(724)), (P(658), P(724)), (P(692), P(772)), (P(332), P(772))]
    d.polygon(cow, fill=(24, 48, 44, 255), outline=(45, 212, 191, 120))
    for x in range(384, 648, 26):
        d.line([(P(x), P(730)), (P(x + (360 - x) * 0 + 0), P(768))], fill=(70, 120, 112, 160), width=P(3))
    # buffers
    d.ellipse(B(322, 716, 370, 764), fill=(18, 46, 41, 255), outline=TEAL, width=P(5))
    d.ellipse(B(654, 716, 702, 764), fill=(18, 46, 41, 255), outline=TEAL, width=P(5))

    # rails
    d.rounded_rectangle(B(300, 786, 724, 798), radius=P(6), fill=(150, 178, 172, 255))
    d.rounded_rectangle(B(276, 810, 748, 820), radius=P(5), fill=(96, 124, 118, 255))
    # three colored sleepers (like original)
    for i, col in enumerate([ORANGE, TEAL, AMBER]):
        x0 = 464 + i * 38
        d.rounded_rectangle(B(x0, 762, x0 + 28, 778), radius=P(7), fill=col)

    # small glow spots / stars for polish
    for (sx, sy, r, a) in [(140, 512, 5, 110), (884, 512, 5, 110), (512, 176, 4, 0)]:
        if a:
            d.ellipse(B(sx - r, sy - r, sx + r, sy + r), fill=(94, 234, 212, a))

    return img


def rounded_mask(size, radius):
    m = Image.new('L', (size, size), 0)
    ImageDraw.Draw(m).rounded_rectangle([0, 0, size - 1, size - 1], radius=radius, fill=255)
    return m


def circle_mask(size):
    m = Image.new('L', (size, size), 0)
    ImageDraw.Draw(m).ellipse([0, 0, size - 1, size - 1], fill=255)
    return m


def main():
    S = 2048
    badge = draw_badge(S)  # circular badge on transparent, ring radius 500/1024
    os.makedirs(os.path.join(HERE, 'out'), exist_ok=True)

    # 1) master logo 512 (transparent outside circle) for in-app + widget
    logo512 = badge.resize((512, 512), Image.LANCZOS)
    logo512.save(os.path.join(HERE, 'out', 'tsd_desk_logo_512.png'))
    logo512.save(os.path.join(RES, 'drawable-nodpi', 'tsd_desk_logo.png'))

    # 2) adaptive icon foreground 432: transparent, badge centered at 280px
    fg = Image.new('RGBA', (432, 432), (0, 0, 0, 0))
    b280 = badge.resize((280, 280), Image.LANCZOS)
    fg.alpha_composite(b280, ((432 - 280) // 2, (432 - 280) // 2))
    fg.save(os.path.join(RES, 'drawable-nodpi', 'ic_launcher_foreground.png'))

    # 3) legacy/round icons per density
    densities = {'mdpi': 48, 'hdpi': 72, 'xhdpi': 96, 'xxhdpi': 144, 'xxxhdpi': 192}
    bg_full = gradient_bg(1024)
    # round: bg circle + badge scaled to 1024
    round1024 = bg_full.copy()
    round1024.alpha_composite(badge)
    round1024.putalpha(circle_mask(1024))

    # legacy square: bg gradient + badge scaled to 820 centered, rounded-square mask
    sq = bg_full.copy()
    b820 = badge.resize((820, 820), Image.LANCZOS)
    sq.alpha_composite(b820, ((1024 - 820) // 2, (1024 - 820) // 2))
    sq.putalpha(rounded_mask(1024, 230))

    for name, px in densities.items():
        d = os.path.join(RES, 'mipmap-' + name)
        os.makedirs(d, exist_ok=True)
        sq.resize((px, px), Image.LANCZOS).save(os.path.join(d, 'ic_launcher.png'))
        round1024.resize((px, px), Image.LANCZOS).save(os.path.join(d, 'ic_launcher_round.png'))

    # previews
    sq.resize((512, 512), Image.LANCZOS).save(os.path.join(HERE, 'out', 'preview_square_512.png'))
    round1024.resize((512, 512), Image.LANCZOS).save(os.path.join(HERE, 'out', 'preview_round_512.png'))
    badge.resize((1024, 1024), Image.LANCZOS).save(os.path.join(HERE, 'out', 'preview_badge_1024.png'))
    print('done')


if __name__ == '__main__':
    main()
