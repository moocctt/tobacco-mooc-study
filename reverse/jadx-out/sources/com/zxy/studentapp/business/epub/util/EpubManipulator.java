package com.zxy.studentapp.business.epub.util;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import nl.siegmann.epublib.domain.Book;
import nl.siegmann.epublib.domain.SpineReference;
import nl.siegmann.epublib.domain.TOCReference;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class EpubManipulator {
    private static Context context;
    private static String location = Environment.getExternalStorageDirectory() + "/epubtemp/";
    private String actualCSS;
    private String[][] audio;
    private List<String> availableLanguages;
    private Book book;
    private List<ContentItem> children;
    private int currentLanguage;
    private String currentPage;
    private int currentSpineElementIndex;
    private String decompressedFolder;
    private String fileName;
    FileInputStream fs;
    private int pageCount;
    private String pathOPF;
    private String[] spineElementPaths;
    private List<Boolean> translations;
    private Map<String, String> urlMap;

    /* JADX WARN: Invalid debug info offset */
    public EpubManipulator(String fileName, String folder, int spineIndex, int language, Context theContext) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x00ae
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public EpubManipulator(java.lang.String r10, java.lang.String r11, android.content.Context r12) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.util.EpubManipulator.<init>(java.lang.String, java.lang.String, android.content.Context):void");
    }

    /* JADX WARN: Invalid debug info offset */
    private void adjustAudioLinks() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void audioExtractor(String page) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void deleteDir(File f) {
    }

    /* JADX WARN: Invalid debug info offset */
    private ArrayList<String> getAudioSources(String audioTag) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private ArrayList<String> getAudioTags(String page) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static String getPathOPF(String unzipDir) throws IOException {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static String getS(int id) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private int languageIndexFromID(String id) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void pages(List<SpineReference> spineList, List<String> pages) {
    }

    /* JADX WARN: Invalid debug info offset */
    private String readPage(String path) {
        return null;
    }

    public static List removeDuplicate(List list) {
        return list;
    }

    /* JADX WARN: Invalid debug info offset */
    private boolean writePage(String path, String xhtml) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void addCSS(String[] settings) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0070
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void changeDirName(java.lang.String r7) {
        /*
            r6 = this;
            return
        L76:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.util.EpubManipulator.changeDirName(java.lang.String):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void closeStream() throws IOException {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x00ed
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void createTocFile() {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.util.EpubManipulator.createTocFile():void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void destroy() throws IOException {
    }

    /* JADX WARN: Invalid debug info offset */
    public String[][] getAudio() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public List<ContentItem> getChildren() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getCurrentLanguage() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getCurrentPageURL() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getCurrentSpineElementIndex() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getDecompressedFolder() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getFileName() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String[] getLanguages() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getPageIndex(String page) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getPageLanguage(String page) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getPageSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getSpineElementPath(int elementIndex) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> getUrlMap() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String goToNextChapter() throws Exception {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String goToPage(int page) throws Exception {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String goToPage(int page, int lang) throws Exception {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public boolean goToPage(java.lang.String r3) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L17:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.util.EpubManipulator.goToPage(java.lang.String):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    public String goToPreviousChapter() throws Exception {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String metadata() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String r_createTocFile(TOCReference e) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setLanguage(int lang) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setLanguage(String lang) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    public String tableOfContents() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void unzip(String inputZip, String destinationDirectory) throws IOException {
    }
}
