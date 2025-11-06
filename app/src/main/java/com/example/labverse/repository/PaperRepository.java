package com.example.labverse.repository;

import com.example.labverse.data.model.Paper;
import com.example.labverse.data.model.FilterState;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class PaperRepository {

    private final List<Paper> MOCK_PAPERS = new ArrayList<>();
    private final Map<String, Paper> papersById = new HashMap<>();

    @Inject
    public PaperRepository() {
        // Paper constructor: id, title, authors, journal, year, volume, issue, pages, doi, abstractText, pdfUrl, tags
        MOCK_PAPERS.add(new Paper("p1", "A Survey of Quantum Computing Technology", Arrays.asList("Chen, X.", "et al."), "IEEE Transactions", 2023, 45, 3, "120-145", "10.1109/QCT.2023.001", "This survey explores recent advances in quantum computing technology...", null, Arrays.asList("Quantum", "Algorithms")));
        MOCK_PAPERS.add(new Paper("p2", "Ethical Frameworks for Artificial Intelligence", Arrays.asList("Garcia, M.", "Lee, S."), "Journal of Medical Ethics", 2021, 47, 2, "85-102", "10.1136/medethics.2021.001", "We propose ethical frameworks for AI in healthcare applications...", null, Arrays.asList("AI", "Ethics", "Healthcare")));
        MOCK_PAPERS.add(new Paper("p3", "Deep Learning for Natural Language Processing", Arrays.asList("Kim, Y."), "ACL", 2014, 1, 1, "1746-1751", "10.3115/v1/P14-1162", "Convolutional neural networks applied to NLP tasks...", null, Arrays.asList("NLP", "Deep Learning")));
        MOCK_PAPERS.add(new Paper("p4", "The Impact of Climate Change on Biodiversity", Arrays.asList("Johnson, A.", "Williams, B."), "Nature", 2022, 610, 7931, "123-130", "10.1038/nature.2022.001", "Climate change poses unprecedented threats to global biodiversity...", null, Arrays.asList("Climate Change", "Ecology")));
        MOCK_PAPERS.add(new Paper("p5", "Advances in Renewable Energy Sources", Arrays.asList("Patel, R.", "Smith, J."), "Energy Journal", 2020, 41, 4, "45-78", "10.5547/01956574.41.4.rpat", "Recent technological advances in solar and wind energy systems...", null, Arrays.asList("Renewable Energy", "Solar")));
        MOCK_PAPERS.add(new Paper("p6", "Blockchain Technology and its Applications", Arrays.asList("Nakamoto, S."), "Bitcoin Whitepaper", 2008, 1, 1, "1-9", "10.bitcoin/whitepaper.2008", "A peer-to-peer electronic cash system...", null, Arrays.asList("Blockchain", "Cryptocurrency")));
        MOCK_PAPERS.add(new Paper("p7", "Genetic Editing with CRISPR-Cas9", Arrays.asList("Doudna, J.", "Charpentier, E."), "Science", 2012, 337, 6096, "816-821", "10.1126/science.1225829", "A programmable dual-RNA-guided DNA endonuclease...", null, Arrays.asList("Genetics", "CRISPR")));
        MOCK_PAPERS.add(new Paper("p8", "Exploring the Microbiome's Role in Human Health", Arrays.asList("Knight, R."), "Cell", 2015, 162, 1, "5-7", "10.1016/j.cell.2015.06.017", "The human microbiome influences health and disease...", null, Arrays.asList("Microbiome", "Health")));
        MOCK_PAPERS.add(new Paper("p9", "The Psychology of Decision Making", Arrays.asList("Kahneman, D.", "Tversky, A."), "Psychological Review", 1979, 86, 4, "313-327", "10.1037/0033-295X.86.4.313", "Prospect theory: An analysis of decision under risk...", null, Arrays.asList("Psychology", "Behavioral Economics")));
        MOCK_PAPERS.add(new Paper("p10", "Machine Learning in Drug Discovery", Arrays.asList("Brown, D.", "Gupta, A."), "Journal of Cheminformatics", 2019, 11, 1, "1-15", "10.1186/s13321.019.001", "Applications of machine learning in pharmaceutical research...", null, Arrays.asList("Machine Learning", "Pharma")));
        MOCK_PAPERS.add(new Paper("p11", "The Future of Urban Transportation", Arrays.asList("Miller, P."), "Transportation Research", 2023, 125, 2, "234-256", "10.1016/j.tra.2023.001", "Emerging trends in urban mobility and autonomous vehicles...", null, Arrays.asList("Urban Planning", "Mobility")));
        MOCK_PAPERS.add(new Paper("p12", "A Review of Augmented Reality Technologies", Arrays.asList("Lee, H.", "Choi, J."), "IEEE VR", 2018, 25, 5, "567-589", "10.1109/VR.2018.001", "Comprehensive review of AR hardware and software systems...", null, Arrays.asList("AR", "Virtual Reality")));
        MOCK_PAPERS.add(new Paper("p13", "Cybersecurity Threats in the IoT Era", Arrays.asList("Davis, L.", "Moore, K."), "Journal of Cybersecurity", 2021, 7, 1, "45-62", "10.1093/cybsec/tyab001", "Analysis of security vulnerabilities in IoT devices...", null, Arrays.asList("IoT", "Security")));
        MOCK_PAPERS.add(new Paper("p14", "Sustainable Agriculture and Food Systems", Arrays.asList("Green, S."), "Journal of Sustainable Agriculture", 2017, 41, 3, "178-195", "10.1080/10440046.2017.001", "Strategies for sustainable food production systems...", null, Arrays.asList("Sustainability", "Food")));
        MOCK_PAPERS.add(new Paper("p15", "The Role of Gut Bacteria in Mental Health", Arrays.asList("Cryan, J.F.", "Dinan, T.G."), "Neurobiology of Disease", 2012, 85, 1, "12-23", "10.1016/j.nbd.2012.001", "The microbiome-gut-brain axis in psychiatry...", null, Arrays.asList("Microbiome", "Psychiatry")));
        MOCK_PAPERS.add(new Paper("p16", "Generative Adversarial Networks: An Overview", Arrays.asList("Goodfellow, I.", "et al."), "NIPS", 2014, 27, 1, "2672-2680", "arXiv:1406.2661", "A framework for estimating generative models via adversarial process...", null, Arrays.asList("GANs", "Deep Learning", "AI")));
        MOCK_PAPERS.add(new Paper("p17", "Gravitational Waves Detection: A New Window to the Universe", Arrays.asList("Abbott, B.P.", "LIGO Scientific Collaboration"), "Physical Review Letters", 2016, 116, 6, "061102", "10.1103/PhysRevLett.116.061102", "Observation of gravitational waves from binary black hole merger...", null, Arrays.asList("Physics", "Astronomy", "LIGO")));

        for (Paper paper : MOCK_PAPERS) {
            papersById.put(paper.getId(), paper);
        }
    }

    public List<Paper> getAllPapers() {
        return new ArrayList<>(MOCK_PAPERS);
    }

    public Paper getPaperById(String paperId) {
        return papersById.get(paperId);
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