package coursehub.practice6.strings;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class StringsTest {
    @Test void identityRules() {
        assertTrue(StringIdentityDemo.literalsIdentical());
        assertFalse(StringIdentityDemo.newStringIdentical());
        assertFalse(StringIdentityDemo.runtimeConcatIdentical());
        assertTrue(StringIdentityDemo.compileTimeConcatIdentical());
        assertTrue(StringIdentityDemo.internIdentical());
    }

    @Test void equalsWorksRegardlessOfIdentity() {
        assertTrue(StringIdentityDemo.sameText("java", new String("java")));
        assertTrue(StringIdentityDemo.sameText(null, null));
        assertFalse(StringIdentityDemo.sameText("java", null));
    }

    @Test void plusAndBuilderGiveSameReport() {
        assertEquals(ReportBuilder.withPlus(200), ReportBuilder.withBuilder(200));
        assertEquals(10_000, ReportBuilder.withBuilder(10_000).lines().count());
    }

    @Test void stringIsImmutable() {
        String s = "course";
        s.toUpperCase();
        assertEquals("course", s);
    }

    @Test void validCourseCodes() {
        CourseCode c = CourseCode.of("JAVA-101");
        assertEquals("JAVA", c.prefix());
        assertEquals(101, c.number());
        assertEquals(1000, CourseCode.of("SQL-1000").number());
    }

    @Test void invalidCourseCodes() {
        List<String> bad = List.of("JAVA-10", "JAVA-10001", "java-101", "JAVA101", " JAVA-101", "JAVA-101 ",
            "JAVA-101\n", "JAVA 101", "JAVA\u2013101", "\u0408AVA-101", "JAVA-\u0661\u0660\u0661",
            "JAVA-\uFF11\uFF10\uFF11", "JAVA-101\u00A0", "X-101", "JAVA-101-EXTRA", "");
        for (String s : bad) assertEquals(Optional.empty(), CourseCode.parse(s), "должно быть отклонено: " + s);
        assertEquals(Optional.empty(), CourseCode.parse(null));
        assertThrows(IllegalArgumentException.class, () -> CourseCode.of("nope"));
    }
}
