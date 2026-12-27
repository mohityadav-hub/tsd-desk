package com.google.android.datatransport.runtime.retries;

/* loaded from: classes9.dex */
public interface RetryStrategy<TInput, TResult> {
    TInput shouldRetry(TInput tinput, TResult tresult);
}
