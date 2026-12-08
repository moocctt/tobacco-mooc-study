package com.zxy.studentapp.business.epub.controller;

import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class LanguageChooser extends DialogFragment {
    int book;
    String[] languages;
    ArrayList<Integer> mSelectedItems;
    int number_selected_elements;
    boolean[] selected;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.controller.LanguageChooser$1, reason: invalid class name */
    class AnonymousClass1 implements DialogInterface.OnMultiChoiceClickListener {
        final /* synthetic */ LanguageChooser this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final LanguageChooser this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public void onClick(DialogInterface dialog, int which, boolean isChecked) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.controller.LanguageChooser$2, reason: invalid class name */
    class AnonymousClass2 implements DialogInterface.OnClickListener {
        final /* synthetic */ LanguageChooser this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final LanguageChooser this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int id) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.controller.LanguageChooser$3, reason: invalid class name */
    class AnonymousClass3 implements DialogInterface.OnClickListener {
        final /* synthetic */ LanguageChooser this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(final LanguageChooser this$0) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int id) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return null;
    }
}
