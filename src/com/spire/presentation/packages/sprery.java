package com.spire.presentation.packages;

@sprtea
public class sprery {
   private int spr_u2026_;
   private int spr_u203C_;
   private short spr_u201D_;
   private byte spr_u2031_;

   public boolean spr_u250F__u2543_/* $VF was: spr┏╃ */() {
      return this.spr_u201D_/* $VF was: spr” */() == 15;
   }

   @Override
   public String toString() {
      String s = sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "S\u0000b\ns\u0001I\u0000`\u0001d\u0017-EU\u001cq\u0000;Uy\u001e1_Y\u0018!>zT|8-EW\u0000s\u0016h\no_zW|I!,o\u0016u\u0004o\u0006d_zV|I!)d\u000bf\u0011i_1\u001dzQ;=|"
      );
      Object[] aobject = new Object[5];
      boolean flag = true;
      aobject[0] = this.spr_u2583_/* $VF was: spr▃ */();
      aobject[1] = sprsmx.spr_u2243_/* $VF was: spr≃ */(this.spr_u2583_/* $VF was: spr▃ */() & 65535);
      aobject[2] = this.spr_u201D_/* $VF was: spr” */();
      aobject[3] = this.spr_u232C__u2527_/* $VF was: spr⌬┧ */();
      aobject[4] = this.spr_u2031__u2013_/* $VF was: spr‱– */();
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   @sprtea
   public short spr_u2594__u258E_/* $VF was: spr▔▎ */() {
      return (short)(this.spr_u232C__u2527_/* $VF was: spr⌬┧ */() << 4 | this.spr_u201D_/* $VF was: spr” */() & 0xFF & 15);
   }

   @sprtea
   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      int a = 0;
      a = (a = 0 | this.spr_u201D_/* $VF was: spr” */() & 255) | this.spr_u232C__u2527_/* $VF was: spr⌬┧ */() << 4 | (this.spr_u2583_/* $VF was: spr▃ */() & 65535) << 16;
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(a);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   public short spr_u232C__u2527_/* $VF was: spr⌬┧ */() {
      return this.spr_u201D_;
   }

   public void spr_u215B__u2505_/* $VF was: spr⅛┅ */(int i) {
      this.spr_u2026_ = i;
   }

   public sprery(sprujo sprujo) throws Exception {
      this.spr_u322B__u20E1__u2515_/* $VF was: spr㈫⃡┕ */(sprujo);
   }

   public void spr_u2042__u258F_/* $VF was: spr⁂▏ */(byte i) {
      this.spr_u2031_ = (byte)i;
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u203C_;
   }

   public void spr_u2585__u06E9_/* $VF was: spr▅۩ */(int i) {
      this.spr_u203C_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3 << 2 ^ 3;
      int k1 = 5 << 3 ^ 5;
      int l1 = (2 ^ 5) << 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   @sprtea
   public sprery() {
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u2026_;
   }

   public byte spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   public void spr_u244A__u2544_/* $VF was: spr⑊╄ */(short i) {
      this.spr_u201D_ = (short)i;
   }

   @sprtea
   public void spr_u322B__u20E1__u2515_/* $VF was: spr㈫⃡┕ */(sprujo sprujo) throws Exception {
      int a = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)(a & 15));
      this.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)((a & 65520) >> 4));
      this.spr_u2585__u06E9_/* $VF was: spr▅۩ */((int)((a & 4294901760L) >> 16));
      this.spr_u215B__u2505_/* $VF was: spr⅛┅ */((int)(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L));
   }
}
