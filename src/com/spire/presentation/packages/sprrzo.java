package com.spire.presentation.packages;

@sprtea
public class sprrzo {
   public static void spr_u322C__u20DD__u251D_/* $VF was: spr㈬⃝┝ */(String s, Object... aobject) {
   }

   public static Object[] spr_u25CD__u2524_/* $VF was: spr◍┤ */(Object[] aobject, Object[] aobject1) {
      Object[] aobject3 = new Object[aobject.length + aobject1.length];
      boolean flag = true;
      Object[] aobject2 = aobject3;
      System.arraycopy(aobject, 0, aobject2, 0, aobject.length);
      System.arraycopy(aobject1, 0, aobject2, aobject.length, aobject1.length);
      return aobject2;
   }

   public static long[] spr_u232B__u251D_/* $VF was: spr⌫┝ */(sprujo sprujo, int i) {
      long[] along1 = new long[i];
      boolean flag = true;
      long[] along = along1;

      int j;
      for (int k = j = 0; k < along.length; k = j) {
         int i1 = j;
         long l = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         j++;
         along[i1] = l;
      }

      return along;
   }

   public static int spr_u2595__u2524_/* $VF was: spr▕┤ */(sprujo sprujo) {
      return (sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF) << 16 | sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
   }

   public static String spr_u215E__u251D_/* $VF was: spr⅞┝ */(long i) {
      byte[] abyte;
      sprjgga.spr_u222D__u201D_/* $VF was: spr∭” */(abyte = sprtzja.spr_u2243__u2447__uFEFF__u2014_/* $VF was: spr≃⑇﻿— */(i));
      return sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, 0, abyte.length);
   }

   public static float spr_u2522__u251D_/* $VF was: spr┢┝ */(sprujo sprujo) {
      return sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */() / 16384.0F;
   }

   @sprtea
   public static void spr_u2122__u2524_/* $VF was: spr™┤ */(String s) {
   }

   public static Object[] spr_u215A__u2524_/* $VF was: spr⅚┤ */(Object[] aobject, int i) {
      int j;
      Object[] aobject2 = new Object[(j = aobject.length) + i];
      boolean flag = true;
      Object[] aobject1 = aobject2;
      System.arraycopy(aobject, 0, aobject1, 0, j);
      return aobject1;
   }

   public static int[] spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo sprujo, int i) {
      int[] aint1 = new int[i];
      int i1 = 1;
      int[] aint = aint1;

      int j;
      for (int k = j = 0; k < aint.length; k = j) {
         int l = j;
         i1 = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         j++;
         aint[l] = i1;
      }

      return aint;
   }

   public static sprvso spr_u322D__u20DF__u251D_/* $VF was: spr㈭⃟┝ */(sprujo sprujo) {
      return new sprvso(
         sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */(), sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */(), sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */(), sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */()
      );
   }

   public static int[] spr_u25A9__u2524_/* $VF was: spr▩┤ */(int[] aint, int[] aint1) {
      int[] aint3 = new int[aint.length + aint1.length];
      boolean flag = true;
      int[] aint2 = aint3;
      System.arraycopy(aint, 0, aint2, 0, aint.length);
      System.arraycopy(aint1, 0, aint2, aint.length, aint1.length);
      return aint2;
   }

   public static long[] spr_u2109__u2524_/* $VF was: spr℉┤ */(sprujo sprujo, int i) {
      long[] along1 = new long[i];
      boolean flag = true;
      long[] along = along1;

      int j;
      for (int k = j = 0; k < along.length; k = j) {
         int i1 = j;
         long l = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
         j++;
         along[i1] = l;
      }

      return along;
   }

   public static long spr_u2530__u251D_/* $VF was: spr┰┝ */(String s) {
      byte[] abyte = sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
      sprjgga.spr_u222D__u201D_/* $VF was: spr∭” */(abyte);
      return sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, 0);
   }

   public static float spr_u2446__u251D_/* $VF was: spr⑆┝ */(sprujo sprujo) {
      return (float)(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L) / 65536.0F;
   }
}
