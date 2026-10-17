package com.spire.presentation.packages;


import com.spire.presentation.packages.spraen;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprkgn;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnvm;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprycn;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Enumeration;
import java.util.Set;

public class sprtwg {
   private sprszm spr_u203C_;
   private String spr_u201D_;
   private sprszm spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 2;
      int k1 = (3 ^ 5) << 4;
      int l1 = (3 ^ 5) << 4 ^ 3 << 1;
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

   public String spr_u257D__u2022_/* $VF was: spr╽• */() {
      return this.spr_u201D_;
   }

   public sprtwg(String s, Set<sprlem> set) {
      this(s, set, null);
   }

   public sprtwg(Set<sprlem> set) {
      this(null, set, null);
   }

   public Set<sprlem> spr_u250F__u2326_/* $VF was: spr┏⌦ */() {
      return this.spr_u252D__u232B_/* $VF was: spr┭⌫ */(this.spr_u203C_);
   }

   public Set<sprlem> spr_u253F__u232B_/* $VF was: spr┿⌫ */() {
      return this.spr_u252D__u232B_/* $VF was: spr┭⌫ */(this.spr_u2031_);
   }

   public sprszm spr_u2502__u232B_/* $VF was: spr│⌫ */() {
      sprrvm sprrvm = new sprrvm();
      if (this.spr_u203C_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      }

      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, this.spr_u2031_));
      }

      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new spraen(this.spr_u201D_));
      }

      return new sprcen(sprrvm);
   }

   public sprtwg(String s, Set<sprlem> set, Set<sprlem> set1) {
      this.spr_u201D_ = s;
      this.spr_u203C_ = this.spr_u25A1__u2326_/* $VF was: spr□⌦ */(set);
      this.spr_u2031_ = this.spr_u25A1__u2326_/* $VF was: spr□⌦ */(set1);
   }

   public sprtwg(byte[] abyte) {
      Enumeration enumeration = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration.hasMoreElements()) {
         sprco sprco;
         if ((sprco = (sprco)enumeration.nextElement()) instanceof sprszm) {
            this.spr_u203C_ = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco);
         } else if (sprco instanceof sprnvm) {
            this.spr_u2031_ = sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */((sprnvm)sprco, false);
         } else if (sprco instanceof sprkgn) {
            this.spr_u201D_ = sprkgn.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco).spr_u2327_/* $VF was: spr⌧ */();
         }
      }
   }

   private /* synthetic */ Set<sprlem> spr_u252D__u232B_(sprszm arg0) {
        if (arg0 != null) {
            Enumeration enumeration;
            HashSet<sprlem> hashSet = new HashSet<sprlem>(arg0.spr_u2339_());
            Enumeration enumeration2 = enumeration = arg0.spr_u2532__u222B_();
            while (enumeration2.hasMoreElements()) {
                Enumeration enumeration3 = enumeration;
                enumeration2 = enumeration3;
                hashSet.add(sprlem.spr_u2531__u201C_(enumeration3.nextElement()));
            }
            return hashSet;
        }
        return Collections.EMPTY_SET;
    }

   private /* synthetic */ sprszm spr_u25A1__u2326_(Set<sprlem> arg0) {
        Iterator<sprlem> iterator;
        if (arg0 == null || arg0.isEmpty()) {
            return null;
        }
        sprrvm sprrvm2 = new sprrvm();
        Iterator<sprlem> iterator2 = iterator = arg0.iterator();
        while (iterator2.hasNext()) {
            sprrvm2.spr_u2153__u2502_((sprco)iterator.next());
            iterator2 = iterator;
        }
        return new sprcen(sprrvm2);
    }
}
