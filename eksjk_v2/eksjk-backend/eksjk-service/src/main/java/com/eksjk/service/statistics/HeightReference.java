package com.eksjk.service.statistics;

import java.util.TreeMap;

/**
 * 中国儿童身高参考阈值（用于统计分析「身高低于 P3 / -2SD」筛选）
 *
 * <p>数据来源：</p>
 * <ul>
 *   <li>WS/T 423—2022《7 岁以下儿童生长标准》：0~6 岁 9 月（0~81 月）男/女 P3 身高</li>
 *   <li>WS/T 612—2018《7 岁以上儿童身高发育等级划分》：7~18 岁（84~216 月）男/女 -2SD（下等）身高</li>
 * </ul>
 *
 * <p>口径：7 岁以下用 P3；7 岁及以上用 -2SD。各表未覆盖的整数月龄（如 82~83 月、部分年龄段间隙）
 * 按前一个档位向下沿用。超过 18 岁（216 月）视为无参考值。</p>
 *
 * @author eksjk
 */
public final class HeightReference {

    /** 性别编码：1=男 */
    private static final String MALE = "1";
    /** 性别编码：2=女 */
    private static final String FEMALE = "2";

    /** 最大参考月龄（18 岁） */
    private static final int MAX_MONTH = 216;

    /** 男童阈值，索引 = 月龄（0~216） */
    private static final double[] BOY = new double[MAX_MONTH + 1];
    /** 女童阈值，索引 = 月龄（0~216） */
    private static final double[] GIRL = new double[MAX_MONTH + 1];

    static {
        build(BOY, boyPoints());
        build(GIRL, girlPoints());
    }

    private HeightReference() {
    }

    /**
     * 取某性别、某月龄的身高阈值（cm）。
     *
     * @param sex    性别编码（1=男，2=女）
     * @param months 精确月龄（向下取整的整月）
     * @return 阈值身高；性别非法、月龄越界或数据缺失时返回 null
     */
    public static Double threshold(String sex, int months) {
        if (months < 0 || months > MAX_MONTH) {
            return null;
        }
        double[] arr;
        if (MALE.equals(sex)) {
            arr = BOY;
        } else if (FEMALE.equals(sex)) {
            arr = GIRL;
        } else {
            return null;
        }
        double v = arr[months];
        return v > 0 ? v : null;
    }

    /** 按档位点向前填充，得到逐月数组 */
    private static void build(double[] arr, TreeMap<Integer, Double> points) {
        Double current = null;
        for (int m = 0; m <= MAX_MONTH; m++) {
            Double v = points.get(m);
            if (v != null) {
                current = v;
            }
            arr[m] = current == null ? 0.0 : current;
        }
    }

    /** 男童各档位（月龄 -> 身高 cm） */
    private static TreeMap<Integer, Double> boyPoints() {
        TreeMap<Integer, Double> p = new TreeMap<>();
        // WS/T 423—2022 0~81 月 P3
        p.put(0, 47.6);
        p.put(1, 51.3);
        p.put(2, 54.9);
        p.put(3, 58.0);
        p.put(4, 60.5);
        p.put(5, 62.5);
        p.put(6, 64.2);
        p.put(7, 65.7);
        p.put(8, 67.1);
        p.put(9, 68.3);
        p.put(10, 69.5);
        p.put(11, 70.7);
        p.put(12, 71.7);
        p.put(13, 72.8);
        p.put(14, 73.8);
        p.put(15, 74.8);
        p.put(16, 75.8);
        p.put(17, 76.8);
        p.put(18, 77.7);
        p.put(19, 78.6);
        p.put(20, 79.6);
        p.put(21, 80.5);
        p.put(22, 81.4);
        p.put(23, 82.2);
        p.put(24, 82.4);
        p.put(27, 84.8);
        p.put(30, 87.0);
        p.put(33, 89.0);
        p.put(36, 90.9);
        p.put(39, 92.7);
        p.put(42, 94.4);
        p.put(45, 96.0);
        p.put(48, 97.6);
        p.put(51, 99.2);
        p.put(54, 100.8);
        p.put(57, 102.4);
        p.put(60, 104.1);
        p.put(63, 105.7);
        p.put(66, 107.2);
        p.put(69, 108.8);
        p.put(72, 110.3);
        p.put(75, 111.7);
        p.put(78, 113.1);
        p.put(81, 114.5);
        // WS/T 612—2018 84~216 月 -2SD
        p.put(84, 113.51);
        p.put(87, 114.72);
        p.put(90, 115.93);
        p.put(93, 117.14);
        p.put(96, 118.35);
        p.put(99, 119.45);
        p.put(102, 120.55);
        p.put(105, 121.64);
        p.put(108, 122.74);
        p.put(111, 123.75);
        p.put(114, 124.77);
        p.put(117, 125.78);
        p.put(120, 126.79);
        p.put(123, 127.69);
        p.put(126, 128.59);
        p.put(129, 129.49);
        p.put(132, 130.39);
        p.put(135, 131.41);
        p.put(138, 132.44);
        p.put(141, 133.46);
        p.put(144, 134.48);
        p.put(147, 136.61);
        p.put(150, 138.75);
        p.put(153, 140.88);
        p.put(156, 142.91);
        p.put(162, 146.62);
        p.put(168, 150.22);
        p.put(174, 152.74);
        p.put(180, 155.25);
        p.put(186, 156.49);
        p.put(192, 157.72);
        p.put(204, 158.76);
        p.put(216, 158.81);
        return p;
    }

