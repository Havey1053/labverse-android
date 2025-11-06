package com.example.labverse.ui.paper;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.labverse.data.model.Citation;
import com.example.labverse.data.model.Paper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PaperDetailViewModel extends ViewModel {

    private final MutableLiveData<Paper> paper = new MutableLiveData<>();
    private final MutableLiveData<List<Citation>> citations = new MutableLiveData<>();

    public PaperDetailViewModel() {
        loadMockData();
    }

    public LiveData<Paper> getPaper() {
        return paper;
    }

    public LiveData<List<Citation>> getCitations() {
        return citations;
    }

    private void loadMockData() {
        // Mock Paper data from paper-detail.html
        // Paper constructor: id, title, authors, journal, year, volume, issue, pages, doi, abstractText, pdfUrl, tags
        Paper mockPaper = new Paper(
                "paper_transformer",
                "Attention Is All You Need",
                Arrays.asList("Ashish Vaswani", "et al."),
                "NeurIPS",
                2017,
                30,
                1,
                "5998-6008",
                "10.48550/arXiv.1706.03762",
                "The dominant sequence transduction models are based on complex recurrent or convolutional neural " +
                        "networks that include an encoder and a decoder. The best performing models also connect the " +
                        "encoder and decoder through an attention mechanism. We propose a new simple network architecture, the " +
                        "Transformer, based solely on attention mechanisms, dispensing with recurrence and convolutions " +
                        "entirely...",
                null,
                Arrays.asList("NLP", "Transformers", "Machine Learning")
        );
        paper.setValue(mockPaper);

        // Mock Citations data from paper-detail.html
        List<Citation> mockCitations = new ArrayList<>();
        mockCitations.add(new Citation(
                Arrays.asList("Vaswani, Ashish", "Shazeer, Noam", "Parmar, Niki", "et al."),
                "Attention Is All You Need",
                "Advances in Neural Information Processing Systems",
                "NeurIPS",
                "30",
                2017,
                "10.48550/arXiv.1706.03762"
        ));
        mockCitations.add(new Citation(
                Arrays.asList("Bahdanau, Dzmitry", "Cho, Kyunghyun", "Bengio, Yoshua"),
                "Neural Machine Translation by Jointly Learning to Align and Translate",
                "International Conference on Learning Representations",
                "ICLR",
                "",
                2015,
                "10.48550/arXiv.1409.0473"
        ));
        citations.setValue(mockCitations);
    }
}
