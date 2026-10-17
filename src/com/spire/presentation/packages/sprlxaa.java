package com.spire.presentation.packages;

public class sprlxaa {
   private long spr_u00AE_;
   private byte[] spr_u00A9_;
   private byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private sprwtha spr_u201C_;
   private long spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private long spr_u203C_;
   private sprqpaa spr_u201D_;
   private byte[] spr_u2031_;

   public sprpdja spr_u258F__u25A2_/* $VF was: spr▏▢ */(spreen spreen) throws Exception {
      this.spr_u2022__u25A2_/* $VF was: spr•▢ */(this.spr_u2020_);
      sprujo sprujo = new sprujo(spreen);
      sprpdja sprpdja = new sprpdja((int)(spreen.spr_u2031__u2013_/* $VF was: spr‱– */() / 16L) * 16 + 8);
      sprfgja sprfgja = new sprfgja(sprpdja);
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] a = abyte1;
      int j = 0;
      a[0] = (byte)(spreen.spr_u2031__u2013_/* $VF was: spr‱– */() & 255L);
      a[1] = (byte)((spreen.spr_u2031__u2013_/* $VF was: spr‱– */() & 65280L) >> 8);
      a[2] = (byte)((spreen.spr_u2031__u2013_/* $VF was: spr‱– */() & 16711680L) >> 16);
      a[3] = (byte)((spreen.spr_u2031__u2013_/* $VF was: spr‱– */() & 4278190080L) >> 24);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(a);

      for (int ax = 0; j < (spreen.spr_u2031__u2013_/* $VF was: spr‱– */() + 15L) / 16L; j = ax) {
         abyte1 = new byte[16];
         flag = true;
         a = abyte1;
         sprujo.spr_u2586__u00AC_/* $VF was: spr▆¬ */(a, 0, 16);
         ax++;
         this.spr_u201D_.spr_u257F__u25A2_/* $VF was: spr╿▢ */(a, a);
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(a);
      }

