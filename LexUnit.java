public class LexUnit {
    private String wordForm;
    private String[] synonyms;
    private int synonymCount;

    public LexUnit() {
        wordForm = null;
        synonyms = new String[2];
        synonymCount = 0;
    }

    public LexUnit(String wordForm) {
        this.wordForm = wordForm;
        synonyms = new String[2];
        synonymCount = 0;
    }

    public String getWordForm() {
        return wordForm;
    }

    public void setWordForm(String wordForm) {
        this.wordForm = wordForm;
    }

    public String[] getSynonyms() {
        String[] copy = new String[synonymCount];
        int j = 0;
        while (j < synonymCount) {
            copy[j] = synonyms[j];
            j++;
        }
        return copy;
    }

    public int getNumSynonyms() {
        return synonymCount;
    }

    public void addSynonym(String aSynonym) {
        if (synonymCount == synonyms.length) {
            String[] bigger = new String[synonyms.length * 2];
            for (int i = 0; i < synonyms.length; i++) {
                bigger[i] = synonyms[i];
            }
            synonyms = bigger;
        }
        synonyms[synonymCount] = aSynonym;
        synonymCount++;
    }

    public String toString() {
        String result = "Word: " + wordForm + ", Number of synonyms: " + synonymCount + ", Synonyms: ";
        int j = 0;
        while (j < synonymCount) {
            result = result + synonyms[j];
            if (j < synonymCount - 1) {
                result = result + ", ";
            }
            j++;
        }
        return result;
    }
}