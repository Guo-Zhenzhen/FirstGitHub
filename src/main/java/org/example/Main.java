package org.example;

import java.math.BigDecimal;
import java.util.BitSet;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        BitSet bitSet = new BitSet(100);
        bitSet.set(2);
        System.out.println(bitSet.get(2));
        System.out.println(bitSet.get(101));
    }
}