package com.example.labverse.repository;


import com.example.labverse.data.model.Paper;
import com.example.labverse.data.model.PaperStatus;
import com.example.labverse.data.model.FilterState;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class PaperRepository {

    private final List<Paper> MOCK_PAPERS = new ArrayList<>();

    @Inject
    public PaperRepository() {
        MOCK_PAPERS.add(new Paper("p1", "A Survey of Quantum Computing Technology", Arrays.asList("Chen, X.", "et al."), "IEEE Transactions", 2023, Arrays.asList("Quantum", "Algorithms"), PaperStatus.READING));
        MOCK_PAPERS.add(new Paper("p2", "Ethical Frameworks for Artificial Intelligence", Arrays.asList("Garcia, M.", "Lee, S."), "Journal of Medical Ethics", 2021, Arrays.asList("AI", "Ethics", "Healthcare"), PaperStatus.UNREAD));
        MOCK_PAPERS.add(new Paper("p3", "Deep Learning for Natural Language Processing", Arrays.asList("Kim, Y."), "ACL", 2014, Arrays.asList("NLP", "Deep Learning"), PaperStatus.READING));
        MOCK_PAPERS.add(new Paper("p4", "The Impact of Climate Change on Biodiversity", Arrays.asList("Johnson, A.", "Williams, B."), "Nature", 2022, Arrays.asList("Climate Change", "Ecology"), PaperStatus.UNREAD));
        MOCK_PAPERS.add(new Paper("p5", "Advances in Renewable Energy Sources", Arrays.asList("Patel, R.", "Smith, J."), "Energy Journal", 2020, Arrays.asList("Renewable Energy", "Solar"), PaperStatus.READING));
        MOCK_PAPERS.add(new Paper("p6", "Blockchain Technology and its Applications", Arrays.asList("Nakamoto, S."), "Bitcoin Whitepaper", 2008, Arrays.asList("Blockchain", "Cryptocurrency"), PaperStatus.READING));
        MOCK_PAPERS.add(new Paper("p7", "Genetic Editing with CRISPR-Cas9", Arrays.asList("Doudna, J.", "Charpentier, E."), "Science", 2012, Arrays.asList("Genetics", "CRISPR"), PaperStatus.READING));
        MOCK_PAPERS.add(new Paper("p8", "Exploring the Microbiome's Role in Human Health", Arrays.asList("Knight, R."), "Cell", 2015, Arrays.asList("Microbiome", "Health"), PaperStatus.UNREAD));
        MOCK_PAPERS.add(new Paper("p9", "The Psychology of Decision Making", Arrays.asList("Kahneman, D.", "Tversky, A."), "Psychological Review", 1979, Arrays.asList("Psychology", "Behavioral Economics"), PaperStatus.READING));
        MOCK_PAPERS.add(new Paper("p10", "Machine Learning in Drug Discovery", Arrays.asList("Brown, D.", "Gupta, A."), "Journal of Cheminformatics", 2019, Arrays.asList("Machine Learning", "Pharma"), PaperStatus.UNREAD));
        MOCK_PAPERS.add(new Paper("p11", "The Future of Urban Transportation", Arrays.asList("Miller, P."), "Transportation Research", 2023, Arrays.asList("Urban Planning", "Mobility"), PaperStatus.READING));
        MOCK_PAPERS.add(new Paper("p12", "A Review of Augmented Reality Technologies", Arrays.asList("Lee, H.", "Choi, J."), "IEEE VR", 2018, Arrays.asList("AR", "Virtual Reality"), PaperStatus.READING));
        MOCK_PAPERS.add(new Paper("p13", "Cybersecurity Threats in the IoT Era", Arrays.asList("Davis, L.", "Moore, K."), "Journal of Cybersecurity", 2021, Arrays.asList("IoT", "Security"), PaperStatus.UNREAD));
        MOCK_PAPERS.add(new Paper("p14", "Sustainable Agriculture and Food Systems", Arrays.asList("Green, S."), "Journal of Sustainable Agriculture", 2017, Arrays.asList("Sustainability", "Food"), PaperStatus.READING));
        MOCK_PAPERS.add(new Paper("p15", "The Role of Gut Bacteria in Mental Health", Arrays.asList("Cryan, J.F.", "Dinan, T.G."), "Neurobiology of Disease", 2012, Arrays.asList("Microbiome", "Psychiatry"), PaperStatus.READING));
        MOCK_PAPERS.add(new Paper("p16", "Generative Adversarial Networks: An Overview", Arrays.asList("Goodfellow, I.", "et al."), "NIPS", 2014, Arrays.asList("GANs", "Deep Learning", "AI"), PaperStatus.READING));
        MOCK_PAPERS.add(new Paper("p17", "Gravitational Waves Detection: A New Window to the Universe", Arrays.asList("Abbott, B.P.", "LIGO Scientific Collaboration"), "Physical Review Letters", 2016, Arrays.asList("Physics", "Astronomy", "LIGO"), PaperStatus.UNREAD));
    }


    private boolean checkSearchQuery(Paper paper, String query) {
        if (query == null || query.trim().isEmpty()) {
            return true;
        }

        String lowerQuery = query.toLowerCase();
        if (paper.getTitle().toLowerCase().contains(lowerQuery)) {
            return true;
        }

        if (paper.getAuthors().stream().anyMatch(author -> author.toLowerCase().contains(lowerQuery))) {
            return true;
        }

        if (paper.getTags().stream().anyMatch(tag -> tag.toLowerCase().contains(lowerQuery))) {
            return true;
        }

        return false;
    }
    public List<Paper> getFilteredPapers(FilterState state, String query) {
        FilterState filterState = (state == null) ? FilterState.createDefault() : state;

        return MOCK_PAPERS.stream()
                .filter(paper -> paper.getYear() >= filterState.getMinYear() && paper.getYear() <= filterState.getMaxYear())
                .filter(paper -> filterState.getJournals().isEmpty() || filterState.getJournals().contains(paper.getJournal()))
                .filter(paper -> filterState.getStatuses().isEmpty() || filterState.getStatuses().contains(paper.getStatus()))
                .filter(paper -> filterState.getAuthors().isEmpty() ||
                        paper.getAuthors().stream().anyMatch(author -> filterState.getAuthors().stream()
                                .anyMatch(filterAuthor -> author.toLowerCase().contains(filterAuthor.toLowerCase()))))
                .filter(paper -> filterState.getKeywords().isEmpty() ||
                        paper.getTags().stream().anyMatch(tag -> filterState.getKeywords().stream()
                                .anyMatch(filterKeyword -> tag.toLowerCase().contains(filterKeyword.toLowerCase()))))
                .filter(paper -> checkSearchQuery(paper, query))

                .collect(Collectors.toList());
    }
}