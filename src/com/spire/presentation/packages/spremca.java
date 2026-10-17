package com.spire.presentation.packages;

public class spremca extends spreen {
   public sprgbda spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

   public int spr_u3181__u2503_/* $VF was: sprㆁ┃ */() {
      return this.spr_u201D_.spr_u203C_;
   }

   public static byte[] spr_u322F__u20E0__u2503_/* $VF was: spr㈯⃠┃ */(String s) {
      sprpdja sprpdja = new sprpdja();

      try {
         spremca spremca = new spremca(sprpdja, 0, 9);
         sprgbda.spr_u00A9__u2159_/* $VF was: spr©⅙ */(s, spremca);
         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      if (this.spr_u2031_) {
         throw new sprofia(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("pcCmy{XjKb"));
      }

      this.spr_u201D_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      throw new sprmmia();
   }

   public spremca(spreen spreen, int i, int j) {
      this(spreen, i, j, false);
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_) {
         throw new sprofia(sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("=K\u000eE4S\u0015B\u0006J"));
      }

      this.spr_u201D_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
   }

   public void spr_u2328__u2504_/* $VF was: spr⌨┄ */(int i) {
      if (this.spr_u2031_) {
         throw new sprofia(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("pcCmy{XjKb"));
      }

      this.spr_u201D_.spr_u2122_ = i;
   }

   public long spr_u2521__u2504_/* $VF was: spr┡┄ */() {
      return this.spr_u201D_.spr_u2026_.spr_u2022_;
   }

   public int spr_u246B__u2504_/* $VF was: spr⑫┄ */() {
      return this.spr_u201D_.spr_u2122_;
   }

   public static String spr_u250A__u2503_/* $VF was: spr┊┃ */(byte[] abyte) {
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         spremca spremca = new spremca(sprpdja, 1);
         return sprgbda.spr_u2505__u2159_/* $VF was: spr┅⅙ */(abyte, spremca);
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public void spr_u253B__u21A1_/* $VF was: spr┻↡ */(int i) {
      if (this.spr_u2031_) {
         throw new sprofia(sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("=K\u000eE4S\u0015B\u0006J"));
      }

      if (this.spr_u201D_.spr_u2021_ != null) {
         throw new sprurca(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("~gO/]`XdCaM/HzLiO}\nfY/KcXjKkS/Yj^!"));
      }

      if (i < 1024) {
         String s = sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "#H\t\u0000\u0013\u0007\u0005BGT\u000eK\u000b^I\u0007\u001c\u0017\u001a\u0007\u0005^\u0013B\u0014\u0018X\u00072T\u0002\u0007\u0006\u0007\u0005N\u0000@\u0002UGE\u0012A\u0001B\u0015\u000bGF\u0013\u0007\u000bB\u0006T\u0013\u0007\u001c\u0016\u001a\t"
         );
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = i;
         aobject[1] = 1024;
         throw new sprurca(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }

      this.spr_u201D_.spr_u203C_ = i;
   }

   public spremca(spreen spreen, int i, boolean j) {
      this(spreen, i, 6, (boolean)j);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      try {
         if (!this.spr_u2031_) {
            if (i && this.spr_u201D_ != null) {
               this.spr_u201D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }

            this.spr_u2031_ = true;
         }
      } catch (Throwable throwable) {
         super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
         throw throwable;
      }

      super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
   }

   public static byte[] spr_u2042__u2504_/* $VF was: spr⁂┄ */(byte[] abyte) {
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         spremca spremca = new spremca(sprpdja, 1);
         return sprgbda.spr_u2547__u2158_/* $VF was: spr╇⅘ */(abyte, spremca);
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      if (this.spr_u201D_.spr_u2019_ == 0) {
         return this.spr_u201D_.spr_u2026_.spr_u00AE_;
      } else {
         return this.spr_u201D_.spr_u2019_ == 1 ? this.spr_u201D_.spr_u2026_.spr_u2022_ : 0L;
      }
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_) {
         throw new sprofia(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("pcCmy{XjKb"));
      } else {
         return this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
      }
   }

   public spremca(spreen spreen, int i, int j, boolean k) {
      this.spr_u201D_ = new sprgbda(spreen, i, j, 1950, (boolean)k);
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      if (this.spr_u2031_) {
         throw new sprofia(sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("=K\u000eE4S\u0015B\u0006J"));
      } else {
         return this.spr_u201D_.spr_u2031_.spr_u251D__u2502_/* $VF was: spr┝│ */();
      }
   }

   public spremca(spreen spreen, int i) {
      this(spreen, i, 6, false);
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new sprmmia();
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      if (this.spr_u2031_) {
         throw new sprofia(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("pcCmy{XjKb"));
      } else {
         return this.spr_u201D_.spr_u2031_.spr_u201D__u2502_/* $VF was: spr”│ */();
      }
   }

   public long spr_u2019__u2504_/* $VF was: spr’┄ */() {
      return this.spr_u201D_.spr_u2026_.spr_u00AE_;
   }

   public static byte[] spr_u2476__u2503_/* $VF was: spr⑶┃ */(byte[] abyte) {
      sprpdja sprpdja = new sprpdja();

      try {
         spremca spremca = new spremca(sprpdja, 0, 9);
         sprgbda.spr_u2579__u2159_/* $VF was: spr╹⅙ */(abyte, spremca);
         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }
}
