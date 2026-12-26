package androidx.core.widget;

import p_0048.O_0013;
import android.text.Editable;
import android.text.TextWatcher;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes.dex */
public final class TextViewKt$addTextChangedListener$textWatcher$1 implements TextWatcher {
    final /* synthetic */ Function1<Editable, O_0013> $afterTextChanged;
    final /* synthetic */ Function4<CharSequence, Integer, Integer, Integer, O_0013> $beforeTextChanged;
    final /* synthetic */ Function4<CharSequence, Integer, Integer, Integer, O_0013> $onTextChanged;

    /* JADX WARN: Multi-variable type inference failed */
    public TextViewKt$addTextChangedListener$textWatcher$1(Function1<? super Editable, O_0013> function1, Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, O_0013> function4, Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, O_0013> function5) {
        this.$afterTextChanged = (Function1) function1;
        this.$beforeTextChanged = (Function4) function4;
        this.$onTextChanged = (Function4) function5;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.$afterTextChanged.invoke(editable);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.$beforeTextChanged.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.$onTextChanged.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
