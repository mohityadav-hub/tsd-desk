package com.mohit.officemsgsorter.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.text.format.DateUtils;
import android.widget.Toast;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.autofill.HintConstants;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DrawerState;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.mohit.officemsgsorter.IncomingChatPayload;
import com.mohit.officemsgsorter.capture.AutoMediaScanner;
import com.mohit.officemsgsorter.capture.DeskAlertNotifier;
import com.mohit.officemsgsorter.rules.ClassificationResult;
import com.mohit.officemsgsorter.rules.CustomKeywordRule;
import com.mohit.officemsgsorter.rules.DeskHelpers;
import com.mohit.officemsgsorter.rules.DutyShift;
import com.mohit.officemsgsorter.rules.ImportSummary;
import com.mohit.officemsgsorter.rules.MainBucket;
import com.mohit.officemsgsorter.rules.SubTypes;
import com.mohit.officemsgsorter.storage.AppPrefs;
import com.mohit.officemsgsorter.storage.BackupAndExportManager;
import com.mohit.officemsgsorter.storage.MessageDao;
import com.mohit.officemsgsorter.storage.SavedMessageEntity;
import com.mohit.officemsgsorter.storage.ThemeMode;
import com.mohit.officemsgsorter.ui.theme.TsdThemeKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u001am\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0007¢\u0006\u0002\u0010\u0012\u001aW\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0002\u0010\u001c\u001a¿\u0003\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020#0%2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020#0%2\u0006\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020#2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010 2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u00012\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020#0%2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00050\u000b2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0002\u0010C\u001a+\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00012\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0002\u0010I\u001aG\u0010J\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u00012\u0006\u0010K\u001a\u00020\u00012\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u00162\b\b\u0002\u0010O\u001a\u00020P2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0004\bQ\u0010R\u001a+\u0010S\u001a\u00020\u00052\u0006\u0010E\u001a\u00020F2\u0006\u0010T\u001a\u00020\u00012\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0002\u0010I\u001aU\u0010U\u001a\u00020\u00052\u0006\u0010V\u001a\u00020\u00012\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u00102\u001a\u00020\u00162\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u00103\u001a\u00020\u00162\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0002\u0010X\u001aq\u0010Y\u001a\u00020\u00052\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010 2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u00012\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020#0%2\u0006\u0010*\u001a\u00020#2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0002\u0010Z\u001a\u001d\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u00012\u0006\u0010]\u001a\u00020#H\u0003¢\u0006\u0002\u0010^\u001a5\u0010_\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u00012\u0006\u0010N\u001a\u00020\u00162\u0006\u0010`\u001a\u00020M2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0004\ba\u0010b\u001a)\u0010c\u001a\u00020\u00052\u0006\u00100\u001a\u0002012\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00050\u000bH\u0003¢\u0006\u0002\u0010d\u001a\u009f\u0002\u0010e\u001a\u00020\u00052\f\u0010f\u001a\b\u0012\u0004\u0012\u00020g0 2\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u00012\f\u0010k\u001a\b\u0012\u0004\u0012\u00020m0l2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020m0l2\u0012\u0010o\u001a\u000e\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00010%2\u0012\u0010p\u001a\u000e\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010q\u001a\u000e\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010r\u001a\u000e\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010u\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010v\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010x\u001a\u000e\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020\u00050\u000bH\u0003¢\u0006\u0002\u0010y\u001a_\u0010z\u001a\u00020\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020#0%2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020#0%2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00050\u000bH\u0003¢\u0006\u0002\u0010{\u001aÁ\u0001\u0010|\u001a\u00020\u00052\u0006\u0010}\u001a\u00020g2\u0006\u0010~\u001a\u00020\u00162\u0006\u0010\u007f\u001a\u00020\u00162\u0007\u0010\u0080\u0001\u001a\u00020\u00012\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0012\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\u0014\b\u0002\u0010u\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0007¢\u0006\u0003\u0010\u0081\u0001\u001a,\u0010\u0082\u0001\u001a\u00020\u00052\u0006\u0010E\u001a\u00020F2\u0007\u0010\u0083\u0001\u001a\u00020\u00012\u0007\u0010\u0084\u0001\u001a\u00020MH\u0003¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001\u001aB\u0010\u0087\u0001\u001a\u00020\u00052\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00012\u0007\u0010\u0088\u0001\u001a\u00020M2\u0007\u0010\u0089\u0001\u001a\u00020M2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001\u001aj\u0010\u008c\u0001\u001a\u00020\u00052\u0007\u0010\u008d\u0001\u001a\u00020\u00012\u0007\u0010\u008e\u0001\u001a\u00020\u00162\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\r\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0003\u0010\u0092\u0001\u001a\u009f\u0004\u0010\u0093\u0001\u001a\u00020\u00052\u0007\u0010\u0094\u0001\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0007\u0010\u0095\u0001\u001a\u00020\u00162\u0007\u0010\u0096\u0001\u001a\u00020\u00162\u0007\u0010\u0097\u0001\u001a\u00020\u00162\u000e\u0010\u0098\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010 2\u0006\u0010*\u001a\u00020#2\u0006\u0010'\u001a\u00020#2\u0006\u0010)\u001a\u00020#2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u000b2\r\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0013\u0010\u009c\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u000b2\r\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0013\u0010\u009e\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\u0014\u0010\u009f\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0099\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\u0014\u0010 \u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0099\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\r\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\t\u0010£\u0001\u001a\u0004\u0018\u00010\u00012\r\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010©\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010®\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0013\u0010°\u0001\u001a\u000e\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020\u00050\u000b2\r\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0003\u0010²\u0001\u001a9\u0010³\u0001\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u00012 \u0010´\u0001\u001a\u001b\u0012\u0005\u0012\u00030µ\u0001\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0003\b¶\u0001¢\u0006\u0003\b·\u0001H\u0003¢\u0006\u0003\u0010¸\u0001\u001aL\u0010¹\u0001\u001a\u00020\u00052\b\u0010º\u0001\u001a\u00030»\u00012\u0006\u0010\u001e\u001a\u00020\u00012\u001a\u0010¼\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00050½\u00012\r\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0003\u0010¾\u0001\u001a'\u0010¿\u0001\u001a\u00020\u00052\u0007\u0010À\u0001\u001a\u00020\u00012\r\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0003\u0010Á\u0001\u001af\u0010Â\u0001\u001a\u00020\u00052\u0007\u0010Ã\u0001\u001a\u00020\u00012\f\u0010f\u001a\b\u0012\u0004\u0012\u00020g0 2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020m0l2\u0012\u0010o\u001a\u000e\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00010%2\r\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\r\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0003\u0010Å\u0001\u001aD\u0010Æ\u0001\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u00012\u0007\u0010Ç\u0001\u001a\u00020\u00012\u0013\u0010¼\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\r\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0003\u0010È\u0001\u001a'\u0010É\u0001\u001a\b\u0012\u0004\u0012\u00020g0 2\r\u0010Ê\u0001\u001a\b\u0012\u0004\u0012\u00020g0 2\u0007\u0010Ã\u0001\u001a\u00020\u0001H\u0002\u001a\u0018\u0010Ë\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010 2\u0007\u0010Ì\u0001\u001a\u00020!H\u0002\u001a\t\u0010Í\u0001\u001a\u00020mH\u0002\u001a\u0012\u0010Î\u0001\u001a\u00020\u00012\u0007\u0010Ï\u0001\u001a\u00020mH\u0002\u001a\u0012\u0010Ð\u0001\u001a\u00020m2\u0007\u0010Ñ\u0001\u001a\u00020\u0001H\u0002\u001a\u0012\u0010Ò\u0001\u001a\u00020\u00012\u0007\u0010Ó\u0001\u001a\u00020mH\u0002\u001a\"\u0010Ô\u0001\u001a\u00020\u00012\u0007\u0010Ñ\u0001\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u0001H\u0002\u001a\"\u0010Õ\u0001\u001a\u00020\u00012\u0007\u0010Ñ\u0001\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u0001H\u0002\u001a\u0013\u0010Ö\u0001\u001a\u00030×\u00012\u0007\u0010Ø\u0001\u001a\u00020\u0001H\u0002\u001a\u001f\u0010Ù\u0001\u001a\u00020\u00012\u0006\u0010\\\u001a\u00020\u00012\f\u0010f\u001a\b\u0012\u0004\u0012\u00020g0 H\u0002\u001a\u0012\u0010Ú\u0001\u001a\u00020\u00012\u0007\u0010Ï\u0001\u001a\u00020mH\u0002\u001a\u001c\u0010Û\u0001\u001a\u00020\u00052\b\u0010Ü\u0001\u001a\u00030Ý\u00012\u0007\u0010\u0083\u0001\u001a\u00020\u0001H\u0002\u001a\u001c\u0010Þ\u0001\u001a\u00020\u00052\b\u0010Ü\u0001\u001a\u00030Ý\u00012\u0007\u0010ß\u0001\u001a\u00020\u0001H\u0002\u001a\u001c\u0010à\u0001\u001a\u00020\u00052\b\u0010Ü\u0001\u001a\u00030Ý\u00012\u0007\u0010\u0083\u0001\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006á\u0001²\u0006\u0011\u0010Ê\u0001\u001a\b\u0012\u0004\u0012\u00020g0 X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020#X\u008a\u008e\u0002²\u0006\u000b\u0010â\u0001\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010V\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\r\u0010ã\u0001\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u000201X\u008a\u008e\u0002²\u0006\u000b\u0010ä\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u0010\u0010k\u001a\b\u0012\u0004\u0012\u00020m0lX\u008a\u008e\u0002²\u0006\u0010\u0010n\u001a\b\u0012\u0004\u0012\u00020m0lX\u008a\u008e\u0002²\u0006\u0016\u0010o\u001a\u000e\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00010%X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\u0012\u0010\u0098\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010 X\u008a\u008e\u0002²\u0006\u000b\u0010\u0096\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010\u0097\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u0017\u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020m0%X\u008a\u008e\u0002²\u0006\r\u0010£\u0001\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010æ\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010\u0095\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010ç\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010è\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010é\u0001\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\r\u0010ê\u0001\u001a\u0004\u0018\u00010gX\u008a\u008e\u0002²\u0006\u000e\u0010ë\u0001\u001a\u0005\u0018\u00010ì\u0001X\u008a\u008e\u0002²\u0006\r\u0010í\u0001\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\r\u0010î\u0001\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\r\u0010ï\u0001\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\r\u0010ð\u0001\u001a\u0004\u0018\u00010gX\u008a\u008e\u0002²\u0006\u000b\u0010ñ\u0001\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\u000b\u0010ò\u0001\u001a\u00020#X\u008a\u0084\u0002²\u0006\f\u0010ó\u0001\u001a\u00030ô\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010õ\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010\u0088\u0001\u001a\u00020MX\u008a\u0084\u0002²\u0006\u000b\u0010ö\u0001\u001a\u00020MX\u008a\u0084\u0002²\u0006\u000b\u0010\u0089\u0001\u001a\u00020MX\u008a\u0084\u0002²\u0006\u000b\u0010\u0088\u0001\u001a\u00020MX\u008a\u0084\u0002²\u0006\u000b\u0010÷\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010ø\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010ù\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000e\u0010ú\u0001\u001a\u0005\u0018\u00010û\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010ü\u0001\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010ý\u0001\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010þ\u0001\u001a\u00020!X\u008a\u008e\u0002²\u0006\u000b\u0010ÿ\u0001\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010\u0080\u0002\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010\u0081\u0002\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010\u0082\u0002\u001a\u00020!X\u008a\u008e\u0002²\u0006\u000b\u0010\u0083\u0002\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2 = {"ALL_DATES_KEY", "", "WhatsAppBoldRegex", "Lkotlin/text/Regex;", "TsdDeskScreen", "", "dao", "Lcom/mohit/officemsgsorter/storage/MessageDao;", "themeMode", "Lcom/mohit/officemsgsorter/storage/ThemeMode;", "onThemeModeChange", "Lkotlin/Function1;", "incomingImport", "Lcom/mohit/officemsgsorter/IncomingChatPayload;", "onConsumeIncomingImport", "Lkotlin/Function0;", "openBucketRequest", "onConsumeOpenBucketRequest", "(Lcom/mohit/officemsgsorter/storage/MessageDao;Lcom/mohit/officemsgsorter/storage/ThemeMode;Lkotlin/jvm/functions/Function1;Lcom/mohit/officemsgsorter/IncomingChatPayload;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TsdCompactTopBar", "subtitle", "accessEnabled", "", "searchExpanded", "hasSideBadge", "onOpenDrawer", "onOpenAccess", "onToggleSearch", "(Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TsdSidebarSheet", "groupKeyword", "buckets", "", "Lcom/mohit/officemsgsorter/rules/MainBucket;", "selectedTab", "", "bucketCounts", "", "unreadCounts", "todayCount", "detentionCount", "pinnedCount", "totalCount", "availableDates", "selectedDateKey", "todayKey", "yesterdayKey", "dateCounts", "selectedShift", "Lcom/mohit/officemsgsorter/rules/DutyShift;", "pendingOnly", "pinnedOnly", "onSelectTab", "onSelectDetention", "onToggleTodayFilter", "onSelectDate", "onOpenCalendar", "onSelectShift", "onTogglePending", "onTogglePinned", "onResetFilters", "onScanPhoto", "onScanPdf", "onImportChat", "onShareDigest", "onOpenSettings", "onAddLinkedChat", "(Ljava/lang/String;ZLjava/util/List;ILjava/util/Map;Ljava/util/Map;IIIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/mohit/officemsgsorter/rules/DutyShift;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;IIII)V", "SidebarActionRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "onClick", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "HeroBentoTile", "value", "dotColor", "Landroidx/compose/ui/graphics/Color;", "selected", "modifier", "Landroidx/compose/ui/Modifier;", "HeroBentoTile-FU0evQE", "(Ljava/lang/String;Ljava/lang/String;JZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "HeaderIconButton", "contentDescription", "SearchAndFilterStrip", "searchQuery", "onSearchChange", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DateSelectorStrip", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DateSectionHeader", "title", "count", "(Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V", "CompactTogglePill", "selectedColor", "CompactTogglePill-FNF3uiM", "(Ljava/lang/String;ZJLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ShiftSelectorStrip", "(Lcom/mohit/officemsgsorter/rules/DutyShift;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "BucketMessageList", "messages", "Lcom/mohit/officemsgsorter/storage/SavedMessageEntity;", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "showDateSections", "pinnedIds", "", "", "doneIds", "remarksMap", "onTogglePin", "onToggleDone", "onEditRemark", "onOpenTimeline", "onOpenPhoto", "onCallPhone", "onCopy", "onShare", "onDelete", "(Ljava/util/List;Landroidx/compose/foundation/lazy/LazyListState;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "OpsBucketTabBar", "(Ljava/util/List;ILjava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "MessageCard", "item", "isPinned", "isDone", "remark", "(Lcom/mohit/officemsgsorter/storage/SavedMessageEntity;ZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "MetaInfoChip", "text", "tint", "MetaInfoChip-XO-JAsU", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "CardActionPill", "containerColor", "contentColor", "CardActionPill-eaDK9VM", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;JJLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "EmptyDeskState", "bucketTitle", "isSearching", "selectedDateLabel", "onClearFilters", "onEnableAccess", "(Ljava/lang/String;ZLjava/lang/String;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SettingsAndTesterSheet", "currentGroupKeyword", "batteryUnrestricted", "criticalAlertsEnabled", "hasPostNotifPermission", "customRules", "Lcom/mohit/officemsgsorter/rules/CustomKeywordRule;", "onOpenAccessSettings", "onOpenBatterySettings", "onToggleCriticalAlerts", "onRequestPostNotifications", "onSaveGroupKeyword", "onAddCustomRule", "onDeleteCustomRule", "onPickExportFile", "onRequestAutoScanPermission", "watchedFolderUri", "onPickWatchedFolder", "onScanWatchedFolderNow", "onClearWatchedFolder", "onCopyTodayDigest", "onShareTodayDigest", "onShareCsv", "onSaveCsvFile", "onBackupJson", "onRestoreJson", "onResyncAndClean", "onClearOlderThan7Days", "onClearAllMessages", "onSaveTestedMessage", "onDismiss", "(Ljava/lang/String;Lcom/mohit/officemsgsorter/storage/ThemeMode;ZZZZLjava/util/List;IIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;IIII)V", "SettingsSectionCard", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "PhotoScanReviewDialog", "scan", "Lcom/mohit/officemsgsorter/ui/PendingPhotoScan;", "onSave", "Lkotlin/Function2;", "(Lcom/mohit/officemsgsorter/ui/PendingPhotoScan;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FullScreenPhotoDialog", "path", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TrainTimelineSheet", "targetId", "onShareTimeline", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RemarkEditDialog", "initialRemark", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "findTimelineMessages", "allMessages", "subChipsForBucket", "bucket", "startOfDayMillis", "dayKeyFromMillis", "ts", "dayKeyToUtcMillis", "key", "utcMillisToDayKey", "utcMillis", "formatDatePillLabel", "formatDateSectionTitle", "formatWhatsAppBold", "Landroidx/compose/ui/text/AnnotatedString;", "raw", "buildShiftDigest", "formatTimestamp", "copyToClipboard", "context", "Landroid/content/Context;", "dialPhoneNumber", HintConstants.AUTOFILL_HINT_PHONE, "shareText", "app_debug", "selectedSubChip", "manualDateKey", "showDatePicker", "lastSeenByBucket", "isScanningDocument", "showSettingsSheet", "showAddLinkedChatDialog", "newLinkedChatInput", "pendingDelete", "lastImportSummary", "Lcom/mohit/officemsgsorter/rules/ImportSummary;", "lastImportedRawChat", "fullScreenPhotoPath", "timelineTargetId", "remarkTargetItem", "showJumpToLatest", "highlightedTab", "dotAlpha", "", "quickActionsExpanded", "borderColor", "expanded", "hasOverflow", "justCopied", "photoThumb", "Landroidx/compose/ui/graphics/ImageBitmap;", "keywordInput", "newRuleKeyword", "newRuleBucket", "sampleBody", "confirmClearAll", "editedText", "selectedBucket", "input"}, k = 2, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
public final class TsdDeskScreenKt {
    private static final String ALL_DATES_KEY = "ALL_DATES";
    private static final Regex WhatsAppBoldRegex = new Regex("\\*([^*\\n]+)\\*");

