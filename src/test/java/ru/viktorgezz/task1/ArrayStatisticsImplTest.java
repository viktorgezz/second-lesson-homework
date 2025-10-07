package ru.viktorgezz.task1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты для класса ArrayStatisticsImpl")
class ArrayStatisticsImplTest {

    private ArrayStatistics arrayStatistics;

    @BeforeEach
    void setUp() {
        arrayStatistics = new ArrayStatisticsImpl();
    }

    @Test
    @DisplayName("Максимальное по модулю в массиве со смешанными числами")
    void findMaxAbsoluteValue_MixedNumbers() {
        int[] nums = {10, -5, -100, 80};
        assertEquals(100, arrayStatistics.findMaxAbsoluteValue(nums));
    }

    @Test
    @DisplayName("Максимальное по модулю в массиве, где все числа положительные")
    void findMaxAbsoluteValue_AllPositive() {
        int[] nums = {1, 99, 50};
        assertEquals(99, arrayStatistics.findMaxAbsoluteValue(nums));
    }

    @Test
    @DisplayName("Минимальное по модулю в массиве со смешанными числами")
    void findMinAbsoluteValue_MixedNumbers() {
        int[] nums = {-10, 5, -2, 20};
        assertEquals(2, arrayStatistics.findMinAbsoluteValue(nums));
    }

    @Test
    @DisplayName("Минимальное по модулю, когда в массиве есть ноль")
    void findMinAbsoluteValue_ContainsZero() {
        int[] nums = {-10, 5, 0, 20};
        assertEquals(0, arrayStatistics.findMinAbsoluteValue(nums));
    }

    @Test
    @DisplayName("Среднее значение для массива с положительными числами")
    void calculateAverage_PositiveNumbers() {
        int[] nums = {1, 2, 3, 4, 5};
        assertEquals(3.0, arrayStatistics.calculateAverage(nums));
    }

    @Test
    @DisplayName("Среднее значение, требующее округления")
    void calculateAverage_RequiresRounding() {
        int[] nums = {1, 2, 4}; // Сумма 7, среднее 2.333...
        assertEquals(2.333, arrayStatistics.calculateAverage(nums));
    }

    @Test
    @DisplayName("Среднее значение для массива с одним элементом")
    void calculateAverage_SingleElement() {
        int[] nums = {42};
        assertEquals(42.0, arrayStatistics.calculateAverage(nums));
    }


    @Test
    @DisplayName("Последний положительный элемент, когда он есть")
    void findLastPositive_WhenPositiveExists() {
        int[] nums = {-1, 10, -5, 20, -30};
        OptionalInt result = arrayStatistics.findLastPositive(nums);
        assertTrue(result.isPresent(), "Optional не должен быть пустым");
        assertEquals(20, result.getAsInt());
    }

    @Test
    @DisplayName("Последний положительный элемент, когда их нет")
    void findLastPositive_WhenNoPositives() {
        int[] nums = {-1, -10, -5, -20};
        OptionalInt result = arrayStatistics.findLastPositive(nums);
        assertFalse(result.isPresent(), "Optional должен быть пустым");
    }

    @Test
    @DisplayName("Сумма положительных, когда есть смешанные числа")
    void calculateSumOfPositives_MixedNumbers() {
        int[] nums = {-1, 10, 0, 5, -2};
        assertEquals(15, arrayStatistics.calculateSumOfPositives(nums));
    }

    @Test
    @DisplayName("Сумма положительных, когда их нет")
    void calculateSumOfPositives_NoPositives() {
        int[] nums = {-1, -10, -5};
        assertEquals(0, arrayStatistics.calculateSumOfPositives(nums));
    }

    @Test
    @DisplayName("Выброс исключения для null массива")
    void throwsException_ForNullArray() {
        assertThrows(IllegalArgumentException.class, () -> {
            arrayStatistics.findMaxAbsoluteValue(null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            arrayStatistics.calculateAverage(null);
        });
    }

    @Test
    @DisplayName("Выброс исключения для пустого массива")
    void throwsException_ForEmptyArray() {
        int[] emptyArray = {};
        assertThrows(IllegalArgumentException.class, () -> {
            arrayStatistics.findMinAbsoluteValue(emptyArray);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            arrayStatistics.findLastPositive(emptyArray);
        });
    }
}