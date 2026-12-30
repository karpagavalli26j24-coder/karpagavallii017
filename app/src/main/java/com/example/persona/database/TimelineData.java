package com.example.persona.database;

import com.example.persona.models.TimelineEvent;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Pure Java repository of chronological life timelines for all 18 personalities.
 */
public final class TimelineData {

    private static final Map<String, List<TimelineEvent>> TIMELINES = buildMap();

    private TimelineData() {
        // Utility class
    }

    public static List<TimelineEvent> getById(String personalityId) {
        if (personalityId == null) {
            return Collections.emptyList();
        }
        List<TimelineEvent> list = TIMELINES.get(personalityId);
        return list == null ? Collections.emptyList() : list;
    }

    public static Map<String, List<TimelineEvent>> getAll() {
        return Collections.unmodifiableMap(TIMELINES);
    }

    private static Map<String, List<TimelineEvent>> buildMap() {
        Map<String, List<TimelineEvent>> map = new LinkedHashMap<>();

        map.put("apj_kalam", Arrays.asList(
                new TimelineEvent("1931", "Born in Rameswaram", "Born on 15 October into a humble coastal family in Tamil Nadu."),
                new TimelineEvent("1960", "Joins DRDO", "Graduated in aerospace engineering from MIT and began designing aircraft and hovercraft."),
                new TimelineEvent("1980", "SLV-III Launch Success", "Directed India's first indigenous satellite launch vehicle placing Rohini in orbit."),
                new TimelineEvent("1997", "Awarded Bharat Ratna", "Honored with India's highest civilian award for scientific leadership."),
                new TimelineEvent("2002", "11th President of India", "Served as the beloved 'People's President' until 2007 and championed youth education.")
        ));

        map.put("shivaji_maharaj", Arrays.asList(
                new TimelineEvent("1630", "Born at Shivneri Fort", "Born on 19 February in Pune district to Shahaji Bhosale and Jijabai."),
                new TimelineEvent("1646", "Captures Torna Fort", "At age 16, laid the first milestone toward establishing Swarajya."),
                new TimelineEvent("1659", "Builds Coastal Navy", "Began fortifying sea forts and creating an organized Maratha naval force."),
                new TimelineEvent("1674", "Coronation at Raigad", "Crowned Chhatrapati and formally established the Maratha Empire with the Ashta Pradhan council."),
                new TimelineEvent("1680", "Enduring Legacy", "Passed away at Raigad Fort, leaving a lasting blueprint of disciplined statecraft.")
        ));

        map.put("ashoka", Arrays.asList(
                new TimelineEvent("c. 304 BCE", "Birth in Mauryan Dynasty", "Born to Emperor Bindusara and trained in statecraft and governance."),
                new TimelineEvent("c. 268 BCE", "Ascends the Throne", "Became the third Mauryan Emperor, ruling across much of the Indian subcontinent."),
                new TimelineEvent("c. 261 BCE", "Kalinga War & Turning Point", "Moved deeply by the war's devastation, renounced conquest in favor of nonviolence."),
                new TimelineEvent("c. 250 BCE", "Rock & Pillar Edicts", "Inscribed messages of Dhamma, compassion, and religious tolerance across the realm."),
                new TimelineEvent("c. 232 BCE", "Lasting Welfare Legacy", "Concluded a reign remembered for public hospitals, roads, and ethical rule.")
        ));

        map.put("mahatma_gandhi", Arrays.asList(
                new TimelineEvent("1869", "Born in Porbandar", "Born on 2 October in Gujarat; instilled early with values of truth and simplicity."),
                new TimelineEvent("1893", "South Africa Activism", "Developed Satyagraha while defending civil rights for Indians in South Africa."),
                new TimelineEvent("1917", "Champaran Satyagraha", "Led his first major nonviolent campaign in India supporting indigo farmers."),
                new TimelineEvent("1930", "The Dandi Salt March", "Walked 240 miles to defy the colonial salt tax, galvanizing the nation."),
                new TimelineEvent("1942", "Quit India Movement", "Called for peaceful British withdrawal, accelerating India's path to 1947 independence.")
        ));

        map.put("rani_lakshmibai", Arrays.asList(
                new TimelineEvent("1828", "Born in Varanasi", "Named Manikarnika; learned reading, archery, fencing, and horsemanship in youth."),
                new TimelineEvent("1842", "Marries Maharaja of Jhansi", "Became Queen of Jhansi and earned respect for her intelligence and poise."),
                new TimelineEvent("1853", "Doctrine of Lapse Crisis", "Firmly opposed British annexation of Jhansi, declaring she would not yield her realm."),
                new TimelineEvent("1858", "Defense of Jhansi & Gwalior", "Commanded troops fearlessly in the 1857–58 uprising alongside allies."),
                new TimelineEvent("1858", "Symbol of Courage", "Fell in battle near Gwalior on 18 June, remembered forever for her valor.")
        ));

        map.put("subhas_bose", Arrays.asList(
                new TimelineEvent("1897", "Born in Cuttack", "Born on 23 January into a distinguished Bengali family in Odisha."),
                new TimelineEvent("1921", "Resigns from ICS", "Gave up a prestigious civil service post in England to serve the freedom movement."),
                new TimelineEvent("1938", "Congress President", "Elected President of the Indian National Congress, championing national planning."),
                new TimelineEvent("1943", "Leads Azad Hind Fauj", "Reorganized the Indian National Army and formed the Provisional Government of Free India."),
                new TimelineEvent("1944", "Imphal & Kohima Campaigns", "Inspired generations with unwavering calls for complete independence and 'Jai Hind.'")
        ));

        map.put("cv_raman", Arrays.asList(
                new TimelineEvent("1888", "Born in Tiruchirappalli", "Born on 7 November into a family rooted in mathematics and physics."),
                new TimelineEvent("1907", "Early Scientific Papers", "Published research on acoustics while serving in the Indian Finance Service."),
                new TimelineEvent("1928", "Discovers Raman Effect", "Demonstrated inelastic scattering of light on 28 February, now National Science Day."),
                new TimelineEvent("1930", "Nobel Prize in Physics", "Became the first Asian scientist awarded a Nobel Prize in any science field."),
                new TimelineEvent("1954", "Awarded Bharat Ratna", "Honored for lifelong leadership at IISc and the Raman Research Institute.")
        ));

        map.put("ada_lovelace", Arrays.asList(
                new TimelineEvent("1815", "Born in London", "Born on 10 December; nurtured in mathematics and logic from early childhood."),
                new TimelineEvent("1833", "Meets Charles Babbage", "Saw the Difference Engine prototype and began a pivotal intellectual partnership."),
                new TimelineEvent("1843", "Publishes Note G", "Created the world's first published computer algorithm for the Analytical Engine."),
                new TimelineEvent("1843", "Vision of General Computing", "Predicted machines could compose music, graphics, and symbolic logic."),
                new TimelineEvent("1852", "Enduring Computing Legacy", "Passed away at 36; later honored as the namesake of the Ada programming language.")
        ));

        map.put("marie_curie", Arrays.asList(
                new TimelineEvent("1867", "Born in Warsaw", "Born Maria Sklodowska on 7 November during a time of limited education for women."),
                new TimelineEvent("1898", "Discovers Polonium & Radium", "With Pierre Curie, isolated two new radioactive elements from pitchblende."),
                new TimelineEvent("1903", "First Nobel Prize (Physics)", "Became the first woman ever to receive a Nobel Prize."),
                new TimelineEvent("1911", "Second Nobel Prize (Chemistry)", "First person to win two Nobel Prizes in separate scientific disciplines."),
                new TimelineEvent("1914", "Wartime Mobile X-Ray Units", "Equipped field ambulances with X-ray machines, saving countless wounded soldiers.")
        ));

        map.put("thiruvalluvar", Arrays.asList(
                new TimelineEvent("c. 1st C. BCE", "Sangam Era Roots", "Traditional accounts link his life to Mylapore or Madurai in ancient Tamilakam."),
                new TimelineEvent("Early Life", "Mastery of Ethics & Tamil", "Deeply studied governance, civic duty, virtue, and classical Tamil prosody."),
                new TimelineEvent("Major Work", "Composes the Thirukkural", "Wrote 1,330 couplets across three books: Virtue (Aram), Wealth (Porul), and Love (Inbam)."),
                new TimelineEvent("Global Reach", "Translated Worldwide", "Centuries later, translated into dozens of world languages as a universal moral guide."),
                new TimelineEvent("2000", "Kanyakumari Monument", "A 133-foot granite statue honoring the 133 chapters was unveiled at India's southern tip.")
        ));

        map.put("rabindranath_tagore", Arrays.asList(
                new TimelineEvent("1861", "Born in Calcutta", "Born on 7 May into a family renowned for literature, music, and reform."),
                new TimelineEvent("1901", "Founds Santiniketan", "Launched an open-air school blending creativity, nature, and global curiosity."),
                new TimelineEvent("1911", "Composes 'Jana Gana Mana'", "Penned the stirring song later adopted as India's national anthem."),
                new TimelineEvent("1913", "Nobel Prize in Literature", "Honored for Gitanjali, becoming Asia's first Nobel laureate."),
                new TimelineEvent("1921", "Establishes Visva-Bharati", "Expanded Santiniketan into an international university of arts and humanities.")
        ));

        map.put("william_shakespeare", Arrays.asList(
                new TimelineEvent("1564", "Baptized in Stratford", "Born in Stratford-upon-Avon; educated in Latin rhetoric and classical drama."),
                new TimelineEvent("1592", "Rises in London Theatre", "Established himself as a sought-after playwright and actor in Elizabethan London."),
                new TimelineEvent("1599", "Opens the Globe Theatre", "Co-built the iconic theatre along the River Thames for his acting company."),
                new TimelineEvent("1600–1606", "Peak of Great Tragedies", "Wrote Hamlet, Othello, King Lear, and Macbeth during his most celebrated period."),
                new TimelineEvent("1623", "First Folio Published", "Fellow actors preserved 36 plays, securing his global literary legacy.")
        ));

        map.put("savitribai_phule", Arrays.asList(
                new TimelineEvent("1831", "Born in Naigaon", "Born on 3 January in Maharashtra; married Jyotirao Phule at age nine."),
                new TimelineEvent("1847", "Completes Teacher Training", "Trained in Ahmednagar and Pune to become India's first female schoolteacher."),
                new TimelineEvent("1848", "First Girls' School", "Opened India's first school for girls at Bhide Wada, Pune, defying opposition."),
                new TimelineEvent("1854", "Publishes Kavya Phule", "Authored bold poetry championing education, dignity, and social justice."),
                new TimelineEvent("1897", "Plague Relief Service", "Ran clinics for plague victims in Pune, sacrificing her life in humanitarian service.")
        ));

        map.put("br_ambedkar", Arrays.asList(
                new TimelineEvent("1891", "Born in Mhow", "Born on 14 April; overcame deep social barriers through relentless scholarship."),
                new TimelineEvent("1915–1923", "Columbia & LSE Doctorates", "Earned advanced degrees in economics and law across New York and London."),
                new TimelineEvent("1927", "Mahad Satyagraha", "Led peaceful assertion of equal access to public drinking water and civil rights."),
                new TimelineEvent("1947", "Constitutional Architect", "Chaired the Drafting Committee shaping India's democratic Constitution."),
                new TimelineEvent("1990", "Posthumous Bharat Ratna", "Honored with India's highest civilian award for his lifelong pursuit of justice.")
        ));

        map.put("ram_mohan_roy", Arrays.asList(
                new TimelineEvent("1772", "Born in Radhanagar", "Born on 22 May in Bengal; mastered Persian, Arabic, Sanskrit, and English."),
                new TimelineEvent("1815", "Founds Atmiya Sabha", "Gathered scholars to promote rational dialogue and social reform."),
                new TimelineEvent("1821", "Pioneers Journalism", "Launched Sambad Kaumudi to champion press freedom and public awareness."),
                new TimelineEvent("1828", "Establishes Brahmo Samaj", "Founded a reformist movement advocating monotheism, reason, and women's dignity."),
                new TimelineEvent("1829", "Abolition of Sati", "His tireless advocacy led to the historic legal ban on Sati in British India.")
        ));

        map.put("nelson_mandela", Arrays.asList(
                new TimelineEvent("1918", "Born in Mvezo", "Born on 18 July in South Africa's Eastern Cape into the Thembu royal family."),
                new TimelineEvent("1944", "Joins Anti-Apartheid Struggle", "Co-founded the ANC Youth League to challenge systemic racial segregation."),
                new TimelineEvent("1964", "Imprisonment on Robben Island", "Sentenced to life; remained a symbol of hope during 27 years behind bars."),
                new TimelineEvent("1993", "Nobel Peace Prize", "Awarded jointly for guiding South Africa peacefully toward democracy."),
                new TimelineEvent("1994", "First Black President", "Elected president and fostered national healing through reconciliation.")
        ));

        map.put("abraham_lincoln", Arrays.asList(
                new TimelineEvent("1809", "Born in Kentucky", "Born on 12 February in a log cabin; largely self-educated through voracious reading."),
                new TimelineEvent("1836", "Admitted to the Bar", "Built a respected law career in Illinois emphasizing fairness and integrity."),
                new TimelineEvent("1861", "16th U.S. President", "Took office as the Civil War began, determined to preserve the Union."),
                new TimelineEvent("1863", "Emancipation & Gettysburg", "Declared freedom for enslaved people in rebellious states and delivered the Gettysburg Address."),
                new TimelineEvent("1865", "13th Amendment Passed", "Championed the constitutional abolition of slavery months before his death.")
        ));

        map.put("elizabeth_i", Arrays.asList(
                new TimelineEvent("1533", "Born at Greenwich", "Born on 7 September to King Henry VIII and Anne Boleyn."),
                new TimelineEvent("1558", "Ascends the Throne", "Became Queen of England at age 25 after years of political uncertainty."),
                new TimelineEvent("1559", "Elizabethan Settlement", "Stabilized national religious divisions and strengthened royal governance."),
                new TimelineEvent("1588", "Defeat of Spanish Armada", "Presided over a decisive naval victory that safeguarded English sovereignty."),
                new TimelineEvent("1603", "Golden Age Legacy", "Closed a 44-year reign celebrated for theatre, exploration, and cultural flourishing.")
        ));

        return map;
    }
}
