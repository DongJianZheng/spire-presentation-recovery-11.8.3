package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbbl;
import com.spire.presentation.packages.sprbgk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprcaz;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdim;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprgkl;
import com.spire.presentation.packages.sprhl;
import com.spire.presentation.packages.spris;
import com.spire.presentation.packages.sprkaz;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmml;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprvm;
import com.spire.presentation.packages.sprwn;
import com.spire.presentation.packages.sprwr;
import com.spire.presentation.packages.spryye;
import java.io.IOException;
import java.util.Hashtable;

public class sprfkk implements sprvm {
   private final sprgf spr_u2020_;
   private final sprddm spr_u2026_;
   private boolean spr_u203C_;
   private static final Hashtable spr_u201D_ = new Hashtable();
   private final sprwn spr_u2031_ = new sprgkl(new sprbbl());

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
   }

   static {
      spr_u201D_.put(sprcaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("3R1^,_P)Y"), spris.spr_u2018_);
      spr_u201D_.put("RIPEMD160", spris.spr_u2013_);
      spr_u201D_.put(sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u001a\u0004\u0016\u0019\u0017ffb"), spris.spr_u2022_);
      spr_u201D_.put("SHA-1", sprhl.spr_u25A9_);
      spr_u201D_.put("SHA-224", sprwr.spr_u2243_);
      spr_u201D_.put("SHA-256", sprwr.spr_u233B_);
      spr_u201D_.put("SHA-384", sprwr.spr_u00B6_);
      spr_u201D_.put("SHA-512", sprwr.spr_u2013_);
      spr_u201D_.put(sprcaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2S 6T*S4S)U"), sprwr.spr_uFE3B_);
      spr_u201D_.put("SHA-512/256", sprwr.spr_u222B_);
      spr_u201D_.put(sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u001c\u0012g~fa`"), sprwr.spr_u00AE_);
      spr_u201D_.put("SHA3-256", sprwr.spr_u2506_);
      spr_u201D_.put(sprcaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("H)ZR6R#U"), sprwr.spr_u2247_);
      spr_u201D_.put(sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u001c\u0012g~abf"), sprwr.spr_u2326_);
      spr_u201D_.put(sprcaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",_S"), sprdl.spr_u06E9_);
      spr_u201D_.put(sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0017`"), sprdl.spr_u251D__uFEFF__u2014_);
      spr_u201D_.put("MD5", sprdl.spr_u258F__uFEFF__u2014_);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u203C_ = (boolean)i;
      spryye spryye;
      boolean flag;
      if (sprbj instanceof sprbgk) {
         spryye = (spryye)((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
         flag = (boolean)i;
      } else {
         spryye = (spryye)sprbj;
         flag = (boolean)i;
      }

      if (flag && !spryye.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprcaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\b|\u000fr\u000f|Ai\u0004j\u0014r\u0013~\u0012;\u0011i\bm\u0000o\u0004;\n~\u0018")
         );
      }

      if (!i && spryye.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("%1!=5=05'=<:s&6%&=!1 t#!18:7s?6-"));
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
   }

   /** @deprecated */
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2020_.spr_u2589_/* $VF was: spr▉ */()).append(sprcaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016r\u0015s3H ")).toString();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2020_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public sprfkk(sprgf sprgf) {
      this(sprgf, (sprlem)spr_u201D_.get(sprgf.spr_u2589_/* $VF was: spr▉ */()));
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() throws sprmml, sprddl {
      if (!this.spr_u203C_) {
         throw new IllegalStateException(sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006 5\u0017=41  \u0000=4:6&s:< s==='=28:'60s2<&s':3=5'!!1s36:6&2 :;=z"));
      }

      byte[] abyte2 = new byte[this.spr_u2020_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte2;
      this.spr_u2020_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         byte[] abyte1 = this.spr_u2519__u2022_/* $VF was: spr┙• */(abyte);
         return this.spr_u2031_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
      } catch (IOException ioexception) {
         throw new sprmml(
            new StringBuilder()
               .insert(0, sprcaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u000fz\u0003w\u0004;\u0015tA~\u000fx\u000e\u007f\u0004;\u0012r\u0006u\u0000o\u0014i\u0004!A"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2020_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (this.spr_u203C_) {
         throw new IllegalStateException(sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001'2\u0010:36''\u0007:3=1!t=;'t::: :5?= 17t5;!t%1!=5=05'=<:"));
      }

      byte[] abyte4 = new byte[this.spr_u2020_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      this.spr_u2020_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      byte[] abyte2;
      byte[] abyte3;
      try {
         abyte2 = this.spr_u2031_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
         abyte3 = this.spr_u2519__u2022_/* $VF was: spr┙• */(abyte1);
      } catch (Exception exception) {
         return false;
      }

      if (abyte2.length == abyte3.length) {
         return sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2, abyte3);
      }

      if (abyte2.length != abyte3.length - 2) {
         sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte3, abyte3);
         return false;
      }

      int i = abyte2.length - abyte1.length - 2;
      int j = abyte3.length - abyte1.length - 2;
      abyte3[1] = (byte)(abyte3[1] - 2);
      abyte3[3] = (byte)(abyte3[3] - 2);
      int k = 0;

      int l;
      for (int j1 = l = 0; j1 < abyte1.length; j1 = l) {
         byte b0 = abyte2[i + l];
         byte b3 = abyte3[j + l];
         l++;
         k |= b0 ^ b3;
      }

      for (int i1 = l = 0; i1 < i; i1 = l) {
         byte b1 = abyte2[l];
         byte b2 = abyte3[l];
         l++;
         k |= b1 ^ b2;
      }

      return k == 0;
   }

   public sprfkk(sprgf sprgf, sprlem sprlem) {
      this.spr_u2020_ = sprgf;
      if (sprlem != null) {
         this.spr_u2026_ = new sprddm(sprlem, sprpen.spr_u2031_);
      } else {
         this.spr_u2026_ = null;
      }
   }

   private /* synthetic */ byte[] spr_u2519__u2022_(byte[] arg0) throws IOException {
        if (this.spr_u2026_ != null) {
            sprdim sprdim2 = new sprdim(this.spr_u2026_, arg0);
            return sprdim2.spr_u2339__u201C_("DER");
        }
        try {
            sprdim.spr_u2531__u201C_((Object)arg0);
            return arg0;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new IOException(new StringBuilder().insert(0, sprcaz.spr_u2156__u201C_((String)"\fz\r}\u000ei\f~\u0005;%r\u0006~\u0012o(u\u0007tA}\u000eiAU.U$l\bo\tI2ZAs\u0000h\t!A")).append(illegalArgumentException.getMessage()).toString());
        }
    }
}
