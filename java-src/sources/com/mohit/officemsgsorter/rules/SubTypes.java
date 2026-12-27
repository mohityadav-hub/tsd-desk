package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: ClassificationModels.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mohit/officemsgsorter/rules/SubTypes;", "", "<init>", "()V", "MSG_GENERAL", "", "DETENTION_CASE", "CRO_MRO", "STONE_PELTING", "LATE_START", "JOINT_NOTE", "SHUNTING_PROGRAM", "SHUNTING_PLACEMENT", "INTER_DIV_ZONE", "TRUCK_MOVEMENT", "TRIAL_RUN", "SCRATCH_RAKE", "RAKE_INTERCHANGE", "POH_RAKE", SubTypes.ARRIVAL, "DEPARTURE_TURNOUT", "PUT_BACK", "DAILY_POSITION", "TT_WRP", SubTypes.CUSTOM_RULE, "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final class SubTypes {
    public static final int $stable = 0;
    public static final String ARRIVAL = "ARRIVAL";
    public static final String CRO_MRO = "CRO / MRO";
    public static final String CUSTOM_RULE = "CUSTOM_RULE";
    public static final String DAILY_POSITION = "DAILY POSITION";
    public static final String DEPARTURE_TURNOUT = "DEP / TURNOUT";
    public static final String DETENTION_CASE = "DETENTION";
    public static final SubTypes INSTANCE = new SubTypes();
    public static final String INTER_DIV_ZONE = "INTER-DIV / ZONE";
    public static final String JOINT_NOTE = "JOINT NOTE";
    public static final String LATE_START = "LATE START";
    public static final String MSG_GENERAL = "OFFICIAL_MSG";
    public static final String POH_RAKE = "POH RAKE";
    public static final String PUT_BACK = "PUT BACK";
    public static final String RAKE_INTERCHANGE = "INTERCHANGE";
    public static final String SCRATCH_RAKE = "SCRATCH RAKE";
    public static final String SHUNTING_PLACEMENT = "PLACEMENT / LINE";
    public static final String SHUNTING_PROGRAM = "SHUNTING PROG";
    public static final String STONE_PELTING = "STONE PELTING";
    public static final String TRIAL_RUN = "TRIAL RUN";
    public static final String TRUCK_MOVEMENT = "TRUCK (MC/TC)";
    public static final String TT_WRP = "TT / WRP";

    private SubTypes() {
    }
}
