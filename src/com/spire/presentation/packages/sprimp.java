package com.spire.presentation.packages;


import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprhdn;
import com.spire.presentation.packages.sprmvo;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvzm;
import java.util.Iterator;

@sprtea
public class sprimp {
   private sprhdn spr_u201D_;
   private Iterator spr_u2031_;

   public String spr_u2585__u2503_/* $VF was: spr▅┃ */() {
      return this.spr_u2528__u2504_/* $VF was: spr┨┄ */().spr_u2509__u2021_/* $VF was: spr┉‡ */();
   }

   public sprpdja spr_u2520__u2503_/* $VF was: spr┠┃ */() throws Exception {
      sprpdja sprpdja = new sprpdja();
      this.spr_u3180__u2503_/* $VF was: sprㆀ┃ */(sprpdja);
      sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      return sprpdja;
   }

   public void spr_u3180__u2503_/* $VF was: sprㆀ┃ */(spreen spreen) throws Exception {
      this.spr_u2528__u2504_/* $VF was: spr┨┄ */().spr_u2022__u2505_/* $VF was: spr•┅ */(spreen);
   }

   public byte[] spr_u2587__u2520_/* $VF was: spr▇┠ */() throws Exception {
      return sprmvo.spr_u25A2__u2516_/* $VF was: spr▢┖ */(this.spr_u2520__u2503_/* $VF was: spr┠┃ */());
   }

   public boolean spr_u2595__u2503_/* $VF was: spr▕┃ */() {
      return this.spr_u2031_.hasNext();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 3;
      int i2 = 5 << 4 ^ 1 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
   }

   public sprimp(spreen spreen) throws Exception {
      this.spr_u201D_ = sprhdn.spr_u253A__u2503_/* $VF was: spr┺┃ */(spreen);
      this.spr_u2031_ = this.spr_u201D_.iterator();
   }

   private /* synthetic */ sprvzm spr_u2528__u2504_() {
        return (sprvzm)this.spr_u2031_.next();
    }
}
