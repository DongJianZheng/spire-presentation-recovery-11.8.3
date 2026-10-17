package com.spire.presentation.packages;


import com.spire.presentation.packages.sprakg;
import com.spire.presentation.packages.sprbwn;
import com.spire.presentation.packages.sprclg;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprcsl;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdye;
import com.spire.presentation.packages.sprep;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprhkm;
import com.spire.presentation.packages.sprjg;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprmh;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprtpl;
import com.spire.presentation.packages.sprvzy;
import com.spire.presentation.packages.spryhg;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.IOException;

public class sprfql {
   private sprmh spr_u203C_;
   private sprjg spr_u201D_;
   private sprep spr_u2031_;

   public sprhkm spr_u2513_/* $VF was: spr┓ */(char[] achar) throws sprcsl {
      return this.spr_u244A__u21AE_/* $VF was: spr⑊↮ */(this.spr_u2444__u21AE_/* $VF was: spr⑄↮ */(sprkoe.spr_u25A8__u201D_/* $VF was: spr▨” */(achar)));
   }

   public sprfql(sprjg sprjg, sprmh sprmh) {
      this(sprjg, sprmh, null);
   }

   public sprfql(sprjg sprjg, sprmh sprmh, sprep sprep) {
      this.spr_u201D_ = sprjg;
      this.spr_u203C_ = sprmh;
      this.spr_u2031_ = sprep;
   }

   public sprhkm spr_u201C__u2500_/* $VF was: spr“─ */(sprcom sprcom) throws sprcsl {
      sprclg sprclg = new sprclg(sprcom);
      sprddm sprddmxx = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */();
      sprddm sprddmx = this.spr_u203C_.spr_u250C_/* $VF was: spr┌ */();

      try {
         sprakg sprakg = sprclg.spr_u2542__u2327_/* $VF was: spr╂⌧ */(this.spr_u203C_);
         sprdye sprdye = new sprdye(this.spr_u201D_.spr_u258E__u2013_/* $VF was: spr▎– */(this.spr_u203C_.spr_u2447_/* $VF was: spr⑇ */()));
         sprddm sprddmxx__local32_17 = this.spr_u201D_.spr_u250C_/* $VF was: spr┌ */();
         Object object = null;
         return new sprhkm(sprddmxx__local32_17, sprddmx, sprdye, sprddmxx__local32_17, (sproug)object, new sprdye(sprakg.spr_u06E9__u21C6_/* $VF was: spr۩⇆ */()));
      } catch (IllegalStateException illegalstateexception) {
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mb@mAw\u000ef@`AgK#EfW9\u000e"))
               .append(illegalstateexception.getMessage())
               .toString(),
            illegalstateexception
         );
      } catch (spryhg spryhg) {
         throw new sprcsl(
            new StringBuilder().insert(0, sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("n|csbi-j\u007f|}=fxt'-")).append(spryhg.getMessage()).toString(), spryhg
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 1;
      int l1 = 5 << 3 ^ 2 ^ 5;
      int i2 = 2 << 3 ^ 3 ^ 5;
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

   public sprhkm spr_u322B__u20E1__uFEFF__u2014_/* $VF was: spr㈫⃡﻿— */(sprtpl sprtpl) throws sprcsl {
      try {
         return this.spr_u244A__u21AE_/* $VF was: spr⑊↮ */(this.spr_u2444__u21AE_/* $VF was: spr⑄↮ */(sprtpl.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IOException ioexception) {
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mb@mAw\u000ef@`AgK#Mf\\wGeG`OwK9\u000e"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   private /* synthetic */ byte[] spr_u2444__u21AE_(byte[] arg0) {
        if (this.spr_u2031_ != null) {
            return this.spr_u2031_.spr_u2545_(arg0);
        }
        return arg0;
    }

   private /* synthetic */ sprhkm spr_u244A__u21AE_(byte[] arg0) throws sprcsl {
        sprdye sprdye2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        OutputStream outputStream = this.spr_u203C_.spr_u2440_((OutputStream)byteArrayOutputStream);
        try {
            OutputStream outputStream2 = outputStream;
            outputStream2.write(arg0);
            outputStream2.close();
        }
        catch (IOException iOException) {
            throw new sprcsl(new StringBuilder().insert(0, sprvzy.spr_u2156__u201C_((String)"Mb@mAw\u000es\\lMf]p\u000egOwO9\u000e")).append(iOException.getMessage()).toString(), (Throwable)iOException);
        }
        sprddm sprddm2 = null;
        sprddm sprddm3 = this.spr_u203C_.spr_u250C_();
        try {
            sprfql sprfql2 = this;
            sprfql2.spr_u201D_.spr_u258E__u2013_(sprfql2.spr_u203C_.spr_u2447_());
            sprfql sprfql3 = this;
            sprdye2 = new sprdye(sprfql3.spr_u201D_.spr_u258E__u2013_(sprfql3.spr_u203C_.spr_u2447_()));
        }
        catch (spryhg spryhg2) {
            throw new sprcsl(new StringBuilder().insert(0, sprbwn.spr_u2156__u201C_((String)"n|csbi-j\u007f|}=fxt'-")).append(spryhg2.getMessage()).toString(), (Throwable)spryhg2);
        }
        sprddm sprddm4 = this.spr_u201D_.spr_u250C_();
        sproug sproug2 = null;
        sprdye sprdye3 = new sprdye(byteArrayOutputStream.toByteArray());
        return new sprhkm(sprddm2, sprddm3, (sprgbf)sprdye2, sprddm4, sproug2, (sprgbf)sprdye3);
    }
}
