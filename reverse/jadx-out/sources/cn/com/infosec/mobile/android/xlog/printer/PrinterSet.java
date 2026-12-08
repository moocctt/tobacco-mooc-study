package cn.com.infosec.mobile.android.xlog.printer;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PrinterSet implements Printer {
    private Printer[] printers;

    public PrinterSet(Printer... printerArr) {
        this.printers = printerArr;
    }

    @Override // cn.com.infosec.mobile.android.xlog.printer.Printer
    public void println(int i, String str, String str2) {
        for (Printer printer : this.printers) {
            printer.println(i, str, str2);
        }
    }
}