    /** 女童各档位（月龄 -> 身高 cm） */
    private static TreeMap<Integer, Double> girlPoints() {
        TreeMap<Integer, Double> p = new TreeMap<>();
        // WS/T 423—2022 0~81 月 P3
        p.put(0, 46.8);
        p.put(1, 50.4);
        p.put(2, 53.8);
        p.put(3, 56.7);
        p.put(4, 59.1);
        p.put(5, 61.0);
        p.put(6, 62.7);
        p.put(7, 64.2);
        p.put(8, 65.6);
        p.put(9, 66.8);
        p.put(10, 68.1);
        p.put(11, 69.2);
        p.put(12, 70.4);
        p.put(13, 71.4);
        p.put(14, 72.5);
        p.put(15, 73.5);
        p.put(16, 74.6);
        p.put(17, 75.5);
        p.put(18, 76.5);
        p.put(19, 77.5);
        p.put(20, 78.4);
        p.put(21, 79.3);
        p.put(22, 80.2);
        p.put(23, 81.1);
        p.put(24, 81.2);
        p.put(27, 83.6);
        p.put(30, 85.7);
        p.put(33, 87.7);
        p.put(36, 89.7);
        p.put(39, 91.5);
        p.put(42, 93.2);
        p.put(45, 94.9);
        p.put(48, 96.5);
        p.put(51, 98.1);
        p.put(54, 99.7);
        p.put(57, 101.3);
        p.put(60, 103.0);
        p.put(63, 104.6);
        p.put(66, 106.1);
        p.put(69, 107.6);
        p.put(72, 109.0);
        p.put(75, 110.4);
        p.put(78, 111.8);
        p.put(81, 113.2);
        // WS/T 612—2018 84~216 月 -2SD
        p.put(84, 112.29);
        p.put(87, 113.43);
        p.put(90, 114.56);
        p.put(93, 115.70);
        p.put(96, 116.83);
        p.put(99, 117.95);
        p.put(102, 119.07);
        p.put(105, 120.19);
        p.put(108, 121.31);
        p.put(111, 122.58);
        p.put(114, 123.85);
        p.put(117, 125.11);
        p.put(120, 126.38);
        p.put(123, 127.81);
        p.put(126, 129.24);
        p.put(129, 130.66);
        p.put(132, 132.09);
        p.put(135, 133.60);
        p.put(138, 135.10);
        p.put(141, 136.61);
        p.put(144, 138.11);
        p.put(147, 139.52);
        p.put(150, 140.93);
        p.put(153, 142.34);
        p.put(156, 143.75);
        p.put(162, 144.97);
        p.put(168, 146.18);
        p.put(174, 146.60);
        p.put(180, 147.02);
        p.put(186, 147.31);
        p.put(192, 147.59);
        p.put(204, 147.82);
        p.put(216, 148.54);
        return p;
    }
}
