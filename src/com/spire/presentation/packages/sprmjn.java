package com.spire.presentation.packages;

import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

@sprtea
public class sprmjn extends Structure implements sprqu<sprmjn> {
   public static final sprmjn spr_u203C_ = new sprmjn(0, 0, 0, 0);
   public static final sprmjn spr_u201D_ = new sprmjn(127, 127, 127, 127);
   public int value;
   public static final sprmjn spr_u2031_ = new sprmjn(127, 127, 127, 127);

   public List<String> getFieldOrder() {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "value";
      return Arrays.asList(astring);
   }

   

   public static sprmjn spr_u00AE__u2507_/* $VF was: spr®┇ */(String s) {
      if (s != null && "".equals(s)) {
         return spr_u203C_;
      }

      char[] achar1 = new char[4];
      char c0 = '\u0001';
      char[] achar = achar1;
      int i = Math.min(4, s.length());

      int j;
      for (int k = j = 0; k < i; k = j) {
         int i1 = j;
         c0 = s.charAt(j);
         j++;
         achar[i1] = c0;
      }

      for (int l = j; l < 4; l = j) {
         achar[j++] = ' ';
      }

      return new sprmjn(achar[0], achar[1], achar[2], achar[3]);
   }

   

   public static com.spire.presentation.packages.sprmjn spr_u21C6__u21C6_(int arg0) {
      com.spire.presentation.packages.sprmjn recoveredValue1 = new com.spire.presentation.packages.sprmjn((int)(arg0));
      return (com.spire.presentation.packages.sprmjn)(recoveredValue1);
   }

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprmjn) {
         sprmjn sprmjn = (sprmjn)object;
         return this.value == sprmjn.value;
      } else {
         return false;
      }
   }

   

   public static int spr_u21A0__u2506_/* $VF was: spr↠┆ */(sprmjn sprmjn) {
      return sprmjn.value;
   }

   public boolean equals(sprmjn sprmjn) {
      return this.value == sprmjn.value;
   }


   private sprmjn(int arg0, int arg1, int arg2, int arg3) {
      super();
      int recoveredValue0 = (arg0 << 24);
      int recoveredValue1 = (arg1 << 16);
      int recoveredValue2 = (recoveredValue0 | recoveredValue1);
      int recoveredValue3 = (arg2 << 8);
      int recoveredValue4 = (recoveredValue2 | recoveredValue3);
      int recoveredValue5 = (recoveredValue4 | arg3);
      this.value = recoveredValue5;
      return;
   }

   public sprmjn(char arg0, char arg1, char arg2, char arg3) {
      super();
      byte recoveredValue0 = (byte)(arg0);
      int recoveredValue1 = (recoveredValue0 << 24);
      byte recoveredValue2 = (byte)(arg1);
      int recoveredValue3 = (recoveredValue2 << 16);
      int recoveredValue4 = (recoveredValue1 | recoveredValue3);
      byte recoveredValue5 = (byte)(arg2);
      int recoveredValue6 = (recoveredValue5 << 8);
      int recoveredValue7 = (recoveredValue4 | recoveredValue6);
      byte recoveredValue8 = (byte)(arg3);
      int recoveredValue9 = (recoveredValue7 | recoveredValue8);
      this.value = recoveredValue9;
      return;
   }

   public sprmjn() {
      super();
      return;
   }

   private sprmjn(int arg0) {
      super();
      this.value = arg0;
      return;
   }

   public sprmjn(com.sun.jna.Pointer arg0) {
      super((com.sun.jna.Pointer)(arg0));
      ((com.spire.presentation.packages.sprmjn)(this)).read();
      return;
   }
}
