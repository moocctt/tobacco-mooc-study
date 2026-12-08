package com.zxy.studentapp.business.asr.bean;

import java.util.List;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class AsrResultBean {
    private String best_result;
    private int error;
    private OriginResultBean origin_result;
    private String result_type;
    private List<String> results_recognition;

    public static class OriginResultBean {
        private long corpus_no;
        private int err_no;
        private ResultBean result;
        private String sn;

        public static class ResultBean {
            private List<String> word;

            /* JADX WARN: Invalid debug info offset */
            public List<String> getWord() {
                return null;
            }

            /* JADX WARN: Invalid debug info offset */
            public void setWord(List<String> word) {
            }
        }

        /* JADX WARN: Invalid debug info offset */
        public long getCorpus_no() {
            return 0L;
        }

        /* JADX WARN: Invalid debug info offset */
        public int getErr_no() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public ResultBean getResult() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public String getSn() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public void setCorpus_no(long corpus_no) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setErr_no(int err_no) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setResult(ResultBean result) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setSn(String sn) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public String getBest_result() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getError() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public OriginResultBean getOrigin_result() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getResult_type() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public List<String> getResults_recognition() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setBest_result(String best_result) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setError(int error) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setOrigin_result(OriginResultBean origin_result) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setResult_type(String result_type) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setResults_recognition(List<String> results_recognition) {
    }
}