      sprpdja.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
      return sprpdja;
   }

   public sprlxaa(String s, int i) {
      byte[] abyte = new byte[20];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u00AE_ = 24L;
      this.spr_u203C_ = 32772L;
      this.spr_u2018_ = 26126L;
      this.spr_u2031_ = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
      sprlxaa sprlxaa;
      switch (i) {
         case 128:
            sprlxaa = this;


            this.spr_u2018_ = 26126L;
            break;
         case 192:
            sprlxaa = this;
            this.spr_u2018_ = 26127L;
            break;
         case 256:
            sprlxaa = this;
            this.spr_u2018_ = 26128L;
            break;
         default:
            throw new IllegalArgumentException(sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u0014\"Q7\u00145\u0016/\u0019{"));
      }

      if (sprlxaa.spr_u2031_.length >= 1 && this.spr_u2031_ != null) {
         this.spr_u00A9_ = sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().spr_u21C7_/* $VF was: spr⇇ */();
         this.spr_u201C_ = new spriaia();
         this.spr_u2020_ = this.spr_u258D__u25A4_/* $VF was: spr▍▤ */(this.spr_u2031_, this.spr_u00A9_);
      } else {
         throw new IllegalArgumentException(
            sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "w\u0011FYS\u0018P\nT\u0016Q\u001d\u0003\u001aL\fO\u001d\u0003\u0017L\r\u0003\u001bFYM\fO\u0015\u0003\u0016QYF\u0014S\rZY"
            )
         );
      }
   }

   public sprlxaa(byte[] abyte, String s) {
      byte[] abyte6 = new byte[20];
      boolean flag2 = true;
      this.spr_u2020_ = abyte6;
      this.spr_u00AE_ = 24L;
      this.spr_u203C_ = 32772L;
      this.spr_u2018_ = 26126L;
      int i = 8;
      int a = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(abyte, i);
      long ax = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, i + 12);
      long axx = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, i + 16);
      long axxx = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, i + 20);
      long j1 = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, i + 24);
      String s1 = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, i + 36, a - 34);
      a = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(abyte, i = 12 + a);
      byte[] abyte5 = new byte[a];
      i += 4;
      boolean flag1 = true;
      byte[] abyte1 = abyte5;
      abyte5 = new byte[a];
      flag1 = true;
      byte[] axxxx = abyte5;
      System.arraycopy(abyte, i, abyte1, 0, a);
      int k1;
      System.arraycopy(abyte, k1 = i + a, axxxx, 0, a);
      i = k1 + a;
      int l1 = abyte.length;
      i += 4;
      byte[] abyte4 = new byte[l1 - i];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      System.arraycopy(abyte, i, abyte3, 0, abyte3.length);
      i += a;
      this.spr_u2031_ = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
      if (this.spr_u2031_.length >= 1 && this.spr_u2031_ != null) {
         switch ((int)ax) {
            case 26126:
            case 26127:
            case 26128:
               this.spr_u2018_ = ax;
               this.spr_u00AE_ = j1;
               this.spr_u203C_ = axx;
               this.spr_u2019_ = axxxx;
               this.spr_u00B6_ = abyte3;
               this.spr_u00A9_ = abyte1;
               this.spr_u201C_ = new spriaia();
               this.spr_u2020_ = this.spr_u258D__u25A4_/* $VF was: spr▍▤ */(this.spr_u2031_, this.spr_u00A9_);
               return;
            default:
               throw new IllegalArgumentException(sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */(",M\u0012L\u000eMYb\u0015D0GY"));
         }
      } else {
         throw new IllegalArgumentException(
            sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("%3\u0014{\u0001:\u0002(\u00064\u0003?Q8\u001e.\u001d?Q5\u001e/Q9\u0014{\u00146\u0001/\b{")
         );
      }
   }

   public boolean spr_u224C__u25A5_/* $VF was: spr≌▥ */() throws Exception {
      this.spr_u2022__u25A2_/* $VF was: spr•▢ */(this.spr_u2020_);
      byte[] abyte2 = new byte[16];
      boolean flag = true;
      byte[] a = abyte2;
      this.spr_u201D_.spr_u232B__u25A2_/* $VF was: spr⌫▢ */(this.spr_u2019_, a);
      byte[] ax = this.spr_u201C_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(a);
      this.spr_u201D_.spr_u232B__u25A2_/* $VF was: spr⌫▢ */(this.spr_u00B6_, this.spr_u00B6_);

      int axx;
      for (int j = axx = 0; j < 14; j = ++axx) {
         if (this.spr_u00B6_[axx] != ax[axx]) {
            return false;
         }
      }

      return true;
   }

   public sprpdja spr_u232B__u25A5_/* $VF was: spr⌫▥ */(sprpdja sprpdja) throws Exception {
      this.spr_u2022__u25A2_/* $VF was: spr•▢ */(this.spr_u2020_);
      sprujo sprujo = new sprujo(sprpdja);
      byte[] abyte3 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte3;
      sprpdja.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 8);
      long i = sprtzja.spr_u203C__u2447__uFEFF__u2014_/* $VF was: spr‼⑇﻿— */(abyte, 0);
      sprpdja sprpdjax = new sprpdja((int)((sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */() + 15L) / 16L) * 16);
      sprfgja sprfgja = new sprfgja(sprpdjax);
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(8L, 0);
      byte[] abyte2 = new byte[16];
      boolean flag1 = true;
      byte[] abyte1 = abyte2;
      int a = 0;

      for (int k = a; k < (sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */() + 15L) / 16L; k = a) {
         sprujo.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, 16);
         a++;
         this.spr_u201D_.spr_u232B__u25A2_/* $VF was: spr⌫▢ */(abyte1, abyte1);
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte1);
      }

      sprujo.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      sprpdjax.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
      if (sprpdjax.spr_u2031__u2013_/* $VF was: spr‱– */() > i) {
         sprpdjax.spr_u215C__u2501_/* $VF was: spr⅜━ */(i);
      }

      return sprpdjax;
   }

   public sprpdja spr_u222B__u25A4_/* $VF was: spr∫▤ */() throws Exception {
      sprpdja sprpdja = new sprpdja(248);
      sprfgja sprfgja = new sprfgja(sprpdja);
      byte[] abyte5 = new byte[16];
      boolean flag3 = true;
      byte[] a = abyte5;
      a[0] = 3;
      a[2] = 2;
      a[4] = 36;
      a[8] = -92;
      a[12] = 36;
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(a);
      byte[] abyte7 = new byte[16];
      boolean flag5 = true;
      a = abyte7;
      a[4] = (byte)(this.spr_u2018_ & 4294967295L & 255L);
      a[5] = (byte)((this.spr_u2018_ & 4294967295L & 65280L) >> 8);
      a[8] = 4;
      a[9] = -128;
      a[12] = -128;
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(a);
      byte[] abyte3 = new byte[16];
      boolean flag4 = true;
      a = abyte3;
      a[0] = (byte)(this.spr_u00AE_ & 4294967295L & 255L);
      sprfgja.spr_u2581__u2513_/* $VF was: spr▁┓ */(a, 0, 12);
      byte[] abyte6 = new byte[16];
      boolean flag = true;
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(
         sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */()
            .spr_u2557__u2513_/* $VF was: spr╗┓ */(
               sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "<2\u0012)\u001e(\u001e=\u0005{45\u0019:\u001f8\u0014?Q\t\"\u001aQ:\u001f?Q\u001a4\bQ\u0018\u0003\"\u0001/\u001e<\u0003:\u00013\u00188Q\u000b\u00034\u00072\u0015>\u0003{Y\u000b\u00034\u00054\u0005\"\u0001>X["
               )
            )
      );
      this.spr_u258D__u25A4_/* $VF was: spr▍▤ */(this.spr_u2031_, this.spr_u00A9_);
      abyte6 = new byte[16];
      boolean flag1 = true;
      abyte6[0] = 0;
      abyte6[1] = 17;
      abyte6[2] = 17;
      abyte6[3] = 34;
      abyte6[4] = 34;
      abyte6[5] = 50;
      abyte6[6] = 51;
      abyte6[7] = 67;
      abyte6[8] = 68;
      abyte6[9] = 84;
      abyte6[10] = 85;
      abyte6[11] = 69;
      abyte6[12] = 36;
      abyte6[13] = 60;
      abyte6[14] = 68;
      abyte6[15] = 4;
      byte[] abyte1 = abyte6;
      abyte6 = new byte[4];
      boolean flag2 = true;
      a = abyte6;
      a[0] = 16;
      sprfgja.spr_u2581__u2513_/* $VF was: spr▁┓ */(a, 0, 4);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u00A9_);
      byte[] abyte8 = new byte[32];
      boolean flag7 = true;
      this.spr_u00B6_ = abyte8;
      System.arraycopy(this.spr_u201C_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte1), 0, this.spr_u00B6_, 0, 20);
      this.spr_u2022__u25A2_/* $VF was: spr•▢ */(this.spr_u2020_);
      this.spr_u201D_.spr_u257F__u25A2_/* $VF was: spr╿▢ */(abyte1, abyte1);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte1);
      byte[] abyte4 = new byte[4];
      boolean flag6 = true;
      a = abyte4;
      a[0] = 20;
      sprfgja.spr_u2581__u2513_/* $VF was: spr▁┓ */(a, 0, 4);
      abyte7 = new byte[16];
      flag5 = true;
      byte[] ax = abyte7;
      System.arraycopy(this.spr_u00B6_, 0, ax, 0, 16);
      this.spr_u201D_.spr_u257F__u25A2_/* $VF was: spr╿▢ */(ax, ax);
      System.arraycopy(ax, 0, this.spr_u00B6_, 0, 16);
      System.arraycopy(this.spr_u00B6_, 16, ax, 0, 16);
      this.spr_u201D_.spr_u257F__u25A2_/* $VF was: spr╿▢ */(ax, ax);
      System.arraycopy(abyte7, 0, this.spr_u00B6_, 16, 16);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u00B6_);
      sprfgja.spr_u258B__u2326__uFEFF__u2014_/* $VF was: spr▋⌦﻿— */(0, 0);
      return sprpdja;
   }

   private void spr_u2022__u25A2_(byte[] hashdata) {
      byte[] abyte0 = new byte[4];
      byte[] abyte1 = new byte[20];
      byte[] abyte2 = new byte[24];
      System.arraycopy(hashdata, 0, abyte2, 0, hashdata.length);
      spriaia spriaia = new spriaia();
      abyte1 = spriaia.spr_u2518__u215C_(abyte2);
      byte[] abyte3 = new byte[64];
      for (int i = 0; i < 64; i++) {
         abyte3[i] = 54;
      }
      for (int i = 0; i < 20; i++) {
         abyte3[i] = (byte)(abyte3[i] ^ abyte1[i]);
      }
      byte[] abyte4 = new byte[64];
      for (int i = 0; i < 64; i++) {
         abyte4[i] = 92;
      }
      for (int i = 0; i < 20; i++) {
         abyte4[i] = (byte)(abyte4[i] ^ abyte1[i]);
      }
      byte[] abyte5 = new byte[40];
      System.arraycopy(spriaia.spr_u2518__u215C_(abyte3), 0, abyte5, 0, 20);
      System.arraycopy(spriaia.spr_u2518__u215C_(abyte4), 0, abyte5, 20, 20);
      switch ((int)this.spr_u2018_) {
         case 26126:
            this.spr_u2026_ = new byte[16];
            System.arraycopy(abyte5, 0, this.spr_u2026_, 0, 16);
            this.spr_u201D_ = new sprqpaa(sprnwaa.spr_u2031_, this.spr_u2026_, 2);
            return;
         case 26127:
            this.spr_u2026_ = new byte[24];
            System.arraycopy(abyte5, 0, this.spr_u2026_, 0, 24);
            this.spr_u201D_ = new sprqpaa(sprnwaa.spr_u2020_, this.spr_u2026_, 2);
            return;
         case 26128:
            this.spr_u2026_ = new byte[24];
            System.arraycopy(abyte5, 0, this.spr_u2026_, 0, 32);
            this.spr_u201D_ = new sprqpaa(sprnwaa.spr_u2026_, this.spr_u2026_, 2);
      }
   }
   private byte[] spr_u258D__u25A4_(byte[] password, byte[] documentID) {
      byte[] digest = new byte[20];
      byte[] input = new byte[password.length + documentID.length];
      System.arraycopy(documentID, 0, input, 0, documentID.length);
      System.arraycopy(password, 0, input, documentID.length, password.length);
      digest = this.spr_u201C_.spr_u2518__u215C_(input);
      byte[] block = new byte[24];
      byte[] counter = new byte[4];
      long iteration = 0L;
      while ((iteration & 0xFFFFFFFFL) < 50000L) {
         counter = sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)iteration);
         System.arraycopy(counter, 0, block, 0, 4);
         System.arraycopy(digest, 0, block, 4, 20);
         digest = this.spr_u201C_.spr_u2518__u215C_(block);
         iteration++;
      }
      return digest;
   }
}
