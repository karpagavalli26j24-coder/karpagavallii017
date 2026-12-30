package com.example.persona.database;

import com.example.persona.models.Biography;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Pure Java repository of detailed biographies (early life, education,
 * achievements, contributions, and historical importance) for all 18 personalities.
 */
public final class BiographyData {

    private static final Map<String, Biography> BIOGRAPHIES = buildMap();

    private BiographyData() {
        // Utility class
    }

    public static Biography getById(String personalityId) {
        if (personalityId == null) {
            return null;
        }
        return BIOGRAPHIES.get(personalityId);
    }

    public static Map<String, Biography> getAll() {
        return Collections.unmodifiableMap(BIOGRAPHIES);
    }

    private static Map<String, Biography> buildMap() {
        Map<String, Biography> map = new LinkedHashMap<>();

        map.put("apj_kalam", new Biography(
                "Born on 15 October 1931 in Rameswaram, Tamil Nadu, into a humble family. His father Jainulabdeen was a boat owner and his mother Ashiamma was a homemaker; young Kalam sold newspapers to support his family.",
                "Studied at Schwartz Higher Secondary School, graduated in physics from St. Joseph's College, Tiruchirappalli (1954), and earned an aerospace engineering degree from Madras Institute of Technology (1960).",
                "• Project Director of India's first indigenous Satellite Launch Vehicle (SLV-III).\n• Led the Integrated Guided Missile Development Programme (Agni and Prithvi).\n• Awarded the Bharat Ratna (1997), Padma Vibhushan (1990), and Padma Bhushan (1981).\n• Served as the 11th President of India (2002–2007).",
                "Strengthened India's self-reliance in space and defense technology, authored inspiring books such as Wings of Fire and India 2020, and mentored countless students across schools and universities.",
                "Played a pivotal role in India's civilian space program and missile development as the 'Missile Man of India,' and later used the presidency to inspire youth toward scientific innovation and national vision."
        ));

        map.put("shivaji_maharaj", new Biography(
                "Born on 19 February 1630 at Shivneri Fort in Maharashtra to Shahaji Bhosale and Jijabai. His mother instilled strong values of justice, valor, and respect for all communities during his formative years.",
                "Trained in horsemanship, swordsmanship, guerrilla warfare, fort architecture, and statecraft under mentors including Dadoji Konddeo and through study of classical epics and military treatises.",
                "• Founded the independent Maratha Empire and was crowned Chhatrapati at Raigad Fort in 1674.\n• Built and renovated over 300 hill and coastal forts.\n• Pioneered guerrilla warfare tactics (Ganimi Kava) tailored to the Western Ghats.",
                "Created the Ashta Pradhan council of ministers, reformed land taxation to protect farmers, respected religious diversity, and built a formidable coastal navy earning him recognition as the 'Father of the Indian Navy.'",
                "Established an efficient, inclusive civil administration and fortified naval defense along the western coast, laying the foundations of the Maratha Empire and inspiring generations with disciplined leadership."
        ));

        map.put("ashoka", new Biography(
                "Born around 304 BCE into the Mauryan dynasty as the son of Emperor Bindusara and Queen Subhadrangi. In his youth, he served as viceroy of Ujjayini and Taxila, gaining administrative and military experience.",
                "Educated in royal statecraft, diplomacy, military strategy, literature, and Arthashastra governance principles typical of Mauryan princes.",
                "• Unified nearly the entire Indian subcontinent under Mauryan rule.\n• Following the devastating Kalinga War (c. 261 BCE), renounced aggressive warfare in favor of Dhamma.\n• Erected rock and pillar edicts across South Asia proclaiming ethical governance.",
                "Funded public hospitals, rest houses, shade trees, wells, and roads; sent diplomatic and Buddhist goodwill missions across Sri Lanka, Southeast Asia, and the Mediterranean world.",
                "Transformed imperial governance after the Kalinga War by promoting Dhamma, nonviolence, religious tolerance, hospitals, and public highways documented across India's oldest deciphered stone inscriptions."
        ));

        map.put("mahatma_gandhi", new Biography(
                "Born on 2 October 1869 in Porbandar, Gujarat, to Karamchand Gandhi and Putlibai. Raised in a devout household that emphasized truthfulness, compassion, and respect for all faiths.",
                "Attended school in Rajkot, studied law at the Inner Temple in London (1888–1891), and was called to the Bar before beginning legal practice in India and South Africa.",
                "• Led landmark nonviolent campaigns: Champaran, Kheda, Non-Cooperation, Salt March (1930), and Quit India Movement (1942).\n• Successfully advocated for civil rights of Indians in South Africa.\n• Became a global icon of peaceful protest and moral courage.",
                "Developed Satyagraha (truth-force) and Ahimsa (nonviolence), promoted village self-reliance (Swadeshi), hand-spun khadi, communal harmony, and dignity for marginalized communities.",
                "Shaped modern global activism by demonstrating how organized nonviolent protest could challenge colonial rule, inspiring civil rights movements led by figures such as Martin Luther King Jr. and Nelson Mandela."
        ));

        map.put("rani_lakshmibai", new Biography(
                "Born Manikarnika Tambe on 19 November 1828 in Varanasi to Moropant Tambe and Bhagirathi Sapre. Raised in the court of Bithoor alongside Nana Saheb and Tatya Tope.",
                "Received an uncommon education for her era, mastering reading, writing, horsemanship, archery, sword fighting, fencing, and tactical leadership alongside traditional arts.",
                "• Became Queen Regent of Jhansi and bravely defended the fort against British forces in 1858.\n• Led the capture of Gwalior Fort with allies in a bold military maneuver.\n• Honored in Indian history as a fearless warrior queen.",
                "Refused to surrender Jhansi under the Doctrine of Lapse, trained women's regiments alongside her army, and rallied diverse local defenders in the cause of sovereignty.",
                "Emerges as one of the defining figures of the 1857 uprising, shattering gender expectations on the battlefield and inspiring Indian patriotism, literature, and women's leadership for generations."
        ));

        map.put("subhas_bose", new Biography(
                "Born on 23 January 1897 in Cuttack, Odisha, into a prominent Bengali family. Deeply influenced from childhood by the teachings of Swami Vivekananda and Ramakrishna.",
                "Graduated in philosophy from Scottish Church College, Calcutta (1918), and passed the prestigious Indian Civil Service (ICS) exam in England with fourth rank (1920) before resigning to join the freedom struggle.",
                "• Elected President of the Indian National Congress in 1938 and 1939.\n• Founded the All India Forward Bloc.\n• Reorganized and led the Indian National Army (Azad Hind Fauj) and established the Provisional Government of Free India.",
                "Mobilized diverse Indian soldiers and civilians across Asia, formed the Rani of Jhansi Regiment (an all-women combat unit), and inspired millions with slogans such as 'Jai Hind.'",
                "Energized the push for Purna Swaraj (complete independence) through bold international diplomacy and the formation of the Azad Hind Fauj, leaving a lasting mark on India's national consciousness."
        ));

        map.put("cv_raman", new Biography(
                "Born on 7 November 1888 in Tiruchirappalli, Tamil Nadu, to a family dedicated to scholarship; his father taught physics and mathematics, nurturing Raman's lifelong curiosity about acoustics and optics.",
                "Completed his BA at age 16 and MA in physics at age 18 from Presidency College, Madras, topping his university and publishing original scientific research while still a student.",
                "• Won the 1930 Nobel Prize in Physics—the first Asian recipient of a Nobel Prize in Science.\n• Discovered the Raman Effect on 28 February 1928.\n• Awarded the Bharat Ratna (1954) and knighted in 1929.",
                "Founded the Indian Journal of Physics, established the Raman Research Institute in Bengaluru, directed the Indian Institute of Science, and investigated the physics of musical instruments and crystals.",
                "His discovery revolutionized molecular spectroscopy across chemistry, medicine, and materials science. India celebrates National Science Day each year on February 28 to honor the Raman Effect."
        ));

        map.put("ada_lovelace", new Biography(
                "Born Augusta Ada Byron on 10 December 1815 in London to poet Lord Byron and mathematician Anne Isabella Milbanke. Her mother actively steered her away from poetry toward logic and numbers.",
                "Privately tutored by leading British scholars including Mary Somerville, William Frend, and mathematician Augustus De Morgan, mastering advanced calculus and symbolic logic.",
                "• Translated and annotated Luigi Menabrea's paper on Charles Babbage's Analytical Engine (1843).\n• Published Note G containing the first algorithm designed to calculate Bernoulli numbers on a machine.\n• Honored through the Ada programming language named after her.",
                "Distinguished between mere numeric calculation and general symbolic manipulation, introducing foundational ideas resembling loops, subroutines, and creative computing.",
                "Recognized as the world's first computer programmer, she foresaw that computing machines could manipulate symbols, music, and logic—far beyond mere arithmetic calculation."
        ));

        map.put("marie_curie", new Biography(
                "Born Maria Sklodowska on 7 November 1867 in Warsaw, Poland, during a time of restricted access to higher education for women. She worked as a governess to support her sister's medical studies.",
                "Attended Warsaw's clandestine 'Flying University,' then moved to Paris to earn degrees in physics (1893) and mathematics (1894) at the Sorbonne, graduating top of her class in physics.",
                "• First woman to win a Nobel Prize (Physics, 1903).\n• First person to win two Nobel Prizes in different sciences (Chemistry, 1911).\n• First female professor at the University of Paris.",
                "Isolated radium and polonium, coined the term 'radioactivity,' pioneered radiation therapy research, and organized over 20 mobile X-ray vehicles ('Petites Curies') during World War I.",
                "Pioneered radioactivity research, discovered polonium and radium, and brought mobile X-ray units to wartime field hospitals—transforming modern nuclear physics and cancer therapy."
        ));

        map.put("thiruvalluvar", new Biography(
                "Traditional accounts place Thiruvalluvar's birth in Mylapore (present-day Chennai) or Madurai in Tamilakam during the classical Sangam age (c. 1st century BCE to 5th century CE). He is traditionally associated with weaving and simple living.",
                "Exact formal schooling records are unknown, though his writing demonstrates deep mastery of Tamil grammar, classical philosophy, civic ethics, law, economics, and human psychology.",
                "• Authored the Thirukkural, comprising 1,330 couplets (kurals) grouped into 133 chapters across three books: Virtue (Aram), Wealth (Porul), and Love (Inbam).\n• Revered universally across Tamil tradition with monuments including the 133-foot statue at Kanyakumari.",
                "Distilled complex moral and political philosophy into crisp, non-sectarian two-line aphorisms accessible to rulers, scholars, and ordinary families alike.",
                "Composed 1,330 concise couplets offering universal guidance on ethics, leadership, friendship, and justice. Translated into dozens of languages, the Thirukkural remains a cornerstone of Tamil and world literature."
        ));

        map.put("rabindranath_tagore", new Biography(
                "Born on 7 May 1861 in Calcutta into the culturally influential Tagore family. Growing up amid music, theatre, and literature, he began composing poems at the age of eight.",
                "Largely self-taught at home with private tutors in science, Sanskrit, Bengali, and English literature; briefly studied law in London (1878–1880) before dedicating himself to writing and education.",
                "• Won the 1913 Nobel Prize in Literature for Gitanjali, becoming the first non-European laureate.\n• Authored thousands of poems, songs, essays, short stories, novels, and paintings.\n• Composed 'Jana Gana Mana' and 'Amar Shonar Bangla.'",
                "Founded Santiniketan's experimental school and Visva-Bharati University, blending global dialogue with Indian artistic and ecological traditions, and advocated humane cultural exchange.",
                "Modernized Bengali literature, composed the national anthems of both India and Bangladesh, and founded Visva-Bharati University to champion creative, nature-centered learning."
        ));

        map.put("william_shakespeare", new Biography(
                "Baptized on 26 April 1564 in Stratford-upon-Avon, England, to glover and alderman John Shakespeare and Mary Arden. He married Anne Hathaway in 1582 and moved to London's vibrant theatre scene by the late 1580s.",
                "Likely educated at King's New School, a Stratford grammar school specializing in Latin literature, rhetoric, grammar, and classical history—without attending university.",
                "• Wrote roughly 39 plays, 154 sonnets, and narrative poems.\n• Co-owned London's famous Globe Theatre.\n• Created timeless works including Hamlet, Macbeth, Othello, King Lear, and Romeo and Juliet.",
                "Expanded the expressive range of the English language, explored psychology and ethics on stage, and set enduring standards for dramatic storytelling across genres.",
                "Introduced over a thousand enduring words and idioms to English while crafting tragedies, comedies, and histories that continue to be performed and studied worldwide four centuries later."
        ));

        map.put("savitribai_phule", new Biography(
                "Born on 3 January 1831 in Naigaon, Maharashtra, into a farming family. Married Jyotirao Phule at age nine, who encouraged her passion for reading, equality, and social service.",
                "Taught initially at home by her husband, then completed formal teacher training at Ms. Farrar's Institution in Ahmednagar and Ms. Mitchell's school in Pune—becoming India's first female teacher.",
                "• Co-founded India's first school for girls at Bhide Wada, Pune, in 1848.\n• Opened 18 schools for girls and marginalized communities.\n• Published Kavya Phule (1854) and Bavan Kashi Subodh Ratnakar (1892).",
                "Established shelters for vulnerable women, fought caste and gender discrimination, promoted widow remarriage, and ran relief clinics during the 1897 bubonic plague, ultimately giving her life in service.",
                "Regarded as the pioneer of modern Indian feminism and girls' education, she defied intense social opposition to open schools for girls and marginalized communities and fought caste and gender discrimination."
        ));

        map.put("br_ambedkar", new Biography(
                "Born on 14 April 1891 in Mhow (Madhya Pradesh) to Ramji Maloji Sakpal and Bhimabai. Growing up facing severe social discrimination shaped his lifelong commitment to equality, law, and education.",
                "Earned a BA from Elphinstone College (Mumbai), MA and PhD from Columbia University (New York), MSc and DSc from the London School of Economics, and was called to the Bar at Gray's Inn, London.",
                "• Chairman of the Drafting Committee of the Indian Constitution.\n• Served as independent India's first Minister of Law and Justice.\n• Awarded the Bharat Ratna posthumously in 1990.",
                "Authored landmark treatises on economics, currency, and caste reform; helped shape the Reserve Bank of India framework; and championed labor rights, women's rights, and constitutional safeguards for all citizens.",
                "Chaired the Drafting Committee of India's Constitution, embedding fundamental rights, equality before the law, and social protections that continue to anchor the world's largest democracy."
        ));

        map.put("ram_mohan_roy", new Biography(
                "Born on 22 May 1772 in Radhanagar, Bengal, into a traditional scholarly family. Early exposure to diverse scriptures and social debates awakened his critical rationalist outlook.",
                "Studied Persian and Arabic in Patna, Sanskrit in Varanasi, and later learned English, Greek, Hebrew, and modern European philosophy and science.",
                "• Campaigned successfully for the legal abolition of Sati in 1829.\n• Founded the Brahmo Samaj (1828) and Atmiya Sabha (1815).\n• Pioneered independent Indian journalism through Sambad Kaumudi and Mirat-ul-Akhbar.",
                "Advocated women's property rights, modern scientific education, press freedom, and the establishment of Hindu College (later Presidency University) in Calcutta.",
                "Often called the 'Father of the Indian Renaissance,' he successfully campaigned for the abolition of Sati, supported women's property rights, and helped usher in scientific and rational education."
        ));

        map.put("nelson_mandela", new Biography(
                "Born Rolihlahla Mandela on 18 July 1918 in Mvezo, South Africa, into the Thembu royal family. His childhood was grounded in rural community storytelling and traditional leadership values.",
                "Studied at Healdtown, Fort Hare University, earned a BA through the University of South Africa, and studied law at the University of the Witwatersrand.",
                "• Won the 1993 Nobel Peace Prize jointly with F. W. de Klerk.\n• Elected South Africa's first Black President (1994–1999).\n• Awarded the Bharat Ratna (1990) and over 250 global honors.",
                "Endured 27 years of imprisonment without losing resolve, helped dismantle apartheid peacefully, initiated the Truth and Reconciliation Commission, and launched global humanitarian advocacy for children and education.",
                "After 27 years of imprisonment, he guided South Africa's peaceful transition away from apartheid through truth, forgiveness, and inclusive democratic leadership, earning the 1993 Nobel Peace Prize."
        ));

        map.put("abraham_lincoln", new Biography(
                "Born on 12 February 1809 in a modest log cabin in Kentucky and raised on the Indiana and Illinois frontier. He worked manual jobs from farming to rail-splitting while nurturing a love for reading.",
                "Had less than a year of formal schooling; he was largely self-educated, reading by firelight and studying history, literature, geometry, and law to pass the Illinois bar exam in 1836.",
                "• Served as the 16th President of the United States (1861–1865).\n• Issued the Emancipation Proclamation (1863).\n• Delivered the Gettysburg Address and championed the 13th Amendment ending slavery.",
                "Preserved the federal union during the American Civil War, strengthened modern democratic rhetoric, signed the Homestead Act, and supported the Morrill Land-Grant Colleges Act.",
                "Led the United States through the Civil War, issued the Emancipation Proclamation, and championed the 13th Amendment abolishing slavery—forever reshaping modern democratic ideals."
        ));

        map.put("elizabeth_i", new Biography(
                "Born on 7 September 1533 at Greenwich Palace to King Henry VIII and Anne Boleyn. Her youth was marked by political uncertainty, royal intrigue, and cautious resilience before ascending the throne at age 25.",
                "Received an extraordinary Renaissance humanist education under tutors like Roger Ascham, becoming fluent in Latin, Greek, French, Italian, rhetoric, history, and music.",
                "• Reigned for 44 years (1558–1603), establishing the Elizabethan Religious Settlement.\n• Defeated the Spanish Armada (1588).\n• Presided over an era of immense literary, theatrical, and naval achievement.",
                "Stabilized the English economy and currency, encouraged arts and drama (including Shakespeare's theatre), and supported global exploration and maritime trade networks.",
                "Her 44-year reign brought relative political stability, witnessed the golden age of English drama led by Shakespeare, and transformed England into a major maritime and cultural power."
        ));

        return map;
    }
}