    /* compiled from: TsdDeskScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MainBucket.values().length];
            try {
                iArr[MainBucket.ARR_DEP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MainBucket.DETENTION.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MainBucket.MOVEMENT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[MainBucket.SHUNTING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BucketMessageList$lambda$334(List list, LazyListState lazyListState, boolean z, String str, String str2, Set set, Set set2, Map map, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function1 function19, int i, int i2, Composer composer, int i3) {
        BucketMessageList(list, lazyListState, z, str, str2, set, set2, map, function1, function12, function13, function14, function15, function16, function17, function18, function19, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardActionPill_eaDK9VM$lambda$369(ImageVector imageVector, String str, long j, long j2, Function0 function0, int i, Composer composer, int i2) {
        m6806CardActionPilleaDK9VM(imageVector, str, j, j2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompactTogglePill_FNF3uiM$lambda$305(String str, boolean z, long j, Function0 function0, int i, Composer composer, int i2) {
        m6807CompactTogglePillFNF3uiM(str, z, j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DateSectionHeader$lambda$301(String str, int i, int i2, Composer composer, int i3) {
        DateSectionHeader(str, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DateSelectorStrip$lambda$299(List list, String str, String str2, String str3, Map map, int i, Function1 function1, Function0 function0, int i2, Composer composer, int i3) {
        DateSelectorStrip(list, str, str2, str3, map, i, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyDeskState$lambda$371(String str, boolean z, String str2, boolean z2, boolean z3, String str3, boolean z4, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        EmptyDeskState(str, z, str2, z2, z3, str3, z4, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenPhotoDialog$lambda$404(String str, Function0 function0, int i, Composer composer, int i2) {
        FullScreenPhotoDialog(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderIconButton$lambda$293(ImageVector imageVector, String str, Function0 function0, int i, Composer composer, int i2) {
        HeaderIconButton(imageVector, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeroBentoTile_FU0evQE$lambda$291(String str, String str2, long j, boolean z, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        m6808HeroBentoTileFU0evQE(str, str2, j, z, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageCard$lambda$365(SavedMessageEntity savedMessageEntity, boolean z, boolean z2, String str, Function0 function0, Function0 function02, Function0 function03, Function1 function1, Function1 function12, Function1 function13, Function0 function04, Function0 function05, Function0 function06, int i, int i2, int i3, Composer composer, int i4) {
        MessageCard(savedMessageEntity, z, z2, str, function0, function02, function03, function1, function12, function13, function04, function05, function06, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MetaInfoChip_XO_JAsU$lambda$367(ImageVector imageVector, String str, long j, int i, Composer composer, int i2) {
        m6809MetaInfoChipXOJAsU(imageVector, str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OpsBucketTabBar$lambda$342(List list, int i, Map map, Map map2, Function1 function1, int i2, Composer composer, int i3) {
        OpsBucketTabBar(list, i, map, map2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoScanReviewDialog$lambda$401(PendingPhotoScan pendingPhotoScan, String str, Function2 function2, Function0 function0, int i, Composer composer, int i2) {
        PhotoScanReviewDialog(pendingPhotoScan, str, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemarkEditDialog$lambda$409(String str, String str2, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        RemarkEditDialog(str, str2, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchAndFilterStrip$lambda$295(String str, Function1 function1, boolean z, Function0 function0, boolean z2, Function0 function02, int i, Composer composer, int i2) {
        SearchAndFilterStrip(str, function1, z, function0, z2, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsAndTesterSheet$lambda$392(String str, ThemeMode themeMode, boolean z, boolean z2, boolean z3, boolean z4, List list, int i, int i2, int i3, Function1 function1, Function0 function0, Function0 function02, Function1 function12, Function0 function03, Function1 function13, Function1 function14, Function1 function15, Function0 function04, Function0 function05, Function0 function06, Function0 function07, String str2, Function0 function08, Function0 function09, Function0 function010, Function0 function011, Function0 function012, Function0 function013, Function0 function014, Function0 function015, Function0 function016, Function0 function017, Function0 function018, Function0 function019, Function1 function16, Function0 function020, int i4, int i5, int i6, int i7, Composer composer, int i8) {
        SettingsAndTesterSheet(str, themeMode, z, z2, z3, z4, list, i, i2, i3, function1, function0, function02, function12, function03, function13, function14, function15, function04, function05, function06, function07, str2, function08, function09, function010, function011, function012, function013, function014, function015, function016, function017, function018, function019, function16, function020, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), RecomposeScopeImplKt.updateChangedFlags(i6), RecomposeScopeImplKt.updateChangedFlags(i7));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsSectionCard$lambda$393(String str, Function3 function3, int i, Composer composer, int i2) {
        SettingsSectionCard(str, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShiftSelectorStrip$lambda$310(DutyShift dutyShift, Function1 function1, int i, Composer composer, int i2) {
        ShiftSelectorStrip(dutyShift, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SidebarActionRow$lambda$290(ImageVector imageVector, String str, Function0 function0, int i, Composer composer, int i2) {
        SidebarActionRow(imageVector, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrainTimelineSheet$lambda$405(String str, List list, Set set, Map map, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        TrainTimelineSheet(str, list, set, map, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdCompactTopBar$lambda$272(String str, boolean z, boolean z2, boolean z3, Function0 function0, Function0 function02, Function0 function03, int i, Composer composer, int i2) {
        TsdCompactTopBar(str, z, z2, z3, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$262(MessageDao messageDao, ThemeMode themeMode, Function1 function1, IncomingChatPayload incomingChatPayload, Function0 function0, String str, Function0 function02, int i, int i2, Composer composer, int i3) {
        TsdDeskScreen(messageDao, themeMode, function1, incomingChatPayload, function0, str, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdSidebarSheet$lambda$288(String str, boolean z, List list, int i, Map map, Map map2, int i2, int i3, int i4, int i5, List list2, String str2, String str3, String str4, Map map3, DutyShift dutyShift, boolean z2, boolean z3, Function1 function1, Function0 function0, Function0 function02, Function1 function12, Function0 function03, Function1 function13, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08, Function0 function09, Function0 function010, Function0 function011, Function0 function012, Function0 function013, int i6, int i7, int i8, int i9, Composer composer, int i10) {
        TsdSidebarSheet(str, z, list, i, map, map2, i2, i3, i4, i5, list2, str2, str3, str4, map3, dutyShift, z2, z3, function1, function0, function02, function12, function03, function13, function04, function05, function06, function07, function08, function09, function010, function011, function012, function013, composer, RecomposeScopeImplKt.updateChangedFlags(i6 | 1), RecomposeScopeImplKt.updateChangedFlags(i7), RecomposeScopeImplKt.updateChangedFlags(i8), RecomposeScopeImplKt.updateChangedFlags(i9));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$1$lambda$0(ThemeMode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:194:0x0cdc, code lost:
    
        if (r15.changedInstance(r7) != false) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0d35, code lost:
    
        if (r15.changedInstance(r12) != false) goto L330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x25a8, code lost:
    
        if (r12.changedInstance(r2) != false) goto L978;
     */
    /* JADX WARN: Code restructure failed: missing block: B:909:0x1426, code lost:
    
        if (r17 == null) goto L534;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x07df  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x093d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x09bd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0a71  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0aad  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0ae9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0b7c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0b86  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0ba3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0c1f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0c94  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0cd2  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0cf0  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0d2b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0d47  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0d5a  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0d76  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0e4e  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0e9b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0ee4  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0f2f  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0f83  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0fd8  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x1028  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x1044  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x109b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x10ed  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x1108  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x1151  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x116d  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x11e8  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x1237  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x1271  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x12a4  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x12e0  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x133e  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x13bd  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x1490  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x1595  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x15fc  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x16f5  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x1732  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x1792  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x18b0  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x19f3  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x1a64  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x1ac6  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x1b39  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x1b6f  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x1bb8  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x1be2  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x1c0f  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x1c29  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x1c68  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x1d89  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x1e9b  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x1fba  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x22a1  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x22e7  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x232e  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x236d  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x23bc  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x2400  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x245b  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x24d0  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x2525  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x2567  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x259e  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x25c9  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x2608  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x2629  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x266a  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x2686  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x270f  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x272d  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x2765  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x2808  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x28c2  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x2916  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x2a24  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x2af4  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x2be0  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x2bce  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x2a2c  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x2929  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x29d4  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x29e6  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x28c5  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x280c  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x2773  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x2636 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:674:0x25da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:677:0x25b0  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x2574 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:681:0x2532 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:683:0x24e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:685:0x246d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:687:0x240d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:689:0x23c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:691:0x237e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:693:0x233b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:695:0x22f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:697:0x22ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:726:0x27d0  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x1ecb  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x1e77  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x1c7d  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x1c18  */
    /* JADX WARN: Removed duplicated region for block: B:742:0x1c02  */
    /* JADX WARN: Removed duplicated region for block: B:743:0x1bcf  */
    /* JADX WARN: Removed duplicated region for block: B:745:0x1b7d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:746:0x1b3e  */
    /* JADX WARN: Removed duplicated region for block: B:750:0x1af9  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x1ad5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:763:0x1a75 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:766:0x1a0f  */
    /* JADX WARN: Removed duplicated region for block: B:768:0x1a11  */
    /* JADX WARN: Removed duplicated region for block: B:769:0x1a00 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:772:0x18df  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x18ed  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x198b  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x1991  */
    /* JADX WARN: Removed duplicated region for block: B:802:0x18c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:806:0x17c5  */
    /* JADX WARN: Removed duplicated region for block: B:817:0x1840 A[LOOP:5: B:815:0x183a->B:817:0x1840, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:820:0x17a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:822:0x1746 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:824:0x1702 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:827:0x1620  */
    /* JADX WARN: Removed duplicated region for block: B:831:0x165f  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x16a2  */
    /* JADX WARN: Removed duplicated region for block: B:843:0x16a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:849:0x1635  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:854:0x14c7  */
    /* JADX WARN: Removed duplicated region for block: B:861:0x1509  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x152e  */
    /* JADX WARN: Removed duplicated region for block: B:870:0x154a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:875:0x1555  */
    /* JADX WARN: Removed duplicated region for block: B:878:0x1558 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:881:0x1545  */
    /* JADX WARN: Removed duplicated region for block: B:883:0x1522  */
    /* JADX WARN: Removed duplicated region for block: B:890:0x13d4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:915:0x142b  */
    /* JADX WARN: Removed duplicated region for block: B:916:0x13cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:919:0x1372  */
    /* JADX WARN: Removed duplicated region for block: B:923:0x134d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:932:0x1115 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:935:0x10ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:937:0x1051 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:940:0x0fe9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:942:0x0f93 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:944:0x0f3e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:946:0x0ef1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:951:0x0d49  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x0d3c  */
    /* JADX WARN: Removed duplicated region for block: B:958:0x0ce3  */
    /* JADX WARN: Removed duplicated region for block: B:960:0x0ca3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:962:0x0c31  */
    /* JADX WARN: Removed duplicated region for block: B:964:0x0bb0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:965:0x0b88  */
    /* JADX WARN: Removed duplicated region for block: B:966:0x0b7e  */
    /* JADX WARN: Removed duplicated region for block: B:969:0x0afa  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:970:0x0abf  */
    /* JADX WARN: Removed duplicated region for block: B:971:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:972:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:973:0x0a0b  */
    /* JADX WARN: Removed duplicated region for block: B:974:0x09cf  */
    /* JADX WARN: Removed duplicated region for block: B:975:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:976:0x0956  */
    /* JADX WARN: Removed duplicated region for block: B:977:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:978:0x08cb  */
    /* JADX WARN: Removed duplicated region for block: B:979:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:980:0x083c  */
    /* JADX WARN: Removed duplicated region for block: B:981:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:982:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:983:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:984:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:985:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:986:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:987:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:988:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:989:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:990:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:991:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:992:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:993:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:994:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:995:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:996:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:997:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:998:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x056f  */
    /* JADX WARN: Type inference failed for: r4v145 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TsdDeskScreen(final com.mohit.officemsgsorter.storage.MessageDao r194, com.mohit.officemsgsorter.storage.ThemeMode r195, kotlin.jvm.functions.Function1<? super com.mohit.officemsgsorter.storage.ThemeMode, kotlin.Unit> r196, com.mohit.officemsgsorter.IncomingChatPayload r197, kotlin.jvm.functions.Function0<kotlin.Unit> r198, java.lang.String r199, kotlin.jvm.functions.Function0<kotlin.Unit> r200, androidx.compose.runtime.Composer r201, final int r202, final int r203) {
        /*
            Method dump skipped, instructions count: 11269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.TsdDeskScreen(com.mohit.officemsgsorter.storage.MessageDao, com.mohit.officemsgsorter.storage.ThemeMode, kotlin.jvm.functions.Function1, com.mohit.officemsgsorter.IncomingChatPayload, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SavedMessageEntity> TsdDeskScreen$lambda$6(State<? extends List<SavedMessageEntity>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TsdDeskScreen$lambda$8(MutableIntState $selectedTab$delegate) {
        MutableIntState $this$getValue$iv = $selectedTab$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TsdDeskScreen$lambda$15(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TsdDeskScreen$lambda$18(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TsdDeskScreen$lambda$21(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$lambda$22(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String TsdDeskScreen$lambda$24(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DutyShift TsdDeskScreen$lambda$27(MutableState<DutyShift> mutableState) {
        MutableState<DutyShift> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean TsdDeskScreen$lambda$30(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$lambda$31(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TsdDeskScreen$lambda$33(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$lambda$34(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TsdDeskScreen$lambda$36(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$lambda$37(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<Long> TsdDeskScreen$lambda$39(MutableState<Set<Long>> mutableState) {
        MutableState<Set<Long>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<Long> TsdDeskScreen$lambda$42(MutableState<Set<Long>> mutableState) {
        MutableState<Set<Long>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<Long, String> TsdDeskScreen$lambda$45(MutableState<Map<Long, String>> mutableState) {
        MutableState<Map<Long, String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TsdDeskScreen$lambda$48(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final List<CustomKeywordRule> TsdDeskScreen$lambda$51(MutableState<List<CustomKeywordRule>> mutableState) {
        MutableState<List<CustomKeywordRule>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean TsdDeskScreen$lambda$54(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void TsdDeskScreen$lambda$55(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TsdDeskScreen$lambda$57(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void TsdDeskScreen$lambda$58(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Map<String, Long> TsdDeskScreen$lambda$60(MutableState<Map<String, Long>> mutableState) {
        MutableState<Map<String, Long>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String TsdDeskScreen$lambda$63(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TsdDeskScreen$lambda$66(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$lambda$67(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TsdDeskScreen$lambda$69(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void TsdDeskScreen$lambda$70(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TsdDeskScreen$lambda$72(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void TsdDeskScreen$lambda$73(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TsdDeskScreen$lambda$75(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$lambda$76(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TsdDeskScreen$lambda$78(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$lambda$79(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TsdDeskScreen$lambda$81(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final SavedMessageEntity TsdDeskScreen$lambda$84(MutableState<SavedMessageEntity> mutableState) {
        MutableState<SavedMessageEntity> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final ImportSummary TsdDeskScreen$lambda$87(MutableState<ImportSummary> mutableState) {
        MutableState<ImportSummary> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TsdDeskScreen$lambda$90(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String TsdDeskScreen$lambda$93(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String TsdDeskScreen$lambda$96(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final SavedMessageEntity TsdDeskScreen$lambda$99(MutableState<SavedMessageEntity> mutableState) {
        MutableState<SavedMessageEntity> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    static /* synthetic */ void TsdDeskScreen$selectBucketTab$default(EnumEntries enumEntries, PagerState pagerState, CoroutineScope coroutineScope, MutableState mutableState, int i, boolean z, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            z = true;
        }
        TsdDeskScreen$selectBucketTab(enumEntries, pagerState, coroutineScope, mutableState, i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$selectBucketTab(EnumEntries<MainBucket> enumEntries, PagerState pagerState, CoroutineScope scope, MutableState<String> mutableState, int index, boolean animate) {
        int safeIdx = RangesKt.coerceIn(index, 0, CollectionsKt.getLastIndex(enumEntries));
        if (pagerState.getSettledPage() != safeIdx || pagerState.isScrollInProgress()) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$selectBucketTab$1(pagerState, safeIdx, animate, null), 3, null);
        } else {
            mutableState.setValue("ALL");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$runChatImport(CoroutineScope scope, MessageDao $dao, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<ImportSummary> mutableState3, String rawText, long sinceMillis) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$runChatImport$1(rawText, sinceMillis, $dao, mutableState, mutableState2, mutableState3, null), 3, null);
    }

    private static final void TsdDeskScreen$saveLinkedChats(Context context, MutableState<String> mutableState, List<String> list) {
        List<String> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it2 = $this$filter$iv.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv$iv = it2.next();
            String it3 = (String) element$iv$iv;
            if (it3.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$distinctBy$iv = (List) destination$iv$iv2;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            String it4 = (String) e$iv;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = it4.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (set$iv.add(lowerCase)) {
                list$iv.add(e$iv);
            }
        }
        ArrayList cleaned = list$iv;
        if (cleaned.isEmpty()) {
            Toast.makeText(context, "Kam se kam ek chat linked rehni chahiye", 0).show();
        } else {
            AppPrefs.INSTANCE.setTargetGroupKeyword(context, CollectionsKt.joinToString$default(cleaned, ", ", null, null, 0, null, null, 62, null));
            mutableState.setValue(AppPrefs.INSTANCE.getTargetGroupKeyword(context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$addLinkedChat(Context context, MutableState<String> mutableState, String name) {
        boolean z;
        String clean = StringsKt.trim((CharSequence) name).toString();
        if (clean.length() < 2) {
            Toast.makeText(context, "Chat ka poora naam likhein", 0).show();
            return;
        }
        Iterable current = DeskHelpers.parseGroupKeywords$default(DeskHelpers.INSTANCE, TsdDeskScreen$lambda$48(mutableState), null, 2, null);
        Iterable $this$any$iv = current;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    z = true;
                    if (StringsKt.equals(it2, clean, true)) {
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            Toast.makeText(context, "Ye chat pehle se linked hai", 0).show();
        } else {
            TsdDeskScreen$saveLinkedChats(context, mutableState, CollectionsKt.plus((Collection<? extends String>) current, clean));
            Toast.makeText(context, "Linked: " + clean, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$removeLinkedChat(Context context, MutableState<String> mutableState, String name) {
        Iterable current = DeskHelpers.parseGroupKeywords$default(DeskHelpers.INSTANCE, TsdDeskScreen$lambda$48(mutableState), null, 2, null);
        Iterable $this$filterNot$iv = current;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.equals(it, name, true)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List next = (List) destination$iv$iv;
        if (next.isEmpty()) {
            Toast.makeText(context, "Kam se kam ek chat linked rehni chahiye", 0).show();
        } else {
            TsdDeskScreen$saveLinkedChats(context, mutableState, next);
            Toast.makeText(context, "Unlinked: " + name, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$autoIngestPhotoUri(CoroutineScope scope, Context context, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Uri uri) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1(context, mutableState, uri, mutableState2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$autoIngestPdfUri(CoroutineScope scope, Context context, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Uri uri) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$autoIngestPdfUri$1(context, mutableState, uri, mutableState2, null), 3, null);
    }

    static /* synthetic */ void TsdDeskScreen$runBackgroundAutoScan$default(CoroutineScope coroutineScope, Context context, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        TsdDeskScreen$runBackgroundAutoScan(coroutineScope, context, z);
    }

    private static final void TsdDeskScreen$runBackgroundAutoScan(CoroutineScope scope, Context context, boolean showEmptyToast) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$runBackgroundAutoScan$1(context, showEmptyToast, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$113$lambda$112(CoroutineScope $scope, Context $context, MutableState $isScanningDocument$delegate, MutableState $groupKeyword$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        TsdDeskScreen$autoIngestPhotoUri($scope, $context, $isScanningDocument$delegate, $groupKeyword$delegate, uri);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$115$lambda$114(CoroutineScope $scope, Context $context, MutableState $isScanningDocument$delegate, MutableState $groupKeyword$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        TsdDeskScreen$autoIngestPdfUri($scope, $context, $isScanningDocument$delegate, $groupKeyword$delegate, uri);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$117$lambda$116(Context $context, CoroutineScope $scope, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (AutoMediaScanner.INSTANCE.hasImagePermission($context)) {
            TsdDeskScreen$runBackgroundAutoScan($scope, $context, true);
        } else {
            Toast.makeText($context, "Photo access diye bina background auto-scan limited rahega", 0).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$122$lambda$121(Context $context, CoroutineScope $scope, MutableState $watchedFolderUri$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            $context.getContentResolver().takePersistableUriPermission(uri, 1);
            Result.m6865constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        AppPrefs.INSTANCE.setWatchedFolderUri($context, uri.toString());
        $watchedFolderUri$delegate.setValue(uri.toString());
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$pickWatchedFolderLauncher$1$1$2($context, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$124$lambda$123(CoroutineScope $scope, Context $context, MessageDao $dao, MutableState $groupKeyword$delegate, MutableState $lastImportedRawChat$delegate, MutableState $lastImportSummary$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$pickChatLauncher$1$1$1($context, uri, $scope, $dao, $groupKeyword$delegate, $lastImportedRawChat$delegate, $lastImportSummary$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$126$lambda$125(Context $context, MutableState $hasPostNotifPermission$delegate, boolean granted) {
        TsdDeskScreen$lambda$58($hasPostNotifPermission$delegate, granted || DeskAlertNotifier.INSTANCE.hasPostPermission($context));
        if (!granted) {
            Toast.makeText($context, "Notification permission denied for alerts", 0).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$128$lambda$127(CoroutineScope $scope, Context $context, MessageDao $dao, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$backupJsonLauncher$1$1$1($context, uri, $dao, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$130$lambda$129(CoroutineScope $scope, Context $context, MessageDao $dao, MutableState $groupKeyword$delegate, MutableState $customRules$delegate, MutableState $pinnedIds$delegate, MutableState $doneIds$delegate, MutableState $remarksMap$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1($context, uri, $dao, $groupKeyword$delegate, $customRules$delegate, $pinnedIds$delegate, $doneIds$delegate, $remarksMap$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult TsdDeskScreen$lambda$134$lambda$133(final LifecycleOwner $lifecycleOwner, final Context $context, final MutableState $accessEnabled$delegate, final MutableState $batteryUnrestricted$delegate, final MutableState $hasPostNotifPermission$delegate, final MutableState $groupKeyword$delegate, final MutableState $customRules$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver observer = new LifecycleEventObserver() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda59
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                TsdDeskScreenKt.TsdDeskScreen$lambda$134$lambda$133$lambda$131($context, $accessEnabled$delegate, $batteryUnrestricted$delegate, $hasPostNotifPermission$delegate, $groupKeyword$delegate, $customRules$delegate, lifecycleOwner, event);
            }
        };
        $lifecycleOwner.getLifecycle().addObserver(observer);
        return new DisposableEffectResult() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$lambda$134$lambda$133$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                LifecycleOwner.this.getLifecycle().removeObserver(observer);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdDeskScreen$lambda$134$lambda$133$lambda$131(Context $context, MutableState $accessEnabled$delegate, MutableState $batteryUnrestricted$delegate, MutableState $hasPostNotifPermission$delegate, MutableState $groupKeyword$delegate, MutableState $customRules$delegate, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            TsdDeskScreen$lambda$70($accessEnabled$delegate, AppPrefs.INSTANCE.isNotificationAccessEnabled($context));
            TsdDeskScreen$lambda$73($batteryUnrestricted$delegate, AppPrefs.INSTANCE.isBatteryOptimizationIgnored($context));
            TsdDeskScreen$lambda$58($hasPostNotifPermission$delegate, DeskAlertNotifier.INSTANCE.hasPostPermission($context));
            $groupKeyword$delegate.setValue(AppPrefs.INSTANCE.syncClassifierKeyword($context));
            $customRules$delegate.setValue(AppPrefs.INSTANCE.getCustomRules($context));
        }
    }

    private static final List<SavedMessageEntity> TsdDeskScreen$messagesForBucket(Map<String, ? extends List<SavedMessageEntity>> map, MainBucket bucket, String subChip) {
        List inBucket = map.get(bucket.name());
        if (inBucket == null) {
            inBucket = CollectionsKt.emptyList();
        }
        List bucketChips = subChipsForBucket(bucket);
        if (!bucketChips.isEmpty() && !Intrinsics.areEqual(subChip, "ALL")) {
            Iterable $this$filter$iv = inBucket;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                SavedMessageEntity it = (SavedMessageEntity) element$iv$iv;
                if (Intrinsics.areEqual(it.getSubType(), subChip)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return (List) destination$iv$iv;
        }
        return inBucket;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$164$lambda$163(List $displayedMessages, CoroutineScope $scope, State $allMessages$delegate, Context $context, MutableState $pinnedIds$delegate, MutableState $doneIds$delegate, MutableState $remarksMap$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        List targetList = !$displayedMessages.isEmpty() ? $displayedMessages : TsdDeskScreen$lambda$6($allMessages$delegate);
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$exportCsvLauncher$1$1$1($context, targetList, uri, $pinnedIds$delegate, $doneIds$delegate, $remarksMap$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TsdDeskScreen$lambda$169(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TsdDeskScreen$lambda$168$lambda$167(List $displayedMessages, LazyListState $activeListState) {
        return $displayedMessages.size() >= 4 && $activeListState.getCanScrollForward();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TsdDeskScreen$lambda$172(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TsdDeskScreen$lambda$171$lambda$170(PagerState $pagerState, EnumEntries $buckets) {
        if ($pagerState.isScrollInProgress()) {
            return RangesKt.coerceIn($pagerState.getTargetPage(), 0, CollectionsKt.getLastIndex($buckets));
        }
        return RangesKt.coerceIn($pagerState.getSettledPage(), 0, CollectionsKt.getLastIndex($buckets));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$174$lambda$173(DrawerState $drawerState, CoroutineScope $scope, MutableState $searchExpanded$delegate, MutableState $searchQuery$delegate) {
        if ($drawerState.isOpen()) {
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$13$1$1($drawerState, null), 3, null);
        } else {
            TsdDeskScreen$lambda$22($searchExpanded$delegate, false);
            $searchQuery$delegate.setValue("");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$177$lambda$176(MutableState $showAddLinkedChatDialog$delegate, MutableState $newLinkedChatInput$delegate) {
        TsdDeskScreen$lambda$79($showAddLinkedChatDialog$delegate, false);
        $newLinkedChatInput$delegate.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$180$lambda$179$lambda$178(MutableState $pendingDelete$delegate) {
        $pendingDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$183$lambda$182(Context $context) {
        $context.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$192$lambda$191(Context $context) {
        Object m6865constructorimpl;
        Object m6865constructorimpl2;
        Intent requestIntent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        requestIntent.setData(Uri.parse("package:" + $context.getPackageName()));
        try {
            Result.Companion companion = Result.INSTANCE;
            $context.startActivity(requestIntent);
            m6865constructorimpl = Result.m6865constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6868exceptionOrNullimpl(m6865constructorimpl) != null) {
            Intent listIntent = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
            try {
                Result.Companion companion3 = Result.INSTANCE;
                $context.startActivity(listIntent);
                m6865constructorimpl2 = Result.m6865constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                m6865constructorimpl2 = Result.m6865constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m6868exceptionOrNullimpl(m6865constructorimpl2) != null) {
                Intent detailsIntent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                detailsIntent.setData(Uri.fromParts("package", $context.getPackageName(), null));
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    $context.startActivity(detailsIntent);
                    Result.m6865constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m6865constructorimpl(ResultKt.createFailure(th3));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$194$lambda$193(Context $context, ManagedActivityResultLauncher $requestPostNotifLauncher, MutableState $criticalAlertsEnabled$delegate, MutableState $hasPostNotifPermission$delegate, boolean enabled) {
        AppPrefs.INSTANCE.setCriticalAlertsEnabled($context, enabled);
        TsdDeskScreen$lambda$55($criticalAlertsEnabled$delegate, enabled);
        if (enabled && Build.VERSION.SDK_INT >= 33 && !TsdDeskScreen$lambda$57($hasPostNotifPermission$delegate)) {
            $requestPostNotifLauncher.launch("android.permission.POST_NOTIFICATIONS");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$196$lambda$195(ManagedActivityResultLauncher $requestPostNotifLauncher) {
        if (Build.VERSION.SDK_INT >= 33) {
            $requestPostNotifLauncher.launch("android.permission.POST_NOTIFICATIONS");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$198$lambda$197(Context $context, MutableState $groupKeyword$delegate, String newKeyword) {
        Intrinsics.checkNotNullParameter(newKeyword, "newKeyword");
        AppPrefs.INSTANCE.setTargetGroupKeyword($context, newKeyword);
        $groupKeyword$delegate.setValue(AppPrefs.INSTANCE.getTargetGroupKeyword($context));
        Toast.makeText($context, "Group filter saved", 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$201$lambda$200(Context $context, MutableState $customRules$delegate, CustomKeywordRule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Iterable $this$distinctBy$iv = CollectionsKt.plus((Collection<? extends CustomKeywordRule>) TsdDeskScreen$lambda$51($customRules$delegate), rule);
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            CustomKeywordRule it = (CustomKeywordRule) e$iv;
            String lowerCase = it.getKeyword().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (set$iv.add(TuplesKt.to(lowerCase, it.getBucket()))) {
                list$iv.add(e$iv);
            }
        }
        ArrayList next = list$iv;
        AppPrefs.INSTANCE.saveCustomRules($context, next);
        $customRules$delegate.setValue(AppPrefs.INSTANCE.getCustomRules($context));
        Toast.makeText($context, "Rule added: " + rule.getKeyword() + " → " + rule.getBucket().getTitle(), 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$204$lambda$203(Context $context, MutableState $customRules$delegate, CustomKeywordRule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Iterable $this$filterNot$iv = TsdDeskScreen$lambda$51($customRules$delegate);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            CustomKeywordRule it = (CustomKeywordRule) element$iv$iv;
            if (!(StringsKt.equals(it.getKeyword(), rule.getKeyword(), true) && it.getBucket() == rule.getBucket())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List next = (List) destination$iv$iv;
        AppPrefs.INSTANCE.saveCustomRules($context, next);
        $customRules$delegate.setValue(AppPrefs.INSTANCE.getCustomRules($context));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$206$lambda$205(ManagedActivityResultLauncher $pickChatLauncher, MutableState $showSettingsSheet$delegate) {
        TsdDeskScreen$lambda$76($showSettingsSheet$delegate, false);
        $pickChatLauncher.launch(new String[]{"text/plain", "application/zip", "text/*"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$208$lambda$207(ManagedActivityResultLauncher $pickPhotoLauncher, MutableState $showSettingsSheet$delegate) {
        TsdDeskScreen$lambda$76($showSettingsSheet$delegate, false);
        $pickPhotoLauncher.launch("image/*");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$210$lambda$209(ManagedActivityResultLauncher $pickPdfLauncher, MutableState $showSettingsSheet$delegate) {
        TsdDeskScreen$lambda$76($showSettingsSheet$delegate, false);
        $pickPdfLauncher.launch(new String[]{"application/pdf"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$212$lambda$211(ManagedActivityResultLauncher $autoScanPermissionLauncher, MutableState $showSettingsSheet$delegate) {
        TsdDeskScreen$lambda$76($showSettingsSheet$delegate, false);
        $autoScanPermissionLauncher.launch(AutoMediaScanner.INSTANCE.permissionsToRequest());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$214$lambda$213(ManagedActivityResultLauncher $pickWatchedFolderLauncher) {
        $pickWatchedFolderLauncher.launch(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$216$lambda$215(CoroutineScope $scope, Context $context) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$34$1$1($context, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$218$lambda$217(Context $context, MutableState $watchedFolderUri$delegate) {
        AppPrefs.INSTANCE.setWatchedFolderUri($context, null);
        $watchedFolderUri$delegate.setValue(null);
        Toast.makeText($context, "Watched folder cleared", 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$220$lambda$219(List $todayAll, Context $context) {
        if ($todayAll.isEmpty()) {
            Toast.makeText($context, "No messages saved today yet", 0).show();
        } else {
            copyToClipboard($context, buildShiftDigest("TSD Desk Today Summary", $todayAll));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$222$lambda$221(List $todayAll, Context $context) {
        if ($todayAll.isEmpty()) {
            Toast.makeText($context, "No messages saved today yet", 0).show();
        } else {
            shareText($context, buildShiftDigest("TSD Desk Today Summary", $todayAll));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit TsdDeskScreen$lambda$224$lambda$223(List $displayedMessages, Context $context, MainBucket $currentBucket, State $allMessages$delegate, MutableState $pinnedIds$delegate, MutableState $doneIds$delegate, MutableState $remarksMap$delegate) {
        List targetList = !$displayedMessages.isEmpty() ? $displayedMessages : TsdDeskScreen$lambda$6($allMessages$delegate);
        if (targetList.isEmpty()) {
            Toast.makeText($context, "No messages to export", 0).show();
        } else {
            boolean ok = BackupAndExportManager.INSTANCE.createAndShareCsv($context, $currentBucket.getTitle(), targetList, TsdDeskScreen$lambda$39($pinnedIds$delegate), TsdDeskScreen$lambda$42($doneIds$delegate), TsdDeskScreen$lambda$45($remarksMap$delegate));
            if (!ok) {
                Toast.makeText($context, "Could not prepare CSV export", 0).show();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$226$lambda$225(List $displayedMessages, Context $context, ManagedActivityResultLauncher $exportCsvLauncher, String $effectiveDateKey, State $allMessages$delegate) {
        List targetList = !$displayedMessages.isEmpty() ? $displayedMessages : TsdDeskScreen$lambda$6($allMessages$delegate);
        if (targetList.isEmpty()) {
            Toast.makeText($context, "No messages to export", 0).show();
        } else {
            $exportCsvLauncher.launch("tsd_desk_" + $effectiveDateKey + ".csv");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$228$lambda$227(ManagedActivityResultLauncher $backupJsonLauncher) {
        String stamp = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
        $backupJsonLauncher.launch("tsd_desk_backup_" + stamp + ".json");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$230$lambda$229(ManagedActivityResultLauncher $restoreJsonLauncher) {
        $restoreJsonLauncher.launch(new String[]{"application/json", "text/plain", "*/*"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$232$lambda$231(CoroutineScope $scope, Context $context, MessageDao $dao) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$42$1$1($context, $dao, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$234$lambda$233(CoroutineScope $scope, Context $context, MessageDao $dao) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$43$1$1($context, $dao, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$236$lambda$235(CoroutineScope $scope, Context $context, MessageDao $dao, State $allMessages$delegate, MutableState $pinnedIds$delegate, MutableState $doneIds$delegate, MutableState $remarksMap$delegate) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$44$1$1($context, $dao, $allMessages$delegate, $pinnedIds$delegate, $doneIds$delegate, $remarksMap$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$238$lambda$237(CoroutineScope $scope, MutableState $groupKeyword$delegate, MessageDao $dao, Context $context, SavedMessageEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        String testGroup = (String) CollectionsKt.first(DeskHelpers.parseGroupKeywords$default(DeskHelpers.INSTANCE, TsdDeskScreen$lambda$48($groupKeyword$delegate), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$45$1$1(testGroup, entity, $dao, $context, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$240$lambda$239(MutableState $showSettingsSheet$delegate) {
        TsdDeskScreen$lambda$76($showSettingsSheet$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$243$lambda$242$lambda$241(MutableState $lastImportSummary$delegate) {
        $lastImportSummary$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$246$lambda$245$lambda$244(MutableState $fullScreenPhotoPath$delegate) {
        $fullScreenPhotoPath$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$252$lambda$249$lambda$248(Context $context, String $targetId, List $related) {
        shareText($context, buildShiftDigest("Timeline: " + $targetId, $related));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$252$lambda$251$lambda$250(MutableState $timelineTargetId$delegate) {
        $timelineTargetId$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$258$lambda$255$lambda$254(Context $context, SavedMessageEntity $target, MutableState $remarksMap$delegate, MutableState $remarkTargetItem$delegate, String newRemark) {
        Intrinsics.checkNotNullParameter(newRemark, "newRemark");
        $remarksMap$delegate.setValue(AppPrefs.INSTANCE.setRemark($context, $target.getId(), newRemark));
        $remarkTargetItem$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$258$lambda$257$lambda$256(MutableState $remarkTargetItem$delegate) {
        $remarkTargetItem$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskScreen$lambda$261$lambda$260(MutableState $showDatePicker$delegate) {
        TsdDeskScreen$lambda$31($showDatePicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0906  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0aa7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0ab3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0ae6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0b4a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0b5d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0c24  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0c30  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0c67  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0ccb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0d4e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0dae  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0db9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0e71  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0dbc  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0db3  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0d51  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d15  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0c7d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0c36  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0b63  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0b50  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0afc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0ab7  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x091c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x07c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0476 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0574  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TsdCompactTopBar(final java.lang.String r161, final boolean r162, final boolean r163, final boolean r164, final kotlin.jvm.functions.Function0<kotlin.Unit> r165, final kotlin.jvm.functions.Function0<kotlin.Unit> r166, final kotlin.jvm.functions.Function0<kotlin.Unit> r167, androidx.compose.runtime.Composer r168, final int r169) {
        /*
            Method dump skipped, instructions count: 3732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.TsdCompactTopBar(java.lang.String, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    private static final float TsdCompactTopBar$lambda$263(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x085e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0a70  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0bcb  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0bd7  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0c10  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0deb  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0df7  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0e30  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x1052  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x105e  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x1095  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x1113  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x13a8  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x10ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x1064  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0e46 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0dfd  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0c26 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0bdd  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0a86 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0a3d  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x08ad A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x074a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x05e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TsdSidebarSheet(final java.lang.String r157, final boolean r158, final java.util.List<? extends com.mohit.officemsgsorter.rules.MainBucket> r159, final int r160, final java.util.Map<java.lang.String, java.lang.Integer> r161, final java.util.Map<java.lang.String, java.lang.Integer> r162, final int r163, final int r164, final int r165, final int r166, final java.util.List<java.lang.String> r167, final java.lang.String r168, final java.lang.String r169, final java.lang.String r170, final java.util.Map<java.lang.String, java.lang.Integer> r171, final com.mohit.officemsgsorter.rules.DutyShift r172, final boolean r173, final boolean r174, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r175, final kotlin.jvm.functions.Function0<kotlin.Unit> r176, final kotlin.jvm.functions.Function0<kotlin.Unit> r177, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r178, final kotlin.jvm.functions.Function0<kotlin.Unit> r179, final kotlin.jvm.functions.Function1<? super com.mohit.officemsgsorter.rules.DutyShift, kotlin.Unit> r180, final kotlin.jvm.functions.Function0<kotlin.Unit> r181, final kotlin.jvm.functions.Function0<kotlin.Unit> r182, final kotlin.jvm.functions.Function0<kotlin.Unit> r183, final kotlin.jvm.functions.Function0<kotlin.Unit> r184, final kotlin.jvm.functions.Function0<kotlin.Unit> r185, final kotlin.jvm.functions.Function0<kotlin.Unit> r186, final kotlin.jvm.functions.Function0<kotlin.Unit> r187, final kotlin.jvm.functions.Function0<kotlin.Unit> r188, final kotlin.jvm.functions.Function0<kotlin.Unit> r189, final kotlin.jvm.functions.Function0<kotlin.Unit> r190, androidx.compose.runtime.Composer r191, final int r192, final int r193, final int r194, final int r195) {
        /*
            Method dump skipped, instructions count: 5152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.TsdSidebarSheet(java.lang.String, boolean, java.util.List, int, java.util.Map, java.util.Map, int, int, int, int, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.util.Map, com.mohit.officemsgsorter.rules.DutyShift, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TsdSidebarSheet$lambda$275(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TsdSidebarSheet$lambda$276(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdSidebarSheet$lambda$287$lambda$286$lambda$285$lambda$284$lambda$283$lambda$282(Function1 $onSelectTab, int $idx) {
        $onSelectTab.invoke(Integer.valueOf($idx));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x015d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0.rememberedValue(), java.lang.Integer.valueOf(r38)) != false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SidebarActionRow(final androidx.compose.ui.graphics.vector.ImageVector r49, java.lang.String r50, kotlin.jvm.functions.Function0<kotlin.Unit> r51, androidx.compose.runtime.Composer r52, int r53) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.SidebarActionRow(androidx.compose.ui.graphics.vector.ImageVector, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* renamed from: HeroBentoTile-FU0evQE, reason: not valid java name */
    private static final void m6808HeroBentoTileFU0evQE(final String label, final String value, final long dotColor, final boolean selected, Modifier modifier, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        long m3840copywmQWz5c;
        float f;
        long m3840copywmQWz5c2;
        Modifier modifier4;
        Composer $composer2 = $composer.startRestartGroup(-747698694);
        ComposerKt.sourceInformation($composer2, "C(HeroBentoTile)P(1,5,0:c#ui.graphics.Color,4)2196@97858L968,2186@97420L1406:TsdDeskScreen.kt#k4xko4");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(dotColor) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(selected) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
            modifier2 = modifier;
        } else if (($changed & 24576) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-747698694, $dirty2, -1, "com.mohit.officemsgsorter.ui.HeroBentoTile (TsdDeskScreen.kt:2185)");
            }
            RoundedCornerShape m966RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(12));
            if (selected) {
                modifier3 = modifier5;
                m3840copywmQWz5c = Color.m3840copywmQWz5c(dotColor, (r12 & 1) != 0 ? Color.m3844getAlphaimpl(dotColor) : 0.22f, (r12 & 2) != 0 ? Color.m3848getRedimpl(dotColor) : 0.0f, (r12 & 4) != 0 ? Color.m3847getGreenimpl(dotColor) : 0.0f, (r12 & 8) != 0 ? Color.m3845getBlueimpl(dotColor) : 0.0f);
            } else {
                modifier3 = modifier5;
                m3840copywmQWz5c = Color.m3840copywmQWz5c(r31, (r12 & 1) != 0 ? Color.m3844getAlphaimpl(r31) : 0.08f, (r12 & 2) != 0 ? Color.m3848getRedimpl(r31) : 0.0f, (r12 & 4) != 0 ? Color.m3847getGreenimpl(r31) : 0.0f, (r12 & 8) != 0 ? Color.m3845getBlueimpl(Color.INSTANCE.m3879getWhite0d7_KjU()) : 0.0f);
            }
            long j = m3840copywmQWz5c;
            float m6302constructorimpl = Dp.m6302constructorimpl(1);
            if (selected) {
                f = m6302constructorimpl;
                m3840copywmQWz5c2 = Color.m3840copywmQWz5c(dotColor, (r12 & 1) != 0 ? Color.m3844getAlphaimpl(dotColor) : 0.85f, (r12 & 2) != 0 ? Color.m3848getRedimpl(dotColor) : 0.0f, (r12 & 4) != 0 ? Color.m3847getGreenimpl(dotColor) : 0.0f, (r12 & 8) != 0 ? Color.m3845getBlueimpl(dotColor) : 0.0f);
            } else {
                f = m6302constructorimpl;
                m3840copywmQWz5c2 = Color.m3840copywmQWz5c(r31, (r12 & 1) != 0 ? Color.m3844getAlphaimpl(r31) : 0.12f, (r12 & 2) != 0 ? Color.m3848getRedimpl(r31) : 0.0f, (r12 & 4) != 0 ? Color.m3847getGreenimpl(r31) : 0.0f, (r12 & 8) != 0 ? Color.m3845getBlueimpl(Color.INSTANCE.m3879getWhite0d7_KjU()) : 0.0f);
            }
            Modifier modifier6 = modifier3;
            SurfaceKt.m2225SurfaceT9BRK9s(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(modifier6, RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(12))), false, null, null, function0, 7, null), m966RoundedCornerShape0680j_4, j, 0L, 0.0f, 0.0f, BorderStrokeKt.m265BorderStrokecXLIe8U(f, m3840copywmQWz5c2), ComposableLambdaKt.rememberComposableLambda(786796287, true, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$HeroBentoTile$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x01cc  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x01d8  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x020a  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x0356  */
                /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0220  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x01dc  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke(androidx.compose.runtime.Composer r72, int r73) {
                    /*
                        Method dump skipped, instructions count: 858
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$HeroBentoTile$1.invoke(androidx.compose.runtime.Composer, int):void");
                }
            }, $composer2, 54), $composer2, 12582912, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier6;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            final Modifier modifier7 = modifier4;
            endRestartGroup.updateScope(new Function2() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda73
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HeroBentoTile_FU0evQE$lambda$291;
                    HeroBentoTile_FU0evQE$lambda$291 = TsdDeskScreenKt.HeroBentoTile_FU0evQE$lambda$291(label, value, dotColor, selected, modifier7, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    return HeroBentoTile_FU0evQE$lambda$291;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void HeaderIconButton(final androidx.compose.ui.graphics.vector.ImageVector r36, final java.lang.String r37, final kotlin.jvm.functions.Function0<kotlin.Unit> r38, androidx.compose.runtime.Composer r39, final int r40) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.HeaderIconButton(androidx.compose.ui.graphics.vector.ImageVector, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SearchAndFilterStrip(final java.lang.String r46, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r47, final boolean r48, final kotlin.jvm.functions.Function0<kotlin.Unit> r49, final boolean r50, final kotlin.jvm.functions.Function0<kotlin.Unit> r51, androidx.compose.runtime.Composer r52, final int r53) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.SearchAndFilterStrip(java.lang.String, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x039c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void DateSelectorStrip(final java.util.List<java.lang.String> r52, final java.lang.String r53, final java.lang.String r54, final java.lang.String r55, final java.util.Map<java.lang.String, java.lang.Integer> r56, final int r57, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r58, final kotlin.jvm.functions.Function0<kotlin.Unit> r59, androidx.compose.runtime.Composer r60, final int r61) {
        /*
            Method dump skipped, instructions count: 1048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.DateSelectorStrip(java.util.List, java.lang.String, java.lang.String, java.lang.String, java.util.Map, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DateSelectorStrip$lambda$298$lambda$297$lambda$296(Function1 $onSelectDate) {
        $onSelectDate.invoke(ALL_DATES_KEY);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DateSectionHeader(final java.lang.String r52, final int r53, androidx.compose.runtime.Composer r54, final int r55) {
        /*
            Method dump skipped, instructions count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.DateSectionHeader(java.lang.String, int, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CompactTogglePill-FNF3uiM, reason: not valid java name */
    public static final void m6807CompactTogglePillFNF3uiM(final String label, final boolean selected, final long selectedColor, final Function0<Unit> function0, Composer $composer, final int $changed) {
        long j;
        long surface;
        int $dirty;
        Composer $composer2 = $composer.startRestartGroup(65298340);
        ComposerKt.sourceInformation($composer2, "C(CompactTogglePill)P(!1,2,3:c#ui.graphics.Color)2450@106776L251,2455@107051L235,2460@107311L238,2473@107836L395,2465@107554L677:TsdDeskScreen.kt#k4xko4");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            j = selectedColor;
            $dirty2 |= $composer2.changed(j) ? 256 : 128;
        } else {
            j = selectedColor;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(65298340, $dirty2, -1, "com.mohit.officemsgsorter.ui.CompactTogglePill (TsdDeskScreen.kt:2449)");
            }
            $composer2.startReplaceGroup(1417377524);
            ComposerKt.sourceInformation($composer2, "2451@106886L11");
            if (selected) {
                surface = Color.m3840copywmQWz5c(selectedColor, (r12 & 1) != 0 ? Color.m3844getAlphaimpl(selectedColor) : 0.16f, (r12 & 2) != 0 ? Color.m3848getRedimpl(selectedColor) : 0.0f, (r12 & 4) != 0 ? Color.m3847getGreenimpl(selectedColor) : 0.0f, (r12 & 8) != 0 ? Color.m3845getBlueimpl(selectedColor) : 0.0f);
            } else {
                surface = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface();
            }
            $composer2.endReplaceGroup();
            $dirty = $dirty2;
            State containerColor$delegate = SingleValueAnimationKt.m116animateColorAsStateeuL9pac(surface, AnimationSpecKt.tween$default(180, 0, EasingKt.getFastOutSlowInEasing(), 2, null), "pillContainer", null, $composer2, 384, 8);
            $composer2.startReplaceGroup(1417386311);
            ComposerKt.sourceInformation($composer2, "2456@107141L11");
            long outlineVariant = selected ? j : MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
            $composer2.endReplaceGroup();
            State borderColor$delegate = SingleValueAnimationKt.m116animateColorAsStateeuL9pac(outlineVariant, AnimationSpecKt.tween$default(180, 0, EasingKt.getFastOutSlowInEasing(), 2, null), "pillBorder", null, $composer2, 384, 8);
            $composer2.startReplaceGroup(1417394633);
            ComposerKt.sourceInformation($composer2, "2461@107401L11");
            long onSurfaceVariant = selected ? j : MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            $composer2.endReplaceGroup();
            final State contentColor$delegate = SingleValueAnimationKt.m116animateColorAsStateeuL9pac(onSurfaceVariant, AnimationSpecKt.tween$default(180, 0, EasingKt.getFastOutSlowInEasing(), 2, null), "pillContent", null, $composer2, 384, 8);
            SurfaceKt.m2225SurfaceT9BRK9s(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(32)), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(16))), false, null, null, function0, 7, null), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(16)), CompactTogglePill_FNF3uiM$lambda$302(containerColor$delegate), 0L, 0.0f, 0.0f, BorderStrokeKt.m265BorderStrokecXLIe8U(Dp.m6302constructorimpl(1), CompactTogglePill_FNF3uiM$lambda$303(borderColor$delegate)), ComposableLambdaKt.rememberComposableLambda(-1941665751, true, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$CompactTogglePill$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    long CompactTogglePill_FNF3uiM$lambda$304;
                    ComposerKt.sourceInformation($composer3, "C2474@107846L379:TsdDeskScreen.kt#k4xko4");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1941665751, $changed2, -1, "com.mohit.officemsgsorter.ui.CompactTogglePill.<anonymous> (TsdDeskScreen.kt:2474)");
                        }
                        Modifier modifier$iv = PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(12), 0.0f, 2, null);
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        boolean z = selected;
                        String str = label;
                        State<Color> state = contentColor$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0 factory$iv$iv$iv = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3335constructorimpl($composer3);
                        Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                        }
                        Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i2 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -905680960, "C2480@108058L10,2478@107984L231:TsdDeskScreen.kt#k4xko4");
                        TextStyle labelMedium = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                        FontWeight bold = z ? FontWeight.INSTANCE.getBold() : FontWeight.INSTANCE.getMedium();
                        CompactTogglePill_FNF3uiM$lambda$304 = TsdDeskScreenKt.CompactTogglePill_FNF3uiM$lambda$304(state);
                        TextKt.m2375Text4IGK_g(str, (Modifier) null, CompactTogglePill_FNF3uiM$lambda$304, 0L, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium, $composer3, 0, 0, 65498);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 12582912, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            $dirty = $dirty2;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda75
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CompactTogglePill_FNF3uiM$lambda$305;
                    CompactTogglePill_FNF3uiM$lambda$305 = TsdDeskScreenKt.CompactTogglePill_FNF3uiM$lambda$305(label, selected, selectedColor, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return CompactTogglePill_FNF3uiM$lambda$305;
                }
            });
        }
    }

    private static final long CompactTogglePill_FNF3uiM$lambda$302(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).m3852unboximpl();
    }

    private static final long CompactTogglePill_FNF3uiM$lambda$303(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).m3852unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long CompactTogglePill_FNF3uiM$lambda$304(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).m3852unboximpl();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0375  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void ShiftSelectorStrip(final com.mohit.officemsgsorter.rules.DutyShift r58, final kotlin.jvm.functions.Function1<? super com.mohit.officemsgsorter.rules.DutyShift, kotlin.Unit> r59, androidx.compose.runtime.Composer r60, final int r61) {
        /*
            Method dump skipped, instructions count: 903
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.ShiftSelectorStrip(com.mohit.officemsgsorter.rules.DutyShift, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShiftSelectorStrip$lambda$309$lambda$308$lambda$307$lambda$306(Function1 $onSelectShift, DutyShift $shift) {
        $onSelectShift.invoke($shift);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x032c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BucketMessageList(final java.util.List<com.mohit.officemsgsorter.storage.SavedMessageEntity> r42, final androidx.compose.foundation.lazy.LazyListState r43, final boolean r44, final java.lang.String r45, final java.lang.String r46, final java.util.Set<java.lang.Long> r47, final java.util.Set<java.lang.Long> r48, final java.util.Map<java.lang.Long, java.lang.String> r49, final kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r50, final kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r51, final kotlin.jvm.functions.Function1<? super com.mohit.officemsgsorter.storage.SavedMessageEntity, kotlin.Unit> r52, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r53, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r54, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r55, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r56, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r57, final kotlin.jvm.functions.Function1<? super com.mohit.officemsgsorter.storage.SavedMessageEntity, kotlin.Unit> r58, androidx.compose.runtime.Composer r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 1164
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.BucketMessageList(java.util.List, androidx.compose.foundation.lazy.LazyListState, boolean, java.lang.String, java.lang.String, java.util.Set, java.util.Set, java.util.Map, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BucketMessageList$lambda$333$lambda$332(boolean $showDateSections, List $groupedByDate, final List $messages, final String $todayKey, final String $yesterdayKey, final Set $pinnedIds, final Set $doneIds, final Map $remarksMap, final Function1 $onTogglePin, final Function1 $onToggleDone, final Function1 $onEditRemark, final Function1 $onOpenTimeline, final Function1 $onOpenPhoto, final Function1 $onCallPhone, final Function1 $onCopy, final Function1 $onShare, final Function1 $onDelete, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        boolean z = true;
        if ($showDateSections) {
            List $this$forEach$iv = $groupedByDate;
            for (Object element$iv : $this$forEach$iv) {
                Pair pair = (Pair) element$iv;
                final String dateKey = (String) pair.component1();
                final List dayItems = (List) pair.component2();
                LazyListScope.item$default(LazyColumn, "header_" + dateKey, null, ComposableLambdaKt.composableLambdaInstance(-1941163839, z, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$BucketMessageList$1$1$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                        String formatDateSectionTitle;
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C2580@111828L175:TsdDeskScreen.kt#k4xko4");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1941163839, $changed, -1, "com.mohit.officemsgsorter.ui.BucketMessageList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TsdDeskScreen.kt:2580)");
                            }
                            formatDateSectionTitle = TsdDeskScreenKt.formatDateSectionTitle(dateKey, $todayKey, $yesterdayKey);
                            TsdDeskScreenKt.DateSectionHeader(formatDateSectionTitle, dayItems.size(), $composer, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }
                }), 2, null);
                final Function1 key$iv = new Function1() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda81
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Object BucketMessageList$lambda$333$lambda$332$lambda$323$lambda$315;
                        BucketMessageList$lambda$333$lambda$332$lambda$323$lambda$315 = TsdDeskScreenKt.BucketMessageList$lambda$333$lambda$332$lambda$323$lambda$315((SavedMessageEntity) obj);
                        return BucketMessageList$lambda$333$lambda$332$lambda$323$lambda$315;
                    }
                };
                final Function1 contentType$iv = new Function1() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$BucketMessageList$lambda$333$lambda$332$lambda$323$$inlined$items$default$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke((SavedMessageEntity) p1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Void invoke(SavedMessageEntity savedMessageEntity) {
                        return null;
                    }
                };
                z = true;
                LazyColumn.items(dayItems.size(), new Function1<Integer, Object>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$BucketMessageList$lambda$333$lambda$332$lambda$323$$inlined$items$default$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int index) {
                        return Function1.this.invoke(dayItems.get(index));
                    }
                }, new Function1<Integer, Object>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$BucketMessageList$lambda$333$lambda$332$lambda$323$$inlined$items$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int index) {
                        return Function1.this.invoke(dayItems.get(index));
                    }
                }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$BucketMessageList$lambda$333$lambda$332$lambda$323$$inlined$items$default$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                        invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:102:0x0201 A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x01d4  */
                    /* JADX WARN: Removed duplicated region for block: B:64:0x01f2  */
                    /* JADX WARN: Removed duplicated region for block: B:69:0x0236  */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x0254  */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x0296  */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x02b4  */
                    /* JADX WARN: Removed duplicated region for block: B:88:0x0301  */
                    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:92:0x02c3 A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:97:0x0263 A[ADDED_TO_REGION] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void invoke(androidx.compose.foundation.lazy.LazyItemScope r30, int r31, androidx.compose.runtime.Composer r32, int r33) {
                        /*
                            Method dump skipped, instructions count: 773
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$BucketMessageList$lambda$333$lambda$332$lambda$323$$inlined$items$default$4.invoke(androidx.compose.foundation.lazy.LazyItemScope, int, androidx.compose.runtime.Composer, int):void");
                    }
                }));
                $this$forEach$iv = $this$forEach$iv;
            }
        } else {
            final Function1 key$iv2 = new Function1() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Object BucketMessageList$lambda$333$lambda$332$lambda$324;
                    BucketMessageList$lambda$333$lambda$332$lambda$324 = TsdDeskScreenKt.BucketMessageList$lambda$333$lambda$332$lambda$324((SavedMessageEntity) obj);
                    return BucketMessageList$lambda$333$lambda$332$lambda$324;
                }
            };
            final Function1 contentType$iv2 = new Function1() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$BucketMessageList$lambda$333$lambda$332$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke((SavedMessageEntity) p1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(SavedMessageEntity savedMessageEntity) {
                    return null;
                }
            };
            LazyColumn.items($messages.size(), new Function1<Integer, Object>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$BucketMessageList$lambda$333$lambda$332$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return Function1.this.invoke($messages.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$BucketMessageList$lambda$333$lambda$332$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return Function1.this.invoke($messages.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$BucketMessageList$lambda$333$lambda$332$$inlined$items$default$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Removed duplicated region for block: B:102:0x0201 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:59:0x01d4  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x01f2  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x0236  */
                /* JADX WARN: Removed duplicated region for block: B:74:0x0254  */
                /* JADX WARN: Removed duplicated region for block: B:79:0x0296  */
                /* JADX WARN: Removed duplicated region for block: B:83:0x02b4  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x0301  */
                /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:92:0x02c3 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:97:0x0263 A[ADDED_TO_REGION] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke(androidx.compose.foundation.lazy.LazyItemScope r30, int r31, androidx.compose.runtime.Composer r32, int r33) {
                    /*
                        Method dump skipped, instructions count: 773
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$BucketMessageList$lambda$333$lambda$332$$inlined$items$default$4.invoke(androidx.compose.foundation.lazy.LazyItemScope, int, androidx.compose.runtime.Composer, int):void");
                }
            }));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object BucketMessageList$lambda$333$lambda$332$lambda$323$lambda$315(SavedMessageEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object BucketMessageList$lambda$333$lambda$332$lambda$324(SavedMessageEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OpsBucketTabBar(final List<? extends MainBucket> list, final int selectedTab, final Map<String, Integer> map, final Map<String, Integer> map2, final Function1<? super Integer, Unit> function1, Composer $composer, final int $changed) {
        TsdDeskScreenKt$OpsBucketTabBar$1$1 value$iv;
        Composer $composer2 = $composer.startRestartGroup(651254488);
        ComposerKt.sourceInformation($composer2, "C(OpsBucketTabBar)P(1,3!1,4)2633@113975L23,2636@114111L617,2636@114083L645,2655@114956L3882,2650@114734L4104:TsdDeskScreen.kt#k4xko4");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selectedTab) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(map) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(map2) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(651254488, $dirty2, -1, "com.mohit.officemsgsorter.ui.OpsBucketTabBar (TsdDeskScreen.kt:2632)");
            }
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            Integer valueOf = Integer.valueOf(selectedTab);
            $composer2.startReplaceGroup(-486319631);
            ComposerKt.sourceInformation($composer2, "CC(remember):TsdDeskScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(list) | $composer2.changed(listState) | (($dirty2 & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new TsdDeskScreenKt$OpsBucketTabBar$1$1(list, listState, selectedTab, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer2, ($dirty2 >> 3) & 14);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues m677PaddingValuesYgX7TsA = PaddingKt.m677PaddingValuesYgX7TsA(Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(2));
            Arrangement.HorizontalOrVertical m563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
            $composer2.startReplaceGroup(-486289326);
            ComposerKt.sourceInformation($composer2, "CC(remember):TsdDeskScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(list) | (($dirty2 & 112) == 32) | $composer2.changedInstance(map) | $composer2.changedInstance(map2) | ((57344 & $dirty2) == 16384);
            Object value$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function1() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda68
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit OpsBucketTabBar$lambda$341$lambda$340;
                        OpsBucketTabBar$lambda$341$lambda$340 = TsdDeskScreenKt.OpsBucketTabBar$lambda$341$lambda$340(list, selectedTab, map, map2, function1, (LazyListScope) obj);
                        return OpsBucketTabBar$lambda$341$lambda$340;
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
            }
            $composer2.endReplaceGroup();
            LazyDslKt.LazyRow(fillMaxWidth$default, listState, m677PaddingValuesYgX7TsA, false, m563spacedBy0680j_4, null, null, false, (Function1) value$iv2, $composer2, 24966, 232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda69
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OpsBucketTabBar$lambda$342;
                    OpsBucketTabBar$lambda$342 = TsdDeskScreenKt.OpsBucketTabBar$lambda$342(list, selectedTab, map, map2, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return OpsBucketTabBar$lambda$342;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OpsBucketTabBar$lambda$341$lambda$340(final List $buckets, final int $selectedTab, final Map $bucketCounts, final Map $unreadCounts, final Function1 $onSelectTab, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final Function2 key$iv = new Function2() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda51
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Object OpsBucketTabBar$lambda$341$lambda$340$lambda$336;
                OpsBucketTabBar$lambda$341$lambda$340$lambda$336 = TsdDeskScreenKt.OpsBucketTabBar$lambda$341$lambda$340$lambda$336(((Integer) obj).intValue(), (MainBucket) obj2);
                return OpsBucketTabBar$lambda$341$lambda$340$lambda$336;
            }
        };
        LazyRow.items($buckets.size(), new Function1<Integer, Object>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$OpsBucketTabBar$lambda$341$lambda$340$$inlined$itemsIndexed$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return Function2.this.invoke(Integer.valueOf(index), $buckets.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$OpsBucketTabBar$lambda$341$lambda$340$$inlined$itemsIndexed$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                $buckets.get(index);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$OpsBucketTabBar$lambda$341$lambda$340$$inlined$itemsIndexed$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Removed duplicated region for block: B:57:0x0266  */
            /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(androidx.compose.foundation.lazy.LazyItemScope r50, final int r51, androidx.compose.runtime.Composer r52, int r53) {
                /*
                    Method dump skipped, instructions count: 618
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$OpsBucketTabBar$lambda$341$lambda$340$$inlined$itemsIndexed$default$3.invoke(androidx.compose.foundation.lazy.LazyItemScope, int, androidx.compose.runtime.Composer, int):void");
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object OpsBucketTabBar$lambda$341$lambda$340$lambda$336(int i, MainBucket bucket) {
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        return bucket.name();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long OpsBucketTabBar$lambda$341$lambda$340$lambda$339$lambda$337(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).m3852unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageCard$lambda$344$lambda$343(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0556 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0502 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x047c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0400 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x045a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void MessageCard(final com.mohit.officemsgsorter.storage.SavedMessageEntity r59, final boolean r60, final boolean r61, final java.lang.String r62, final kotlin.jvm.functions.Function0<kotlin.Unit> r63, final kotlin.jvm.functions.Function0<kotlin.Unit> r64, final kotlin.jvm.functions.Function0<kotlin.Unit> r65, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r66, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r67, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r68, final kotlin.jvm.functions.Function0<kotlin.Unit> r69, final kotlin.jvm.functions.Function0<kotlin.Unit> r70, final kotlin.jvm.functions.Function0<kotlin.Unit> r71, androidx.compose.runtime.Composer r72, final int r73, final int r74, final int r75) {
        /*
            Method dump skipped, instructions count: 1818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.MessageCard(com.mohit.officemsgsorter.storage.SavedMessageEntity, boolean, boolean, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MessageCard$lambda$346(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MessageCard$lambda$347(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MessageCard$lambda$349(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MessageCard$lambda$350(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MessageCard$lambda$352(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MessageCard$lambda$353(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageBitmap MessageCard$lambda$359(State<? extends ImageBitmap> state) {
        Object thisObj$iv = state.getValue();
        return (ImageBitmap) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageCard$lambda$364$lambda$363(MutableState $hasOverflow$delegate, MutableState $expanded$delegate) {
        if (MessageCard$lambda$349($hasOverflow$delegate) || MessageCard$lambda$346($expanded$delegate)) {
            MessageCard$lambda$347($expanded$delegate, !MessageCard$lambda$346($expanded$delegate));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0265  */
    /* renamed from: MetaInfoChip-XO-JAsU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6809MetaInfoChipXOJAsU(final androidx.compose.ui.graphics.vector.ImageVector r55, final java.lang.String r56, final long r57, androidx.compose.runtime.Composer r59, final int r60) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.m6809MetaInfoChipXOJAsU(androidx.compose.ui.graphics.vector.ImageVector, java.lang.String, long, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0283  */
    /* renamed from: CardActionPill-eaDK9VM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6806CardActionPilleaDK9VM(final androidx.compose.ui.graphics.vector.ImageVector r58, final java.lang.String r59, final long r60, final long r62, final kotlin.jvm.functions.Function0<kotlin.Unit> r64, androidx.compose.runtime.Composer r65, final int r66) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.m6806CardActionPilleaDK9VM(androidx.compose.ui.graphics.vector.ImageVector, java.lang.String, long, long, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0322  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void EmptyDeskState(final java.lang.String r68, final boolean r69, final java.lang.String r70, final boolean r71, final boolean r72, final java.lang.String r73, final boolean r74, final kotlin.jvm.functions.Function0<kotlin.Unit> r75, final kotlin.jvm.functions.Function0<kotlin.Unit> r76, androidx.compose.runtime.Composer r77, final int r78) {
        /*
            Method dump skipped, instructions count: 1150
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.EmptyDeskState(java.lang.String, boolean, java.lang.String, boolean, boolean, java.lang.String, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:273:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void SettingsAndTesterSheet(final java.lang.String r64, final com.mohit.officemsgsorter.storage.ThemeMode r65, final boolean r66, final boolean r67, final boolean r68, final boolean r69, final java.util.List<com.mohit.officemsgsorter.rules.CustomKeywordRule> r70, final int r71, final int r72, final int r73, final kotlin.jvm.functions.Function1<? super com.mohit.officemsgsorter.storage.ThemeMode, kotlin.Unit> r74, final kotlin.jvm.functions.Function0<kotlin.Unit> r75, final kotlin.jvm.functions.Function0<kotlin.Unit> r76, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r77, final kotlin.jvm.functions.Function0<kotlin.Unit> r78, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r79, final kotlin.jvm.functions.Function1<? super com.mohit.officemsgsorter.rules.CustomKeywordRule, kotlin.Unit> r80, final kotlin.jvm.functions.Function1<? super com.mohit.officemsgsorter.rules.CustomKeywordRule, kotlin.Unit> r81, final kotlin.jvm.functions.Function0<kotlin.Unit> r82, final kotlin.jvm.functions.Function0<kotlin.Unit> r83, final kotlin.jvm.functions.Function0<kotlin.Unit> r84, final kotlin.jvm.functions.Function0<kotlin.Unit> r85, final java.lang.String r86, final kotlin.jvm.functions.Function0<kotlin.Unit> r87, final kotlin.jvm.functions.Function0<kotlin.Unit> r88, final kotlin.jvm.functions.Function0<kotlin.Unit> r89, final kotlin.jvm.functions.Function0<kotlin.Unit> r90, final kotlin.jvm.functions.Function0<kotlin.Unit> r91, final kotlin.jvm.functions.Function0<kotlin.Unit> r92, final kotlin.jvm.functions.Function0<kotlin.Unit> r93, final kotlin.jvm.functions.Function0<kotlin.Unit> r94, final kotlin.jvm.functions.Function0<kotlin.Unit> r95, final kotlin.jvm.functions.Function0<kotlin.Unit> r96, final kotlin.jvm.functions.Function0<kotlin.Unit> r97, final kotlin.jvm.functions.Function0<kotlin.Unit> r98, final kotlin.jvm.functions.Function1<? super com.mohit.officemsgsorter.storage.SavedMessageEntity, kotlin.Unit> r99, final kotlin.jvm.functions.Function0<kotlin.Unit> r100, androidx.compose.runtime.Composer r101, final int r102, final int r103, final int r104, final int r105) {
        /*
            Method dump skipped, instructions count: 2017
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt.SettingsAndTesterSheet(java.lang.String, com.mohit.officemsgsorter.storage.ThemeMode, boolean, boolean, boolean, boolean, java.util.List, int, int, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsAndTesterSheet$lambda$373(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsAndTesterSheet$lambda$376(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MainBucket SettingsAndTesterSheet$lambda$379(MutableState<MainBucket> mutableState) {
        MutableState<MainBucket> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsAndTesterSheet$lambda$382(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean SettingsAndTesterSheet$lambda$385(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsAndTesterSheet$lambda$386(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsAndTesterSheet$lambda$391$lambda$390(MutableState $confirmClearAll$delegate) {
        SettingsAndTesterSheet$lambda$386($confirmClearAll$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsSectionCard(final String title, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed) {
        long m3840copywmQWz5c;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(890605795);
        ComposerKt.sourceInformation($composer3, "C(SettingsSectionCard)P(1)4079@182250L11,4080@182321L11,4082@182418L404,4077@182168L654:TsdDeskScreen.kt#k4xko4");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(890605795, $dirty2, -1, "com.mohit.officemsgsorter.ui.SettingsSectionCard (TsdDeskScreen.kt:4076)");
            }
            RoundedCornerShape m966RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(16));
            long surface = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface();
            float m6302constructorimpl = Dp.m6302constructorimpl(1);
            m3840copywmQWz5c = Color.m3840copywmQWz5c(r16, (r12 & 1) != 0 ? Color.m3844getAlphaimpl(r16) : 0.7f, (r12 & 2) != 0 ? Color.m3848getRedimpl(r16) : 0.0f, (r12 & 4) != 0 ? Color.m3847getGreenimpl(r16) : 0.0f, (r12 & 8) != 0 ? Color.m3845getBlueimpl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant()) : 0.0f);
            $composer2 = $composer3;
            SurfaceKt.m2225SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), m966RoundedCornerShape0680j_4, surface, 0L, 0.0f, 0.0f, BorderStrokeKt.m265BorderStrokecXLIe8U(m6302constructorimpl, m3840copywmQWz5c), ComposableLambdaKt.rememberComposableLambda(1308628648, true, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$SettingsSectionCard$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C4083@182428L388:TsdDeskScreen.kt#k4xko4");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1308628648, $changed2, -1, "com.mohit.officemsgsorter.ui.SettingsSectionCard.<anonymous> (TsdDeskScreen.kt:4083)");
                        }
                        Modifier modifier$iv = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14));
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                        String str = title;
                        Function3<ColumnScope, Composer, Integer, Unit> function32 = function3;
                        ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                        CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                        Function0 factory$iv$iv$iv = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            $composer4.createNode(factory$iv$iv$iv);
                        } else {
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3335constructorimpl($composer4);
                        Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                        }
                        Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScope $this$invoke_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1458584089, "C4089@182644L10,4091@182751L11,4087@182570L214,4093@182797L9:TsdDeskScreen.kt#k4xko4");
                        TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelLarge();
                        FontWeight bold = FontWeight.INSTANCE.getBold();
                        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                        int $changed$iv = MaterialTheme.$stable;
                        TextKt.m2375Text4IGK_g(str, (Modifier) null, materialTheme.getColorScheme($composer4, $changed$iv).getPrimary(), 0L, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelLarge, $composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                        function32.invoke($this$invoke_u24lambda_u240, $composer4, Integer.valueOf((((54 >> 6) & 112) | 6) & 14));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, 12582918, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda67
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SettingsSectionCard$lambda$393;
                    SettingsSectionCard$lambda$393 = TsdDeskScreenKt.SettingsSectionCard$lambda$393(title, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return SettingsSectionCard$lambda$393;
                }
            });
        }
    }

    private static final void PhotoScanReviewDialog(final PendingPhotoScan scan, final String groupKeyword, final Function2<? super String, ? super MainBucket, Unit> function2, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        MainBucket mainBucket;
        Object value$iv2;
        Object value$iv3;
        String str;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-535037690);
        ComposerKt.sourceInformation($composer3, "C(PhotoScanReviewDialog)P(3!1,2)4105@183021L47,4106@183095L97,4109@183209L54,4170@185956L233,4178@186215L74,4118@183525L19,4119@183561L2369,4116@183458L2837:TsdDeskScreen.kt#k4xko4");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(scan) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(groupKeyword) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-535037690, $dirty2, -1, "com.mohit.officemsgsorter.ui.PhotoScanReviewDialog (TsdDeskScreen.kt:4104)");
            }
            $composer3.startReplaceGroup(-543430836);
            ComposerKt.sourceInformation($composer3, "CC(remember):TsdDeskScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(scan);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(scan.getOcrText(), null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState editedText$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-543428418);
            ComposerKt.sourceInformation($composer3, "CC(remember):TsdDeskScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(scan);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                ClassificationResult detected = scan.getDetected();
                if (detected == null || (mainBucket = detected.getBucket()) == null) {
                    mainBucket = MainBucket.MSG_NO_FROM_TO;
                }
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(mainBucket, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState selectedBucket$delegate = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            Bitmap bitmap = scan.getBitmap();
            $composer3.startReplaceGroup(-543424813);
            ComposerKt.sourceInformation($composer3, "CC(remember):TsdDeskScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(bitmap);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Bitmap bitmap2 = scan.getBitmap();
                value$iv3 = bitmap2 != null ? AndroidImageBitmap_androidKt.asImageBitmap(bitmap2) : null;
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            ImageBitmap thumb = (ImageBitmap) value$iv3;
            $composer3.endReplaceGroup();
            if (Intrinsics.areEqual(scan.getSourceTag(), "PDF")) {
                str = "Scan PDF Letter (" + scan.getPageCount() + " page" + (scan.getPageCount() == 1 ? "" : "s") + ")";
            } else {
                str = "Scan Photo Message";
            }
            final String titleText = str;
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(-1032530498, true, new TsdDeskScreenKt$PhotoScanReviewDialog$1(function2, editedText$delegate, selectedBucket$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1297177988, true, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$PhotoScanReviewDialog$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C4179@186229L50:TsdDeskScreen.kt#k4xko4");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1297177988, $changed2, -1, "com.mohit.officemsgsorter.ui.PhotoScanReviewDialog.<anonymous> (TsdDeskScreen.kt:4179)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$TsdDeskScreenKt.INSTANCE.m6761getLambda48$app_debug(), $composer4, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1561825478, true, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$PhotoScanReviewDialog$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C4118@183527L15:TsdDeskScreen.kt#k4xko4");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1561825478, $changed2, -1, "com.mohit.officemsgsorter.ui.PhotoScanReviewDialog.<anonymous> (TsdDeskScreen.kt:4118)");
                    }
                    TextKt.m2375Text4IGK_g(titleText, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(-1694149223, true, new TsdDeskScreenKt$PhotoScanReviewDialog$4(thumb, scan, editedText$delegate, selectedBucket$delegate, groupKeyword), $composer3, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 9) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda70
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PhotoScanReviewDialog$lambda$401;
                    PhotoScanReviewDialog$lambda$401 = TsdDeskScreenKt.PhotoScanReviewDialog$lambda$401(PendingPhotoScan.this, groupKeyword, function2, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return PhotoScanReviewDialog$lambda$401;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PhotoScanReviewDialog$lambda$395(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MainBucket PhotoScanReviewDialog$lambda$398(MutableState<MainBucket> mutableState) {
        MutableState<MainBucket> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final void FullScreenPhotoDialog(final String path, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object m6865constructorimpl;
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(-1686451582);
        ComposerKt.sourceInformation($composer2, "C(FullScreenPhotoDialog)P(1)4189@186412L106,4195@186646L976,4192@186523L1099:TsdDeskScreen.kt#k4xko4");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(path) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1686451582, $dirty2, -1, "com.mohit.officemsgsorter.ui.FullScreenPhotoDialog (TsdDeskScreen.kt:4188)");
            }
            $composer2.startReplaceGroup(821066359);
            ComposerKt.sourceInformation($composer2, "CC(remember):TsdDeskScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Bitmap decodeFile = BitmapFactory.decodeFile(path);
                    m6865constructorimpl = Result.m6865constructorimpl(decodeFile != null ? AndroidImageBitmap_androidKt.asImageBitmap(decodeFile) : null);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
                }
                value$iv = (ImageBitmap) (Result.m6871isFailureimpl(m6865constructorimpl) ? null : m6865constructorimpl);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final ImageBitmap fullBmp = (ImageBitmap) value$iv;
            $composer2.endReplaceGroup();
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-614919733, true, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$FullScreenPhotoDialog$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    long m3840copywmQWz5c;
                    Composer $composer4;
                    Function0<Unit> function02;
                    long m3840copywmQWz5c2;
                    ComposerKt.sourceInformation($composer3, "C4196@186656L960:TsdDeskScreen.kt#k4xko4");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-614919733, $changed2, -1, "com.mohit.officemsgsorter.ui.FullScreenPhotoDialog.<anonymous> (TsdDeskScreen.kt:4196)");
                        }
                        Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        m3840copywmQWz5c = Color.m3840copywmQWz5c(r8, (r12 & 1) != 0 ? Color.m3844getAlphaimpl(r8) : 0.94f, (r12 & 2) != 0 ? Color.m3848getRedimpl(r8) : 0.0f, (r12 & 4) != 0 ? Color.m3847getGreenimpl(r8) : 0.0f, (r12 & 8) != 0 ? Color.m3845getBlueimpl(Color.INSTANCE.m3868getBlack0d7_KjU()) : 0.0f);
                        Modifier modifier$iv = PaddingKt.m683padding3ABfNKs(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(fillMaxSize$default, m3840copywmQWz5c, null, 2, null), false, null, null, function0, 7, null), Dp.m6302constructorimpl(16));
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        ImageBitmap imageBitmap = fullBmp;
                        Function0<Unit> function03 = function0;
                        ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0 factory$iv$iv$iv = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3335constructorimpl($composer3);
                        Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                        }
                        Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        int i2 = ((48 >> 6) & 112) | 6;
                        BoxScope $this$invoke_u24lambda_u240 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1702299652, "C4212@187236L370:TsdDeskScreen.kt#k4xko4");
                        $composer3.startReplaceGroup(-1024744600);
                        ComposerKt.sourceInformation($composer3, "4205@186977L232");
                        if (imageBitmap != null) {
                            ContentScale fit = ContentScale.INSTANCE.getFit();
                            Modifier materialized$iv$iv2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            $composer4 = $composer3;
                            function02 = function03;
                            ImageKt.m294Image5hnEew(imageBitmap, "Full photo cutting", materialized$iv$iv2, null, fit, 0.0f, null, 0, $composer4, 25008, 232);
                        } else {
                            $composer4 = $composer3;
                            function02 = function03;
                        }
                        $composer4.endReplaceGroup();
                        Modifier statusBarsPadding = WindowInsetsPadding_androidKt.statusBarsPadding($this$invoke_u24lambda_u240.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()));
                        m3840copywmQWz5c2 = Color.m3840copywmQWz5c(r10, (r12 & 1) != 0 ? Color.m3844getAlphaimpl(r10) : 0.16f, (r12 & 2) != 0 ? Color.m3848getRedimpl(r10) : 0.0f, (r12 & 4) != 0 ? Color.m3847getGreenimpl(r10) : 0.0f, (r12 & 8) != 0 ? Color.m3845getBlueimpl(Color.INSTANCE.m3879getWhite0d7_KjU()) : 0.0f);
                        IconButtonKt.IconButton(function02, BackgroundKt.m237backgroundbw27NRU(statusBarsPadding, m3840copywmQWz5c2, RoundedCornerShapeKt.getCircleShape()), false, null, null, ComposableSingletons$TsdDeskScreenKt.INSTANCE.m6762getLambda49$app_debug(), $composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty2 >> 3) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda76
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FullScreenPhotoDialog$lambda$404;
                    FullScreenPhotoDialog$lambda$404 = TsdDeskScreenKt.FullScreenPhotoDialog$lambda$404(path, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return FullScreenPhotoDialog$lambda$404;
                }
            });
        }
    }

    private static final void TrainTimelineSheet(final String targetId, final List<SavedMessageEntity> list, final Set<Long> set, final Map<Long, String> map, final Function0<Unit> function0, final Function0<Unit> function02, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1048139297);
        ComposerKt.sourceInformation($composer2, "C(TrainTimelineSheet)P(5,1!1,4,3)4235@187915L59,4239@188073L7697,4236@187979L7791:TsdDeskScreen.kt#k4xko4");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(targetId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(set) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(map) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function02) ? 131072 : 65536;
        }
        if ((74899 & $dirty) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1048139297, $dirty, -1, "com.mohit.officemsgsorter.ui.TrainTimelineSheet (TsdDeskScreen.kt:4234)");
            }
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2);
            ModalBottomSheetKt.m1924ModalBottomSheetdYc4hso(function02, null, sheetState, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(881233252, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TrainTimelineSheet$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x09d9  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0a91  */
                /* JADX WARN: Removed duplicated region for block: B:110:0x0a9b  */
                /* JADX WARN: Removed duplicated region for block: B:112:0x0a11  */
                /* JADX WARN: Removed duplicated region for block: B:115:0x08ee  */
                /* JADX WARN: Removed duplicated region for block: B:126:0x0b47  */
                /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:129:0x064c  */
                /* JADX WARN: Removed duplicated region for block: B:131:0x04d8 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:132:0x048f  */
                /* JADX WARN: Removed duplicated region for block: B:134:0x039b A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:135:0x0352  */
                /* JADX WARN: Removed duplicated region for block: B:138:0x021e  */
                /* JADX WARN: Removed duplicated region for block: B:24:0x020c  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x0218  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x0340  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x034c  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x0385  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x047d  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x0489  */
                /* JADX WARN: Removed duplicated region for block: B:52:0x04c2  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x0612  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x0694  */
                /* JADX WARN: Removed duplicated region for block: B:93:0x08dc  */
                /* JADX WARN: Removed duplicated region for block: B:96:0x08e8  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke(androidx.compose.foundation.layout.ColumnScope r154, androidx.compose.runtime.Composer r155, int r156) {
                    /*
                        Method dump skipped, instructions count: 2891
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TrainTimelineSheet$1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                }
            }, $composer2, 54), $composer2, ($dirty >> 15) & 14, 384, 4090);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda49
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TrainTimelineSheet$lambda$405;
                    TrainTimelineSheet$lambda$405 = TsdDeskScreenKt.TrainTimelineSheet$lambda$405(targetId, list, set, map, function0, function02, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return TrainTimelineSheet$lambda$405;
                }
            });
        }
    }

    private static final void RemarkEditDialog(final String title, final String initialRemark, final Function1<? super String, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(1883320459);
        ComposerKt.sourceInformation($composer2, "C(RemarkEditDialog)P(3!1,2)4401@195939L57,4415@196460L76,4418@196562L338,4404@196068L27,4405@196112L322,4402@196001L905:TsdDeskScreen.kt#k4xko4");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(initialRemark) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1883320459, $dirty2, -1, "com.mohit.officemsgsorter.ui.RemarkEditDialog (TsdDeskScreen.kt:4400)");
            }
            $composer2.startReplaceGroup(-410758691);
            ComposerKt.sourceInformation($composer2, "CC(remember):TsdDeskScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 112) == 32;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(initialRemark, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState input$delegate = (MutableState) value$iv;
            $composer2.endReplaceGroup();
            AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(-1357808941, true, new TsdDeskScreenKt$RemarkEditDialog$1(function1, input$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-994342443, true, new TsdDeskScreenKt$RemarkEditDialog$2(initialRemark, function1, function0), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-630875945, true, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$RemarkEditDialog$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C4404@196070L23:TsdDeskScreen.kt#k4xko4");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-630875945, $changed2, -1, "com.mohit.officemsgsorter.ui.RemarkEditDialog.<anonymous> (TsdDeskScreen.kt:4404)");
                    }
                    TextKt.m2375Text4IGK_g("Note for " + title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-449142696, true, new TsdDeskScreenKt$RemarkEditDialog$4(input$delegate), $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 9) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$$ExternalSyntheticLambda60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RemarkEditDialog$lambda$409;
                    RemarkEditDialog$lambda$409 = TsdDeskScreenKt.RemarkEditDialog$lambda$409(title, initialRemark, function1, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return RemarkEditDialog$lambda$409;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RemarkEditDialog$lambda$407(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final List<SavedMessageEntity> findTimelineMessages(List<SavedMessageEntity> list, String targetId) {
        List<String> groupValues;
        String str;
        List<String> groupValues2;
        String cleanTarget = StringsKt.trim((CharSequence) targetId).toString();
        String str2 = null;
        MatchResult find$default = Regex.find$default(new Regex("(\\d{4,6})"), cleanTarget, 0, 2, null);
        String coreDigits = (find$default == null || (groupValues2 = find$default.getGroupValues()) == null) ? null : (String) CollectionsKt.getOrNull(groupValues2, 1);
        MatchResult find$default2 = Regex.find$default(new Regex("(?i)(IC[\\s\\-]?\\d{4})"), cleanTarget, 0, 2, null);
        if (find$default2 != null && (groupValues = find$default2.getGroupValues()) != null && (str = (String) CollectionsKt.getOrNull(groupValues, 1)) != null) {
            str2 = StringsKt.replace$default(str, " ", "", false, 4, (Object) null);
        }
        String icToken = str2;
        List<SavedMessageEntity> $this$filter$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            SavedMessageEntity msg = (SavedMessageEntity) element$iv$iv;
            if (StringsKt.equals(msg.getPrimaryId(), cleanTarget, true) || (coreDigits != null && new Regex(new StringBuilder().append("\\b").append(coreDigits).append("\\b").toString()).containsMatchIn(msg.getRawMessage())) || (icToken != null && StringsKt.contains((CharSequence) StringsKt.replace$default(msg.getRawMessage(), " ", "", false, 4, (Object) null), (CharSequence) icToken, true))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$findTimelineMessages$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                SavedMessageEntity it = (SavedMessageEntity) t;
                Long valueOf = Long.valueOf(it.getTimestamp());
                SavedMessageEntity it2 = (SavedMessageEntity) t2;
                return ComparisonsKt.compareValues(valueOf, Long.valueOf(it2.getTimestamp()));
            }
        };
        return CollectionsKt.sortedWith((List) destination$iv$iv, new Comparator() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$findTimelineMessages$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                SavedMessageEntity it = (SavedMessageEntity) t;
                Long valueOf = Long.valueOf(it.getId());
                SavedMessageEntity it2 = (SavedMessageEntity) t2;
                return ComparisonsKt.compareValues(valueOf, Long.valueOf(it2.getId()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> subChipsForBucket(MainBucket bucket) {
        switch (WhenMappings.$EnumSwitchMapping$0[bucket.ordinal()]) {
            case 1:
                return CollectionsKt.listOf((Object[]) new String[]{"ALL", SubTypes.ARRIVAL, SubTypes.DEPARTURE_TURNOUT});
            case 2:
                return CollectionsKt.listOf((Object[]) new String[]{"ALL", SubTypes.DETENTION_CASE, SubTypes.CRO_MRO, SubTypes.STONE_PELTING, SubTypes.PUT_BACK, SubTypes.LATE_START});
            case 3:
                return CollectionsKt.listOf((Object[]) new String[]{"ALL", SubTypes.INTER_DIV_ZONE, SubTypes.TRIAL_RUN, SubTypes.SCRATCH_RAKE, SubTypes.RAKE_INTERCHANGE, SubTypes.POH_RAKE});
            case 4:
                return CollectionsKt.listOf((Object[]) new String[]{"ALL", SubTypes.SHUNTING_PROGRAM, SubTypes.SHUNTING_PLACEMENT});
            default:
                return CollectionsKt.emptyList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long startOfDayMillis() {
        Calendar $this$startOfDayMillis_u24lambda_u24413 = Calendar.getInstance();
        $this$startOfDayMillis_u24lambda_u24413.set(11, 0);
        $this$startOfDayMillis_u24lambda_u24413.set(12, 0);
        $this$startOfDayMillis_u24lambda_u24413.set(13, 0);
        $this$startOfDayMillis_u24lambda_u24413.set(14, 0);
        return $this$startOfDayMillis_u24lambda_u24413.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String dayKeyFromMillis(long ts) {
        String format = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date(ts));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private static final long dayKeyToUtcMillis(String key) {
        Object m6865constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(key));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6871isFailureimpl(m6865constructorimpl)) {
            m6865constructorimpl = null;
        }
        Date parsed = (Date) m6865constructorimpl;
        if (parsed == null) {
            parsed = new Date();
        }
        Calendar localCal = Calendar.getInstance();
        localCal.setTime(parsed);
        Calendar $this$dayKeyToUtcMillis_u24lambda_u24416 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        $this$dayKeyToUtcMillis_u24lambda_u24416.clear();
        $this$dayKeyToUtcMillis_u24lambda_u24416.set(localCal.get(1), localCal.get(2), localCal.get(5));
        return $this$dayKeyToUtcMillis_u24lambda_u24416.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String utcMillisToDayKey(long utcMillis) {
        Calendar utcCal = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        utcCal.setTimeInMillis(utcMillis);
        Calendar localCal = Calendar.getInstance();
        localCal.clear();
        localCal.set(utcCal.get(1), utcCal.get(2), utcCal.get(5));
        return dayKeyFromMillis(localCal.getTimeInMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatDatePillLabel(String key, String todayKey, String yesterdayKey) {
        Object m6865constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(key));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6871isFailureimpl(m6865constructorimpl)) {
            m6865constructorimpl = null;
        }
        Date parsed = (Date) m6865constructorimpl;
        String format = parsed != null ? new SimpleDateFormat("dd MMM", Locale.getDefault()).format(parsed) : key;
        if (Intrinsics.areEqual(key, todayKey)) {
            return "Today • " + format;
        }
        if (Intrinsics.areEqual(key, yesterdayKey)) {
            return "Yesterday • " + format;
        }
        Intrinsics.checkNotNull(format);
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatDateSectionTitle(String key, String todayKey, String yesterdayKey) {
        Object m6865constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(key));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6871isFailureimpl(m6865constructorimpl)) {
            m6865constructorimpl = null;
        }
        Date parsed = (Date) m6865constructorimpl;
        String full = parsed != null ? new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(parsed) : key;
        if (Intrinsics.areEqual(key, todayKey)) {
            return full + " • Today";
        }
        if (Intrinsics.areEqual(key, yesterdayKey)) {
            return full + " • Yesterday";
        }
        Intrinsics.checkNotNull(full);
        return full;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnnotatedString formatWhatsAppBold(String raw) {
        AnnotatedString.Builder $this$formatWhatsAppBold_u24lambda_u24422 = new AnnotatedString.Builder(0, 1, null);
        int cursor = 0;
        for (MatchResult match : Regex.findAll$default(WhatsAppBoldRegex, raw, 0, 2, null)) {
            if (match.getRange().getFirst() > cursor) {
                String substring = raw.substring(cursor, match.getRange().getFirst());
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                $this$formatWhatsAppBold_u24lambda_u24422.append(substring);
            }
            SpanStyle style$iv = new SpanStyle(0L, 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65531, (DefaultConstructorMarker) null);
            int index$iv = $this$formatWhatsAppBold_u24lambda_u24422.pushStyle(style$iv);
            try {
                $this$formatWhatsAppBold_u24lambda_u24422.append(match.getGroupValues().get(1));
                Unit unit = Unit.INSTANCE;
                $this$formatWhatsAppBold_u24lambda_u24422.pop(index$iv);
                cursor = match.getRange().getLast() + 1;
            } catch (Throwable th) {
                $this$formatWhatsAppBold_u24lambda_u24422.pop(index$iv);
                throw th;
            }
        }
        if (cursor < raw.length()) {
            String substring2 = raw.substring(cursor);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            $this$formatWhatsAppBold_u24lambda_u24422.append(substring2);
        }
        return $this$formatWhatsAppBold_u24lambda_u24422.toAnnotatedString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildShiftDigest(String title, List<SavedMessageEntity> list) {
        Object element$iv;
        String dateLabel;
        Object answer$iv$iv$iv;
        String dateLabel2 = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(new Date());
        List<SavedMessageEntity> $this$groupBy$iv = list;
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            SavedMessageEntity it = (SavedMessageEntity) element$iv$iv;
            String bucket = it.getBucket();
            Object value$iv$iv$iv = destination$iv$iv.get(bucket);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(bucket, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
        }
        Map grouped = destination$iv$iv;
        StringBuilder $this$buildShiftDigest_u24lambda_u24429 = new StringBuilder();
        StringBuilder append = $this$buildShiftDigest_u24lambda_u24429.append("*" + title + "* (" + dateLabel2 + ")");
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        char c = '\n';
        Intrinsics.checkNotNullExpressionValue(append.append('\n'), "append(...)");
        StringBuilder append2 = $this$buildShiftDigest_u24lambda_u24429.append("Total: " + list.size());
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append2.append('\n'), "append(...)");
        for (MainBucket bucket2 : MainBucket.getEntries()) {
            List list2 = (List) grouped.get(bucket2.name());
            if (list2 == null) {
                list2 = CollectionsKt.emptyList();
            }
            final Comparator comparator = new Comparator() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$buildShiftDigest$lambda$429$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    SavedMessageEntity it2 = (SavedMessageEntity) t;
                    Long valueOf = Long.valueOf(it2.getTimestamp());
                    SavedMessageEntity it3 = (SavedMessageEntity) t2;
                    return ComparisonsKt.compareValues(valueOf, Long.valueOf(it3.getTimestamp()));
                }
            };
            List<SavedMessageEntity> items = CollectionsKt.sortedWith(list2, new Comparator() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$buildShiftDigest$lambda$429$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    SavedMessageEntity it2 = (SavedMessageEntity) t;
                    Long valueOf = Long.valueOf(it2.getId());
                    SavedMessageEntity it3 = (SavedMessageEntity) t2;
                    return ComparisonsKt.compareValues(valueOf, Long.valueOf(it3.getId()));
                }
            });
            if (items.isEmpty()) {
                grouped = grouped;
            } else {
                Intrinsics.checkNotNullExpressionValue($this$buildShiftDigest_u24lambda_u24429.append(c), "append(...)");
                StringBuilder append3 = $this$buildShiftDigest_u24lambda_u24429.append("*" + bucket2.getTitle() + " (" + items.size() + "):*");
                Intrinsics.checkNotNullExpressionValue(append3, "append(...)");
                Intrinsics.checkNotNullExpressionValue(append3.append(c), "append(...)");
                for (SavedMessageEntity item : items) {
                    String primaryId = item.getPrimaryId();
                    if (StringsKt.isBlank(primaryId)) {
                        primaryId = TsdThemeKt.formatSubTypeLabel(item.getSubType());
                    }
                    String idPart = primaryId;
                    Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{item.getRouteOrLocation(), item.getMetricOrTime()});
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv) {
                        String it2 = (String) element$iv$iv2;
                        if (StringsKt.isBlank(it2)) {
                            dateLabel = dateLabel2;
                        } else {
                            dateLabel = dateLabel2;
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                        dateLabel2 = dateLabel;
                    }
                    String dateLabel3 = dateLabel2;
                    String meta = CollectionsKt.joinToString$default((List) destination$iv$iv2, " • ", null, null, 0, null, null, 62, null);
                    Sequence $this$firstOrNull$iv = StringsKt.lineSequence(item.getRawMessage());
                    Iterator<String> it3 = $this$firstOrNull$iv.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            element$iv = it3.next();
                            String it4 = (String) element$iv;
                            if (!StringsKt.isBlank(it4)) {
                                break;
                            }
                        } else {
                            element$iv = null;
                            break;
                        }
                    }
                    String str = (String) element$iv;
                    if (str == null) {
                        str = "";
                    }
                    String previewLine = StringsKt.take(str, 90);
                    Map grouped2 = grouped;
                    $this$buildShiftDigest_u24lambda_u24429.append("• " + idPart);
                    if (!StringsKt.isBlank(meta)) {
                        $this$buildShiftDigest_u24lambda_u24429.append(" [" + meta + "]");
                    }
                    if (!StringsKt.isBlank(previewLine)) {
                        $this$buildShiftDigest_u24lambda_u24429.append(" — " + previewLine);
                    }
                    Intrinsics.checkNotNullExpressionValue($this$buildShiftDigest_u24lambda_u24429.append('\n'), "append(...)");
                    c = '\n';
                    grouped = grouped2;
                    dateLabel2 = dateLabel3;
                }
                grouped = grouped;
            }
        }
        String dateLabel4 = $this$buildShiftDigest_u24lambda_u24429.toString();
        Intrinsics.checkNotNullExpressionValue(dateLabel4, "toString(...)");
        return StringsKt.trim((CharSequence) dateLabel4).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatTimestamp(long ts) {
        long diffMins = RangesKt.coerceAtLeast((System.currentTimeMillis() - ts) / 60000, 0L);
        if (DateUtils.isToday(ts)) {
            String clock = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date(ts));
            if (diffMins < 2) {
                return clock + " • Now";
            }
            if (diffMins < 60) {
                return clock + " • " + diffMins + "m";
            }
            Intrinsics.checkNotNull(clock);
            return clock;
        }
        String format = new SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(new Date(ts));
        Intrinsics.checkNotNull(format);
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copyToClipboard(Context context, String text) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager cm = (ClipboardManager) systemService;
        cm.setPrimaryClip(ClipData.newPlainText("TSD Desk", text));
        Toast.makeText(context, "Copied to clipboard", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dialPhoneNumber(Context context, String phone) {
        Object m6865constructorimpl;
        String $this$filterTo$iv$iv = phone;
        Appendable destination$iv$iv = new StringBuilder();
        int index$iv$iv = 0;
        int length = $this$filterTo$iv$iv.length();
        while (true) {
            if (index$iv$iv >= length) {
                break;
            }
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv) || element$iv$iv == '+') {
                destination$iv$iv.append(element$iv$iv);
            }
            index$iv$iv++;
        }
        String clean = ((StringBuilder) destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue(clean, "toString(...)");
        if (StringsKt.isBlank(clean)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + clean));
        try {
            Result.Companion companion = Result.INSTANCE;
            context.startActivity(intent);
            m6865constructorimpl = Result.m6865constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6868exceptionOrNullimpl(m6865constructorimpl) != null) {
            Toast.makeText(context, "No dialer app found", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shareText(Context context, String text) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", text);
        context.startActivity(Intent.createChooser(intent, "Share message"));
    }
}
