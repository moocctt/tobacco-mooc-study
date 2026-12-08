package cn.com.infosec.mobile.android.xlog.formatter.message.xml;

import cn.com.infosec.mobile.android.xlog.internal.Platform;
import cn.com.infosec.mobile.android.xlog.internal.SystemCompat;
import java.io.StringReader;
import java.io.StringWriter;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DefaultXmlFormatter implements XmlFormatter {
    private static final int XML_INDENT = 4;

    @Override // cn.com.infosec.mobile.android.xlog.formatter.Formatter
    public String format(String str) {
        if (str == null || str.trim().length() == 0) {
            Platform.get().warn("XML empty.");
            return "";
        }
        try {
            StreamSource streamSource = new StreamSource(new StringReader(str));
            StreamResult streamResult = new StreamResult(new StringWriter());
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty("indent", "yes");
            transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", String.valueOf(4));
            transformerNewTransformer.transform(streamSource, streamResult);
            return streamResult.getWriter().toString().replaceFirst(">", ">" + SystemCompat.lineSeparator);
        } catch (Exception e) {
            Platform.get().warn(e.getMessage());
            return str;
        }
    }
}
