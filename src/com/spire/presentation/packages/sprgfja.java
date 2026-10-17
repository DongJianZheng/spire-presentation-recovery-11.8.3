package com.spire.presentation.packages;

import java.io.File;

public class sprgfja extends spreen {
   private boolean spr_u2018_ = false;
   private boolean spr_u2020_;
   private final String spr_u2026_;
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private sprguda spr_u2031_;

   // $VF: synthetic method
   private sprgfja(int arg0, String arg1, int arg2, int arg3) {
      if (arg0 != -2 && arg0 <= 0) {
         throw new sprawja(
            sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bc\u001fp\u001cd*\u007f\u0003s"), sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cr`tgtex3sfpqxa=axbhzovy=")
         );
      }

      boolean var5 = arg0 > 0;
      if ((this.spr_u2026_ = arg1) == null) {
         throw new sprkyja("path", sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(")w\r~Yu\u0018x\u0017y\r6\u001bsYx\fz\u00158"));
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(arg1).length() == 0) {
         throw new sprquha(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vpcij=c|gu3srpv=zn3s|i3qvzrq="));
      }

      if (arg2 < 1 || arg2 > 6) {
         throw new sprawja(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014y\u001ds"), sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("X}h~=e|\u007fhv=d|`=|hg=|{3qvzrq3orstx="));
      }

      if (arg3 >= 1 && arg3 <= 3) {
         String var6;
         if (arg3 == 1) {
            this.spr_u2020_ = false;
            this.spr_u203C_ = true;
            var6 = "r";
         } else if (arg3 == 2) {
            this.spr_u2020_ = true;
            this.spr_u203C_ = false;
            var6 = sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ba");
         } else {
            this.spr_u203C_ = this.spr_u2020_ = true;
            var6 = sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("od");
         }

         File var7 = new File(arg1);
         if (arg2 == 6) {
            if (arg3 == 3) {
               throw new sprquha(
                  sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "W\tf\u001cx\u001d6\u0018u\u001as\neYu\u0018xYt\u001c6\u000bs\bc\u001ce\rs\u001d6\u0016x\u0015oY\u007f\u00176\u000ed\u0010b\u001c;\u0016x\u0015oY{\u0016r\u001c8"
                  )
               );
            }

            if (arg3 == 1) {
               String var10 = sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("^|pqt}t}z3[zqvP|yv'3f#`3jzi{=Ut\u007fxR~px`n)=h,n=zn3t}krqzy=");
               Object[] var11 = new Object[2];
               boolean var12 = true;
               var11[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprpjja.class, arg2);
               var11[1] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(spryeja.class, arg3);
               throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(var10, var11));
            }
         }

         if ((arg2 == 2 || arg2 == 1 || arg2 == 5) && arg3 == 1) {
            String var10002 = sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ":y\u0014t\u0010x\u0010x\u001e6?\u007f\u0015s4y\u001dsC6\u0002&\u00046\u000e\u007f\r~YP\u0010z\u001cW\u001au\u001ce\n,YmHkY\u007f\n6\u0010x\u000fw\u0015\u007f\u001d8"
            );
            Object[] var10003 = new Object[2];
            boolean var10005 = true;
            var10003[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprpjja.class, arg2);
            var10003[1] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(spryeja.class, arg3);
            throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(var10002, var10003));
         }

         sprgfja var9;
         label93: {
            if (var7.exists()) {
               if (arg2 == 1) {
                  throw new sprwdda(
                     new StringBuilder()
                        .insert(0, sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("P|}:g=pov|gx3svj3{zqv33[zqv=4"))
                        .append(arg1)
                        .append(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^6\u0018z\u000bs\u0018r\u00006\u001cn\u0010e\r8"))
                        .toString()
                  );
               }

               if (arg2 == 2 || arg2 == 5) {
                  var7.delete();
               }

               int var10000;
               if (var5) {
                  this.spr_u2031_ = new sprguda(var7, var6, arg0);
                  var10000 = arg2;
               } else {
                  this.spr_u2031_ = new sprguda(var7, var6);
                  var10000 = arg2;
               }

               if (var10000 == 6) {
                  var9 = this;
                  this.spr_u2031_.spr_u233C__u252D_/* $VF was: spr⌼┭ */(this.spr_u2031_.spr_u2026__u21A0_/* $VF was: spr…↠ */());
                  break label93;
               }
            } else {
               if (arg2 == 3 || arg2 == 5) {
                  throw new spreeja(
                     new StringBuilder().insert(0, sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("P|}:g=ut}y3{zqv'3")).append(arg1).append(".").toString(), arg1
                  );
               }

               if (var5) {
                  var9 = this;
                  this.spr_u2031_ = new sprguda(var7, var6, arg0);
                  break label93;
               }

               if (var6.equals("r") && arg2 == 4) {
                  var6 = sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ba");
                  var9 = this;
                  this.spr_u2031_ = new sprguda(var7, var6);
                  this.spr_u2031_.spr_u2532__u2122_/* $VF was: spr┲™ */(true);
                  break label93;
               }

               this.spr_u2031_ = new sprguda(var7, var6);
            }

            var9 = this;
         }

         var9.spr_u201D_ = true;
      } else {
         throw new sprawja(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018u\u001as\ne"), sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("X}h~=e|\u007fhv=d|`=|hg=|{3qvzrq3orstx="));
      }
   }

   @Override
   public sprmja spr_u2592__u2501_/* $VF was: spr▒━ */(byte[] abyte, int i, int j, sprljda sprljda, Object object) {
      if (abyte == null) {
         throw new sprkyja("array");
      } else if (i < 0) {
         throw new sprawja("offset", sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]r}0}xt|gtex3sfpqxa=axbhzovy="));
      } else if (j < 0) {
         throw new sprawja(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017c\u0014T\u0000b\u001ce"), sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]r}0}xt|gtex3sfpqxa=axbhzovy="));
      } else if (abyte.length - i < j) {
         throw new sprquha(
            sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "6p\u001fe\u001cbYw\u0017rYz\u001cx\u001eb\u00116\u000es\u000bsYy\fbYy\u001f6\u001by\fx\u001deYp\u0016dYb\u0011sYw\u000bd\u0018oYy\u000b6\u001ay\fx\r6\u0010eYq\u000bs\u0018b\u001cdYb\u0011w\u00176\r~\u001c6\u0017c\u0014t\u001cdYy\u001f6\u001cz\u001c{\u001cx\reYp\u000by\u00146\u0010x\u001ds\u00016\ryYb\u0011sYs\u0017rYy\u001f6\r~\u001c6\ny\fd\u001asYu\u0016z\u0015s\u001ab\u0010y\u00178"
            )
         );
      } else if (this.spr_u2018_) {
         throw new sprofia(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("^rs}rg=r~px`n3|3~\u007fr`xw=ut\u007fx="));
      } else {
         return super.spr_u2592__u2501_/* $VF was: spr▒━ */(abyte, i, j, sprljda, object);
      }
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      if (this.spr_u2018_) {
         throw new sprofia(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":w\u0017x\u0016bYw\u001au\u001ce\n6\u00186\u001az\u0016e\u001crYp\u0010z\u001c8"));
      }

      this.spr_u2031_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u2020_;
   }

   public sprgfja(String s, boolean i, boolean j) {
      this.spr_u2026_ = s;
      if (i && j) {
         File file1;
         if ((file1 = new File(s)).exists()) {
            file1.delete();
         }
      } else if (!i && !j && !new File(s).exists()) {
         throw new spreeja(new StringBuilder().insert(0, sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("P|}:g=ut}y3ov|w0|s\u007fd3{zqv'3")).append(s).toString());
      }

      this.spr_u2031_ = new sprguda(s, i ? sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ba") : "r");
      this.spr_u2020_ = (boolean)i;
      this.spr_u203C_ = true;
      this.spr_u201D_ = true;
   }

   @Override
   public int spr_u2590__u2502_/* $VF was: spr▐│ */(sprmja sprmja) {
      if (sprmja == null) {
         throw new sprkyja(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("rnjspOvnfqg"));
      } else {
         return super.spr_u2590__u2502_/* $VF was: spr▐│ */(sprmja);
      }
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      if (i < 0L) {
         throw new sprawja("value", sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]r}0}xt|gtex3sfpqxa=axbhzovy="));
      }

      if (this.spr_u2018_) {
         throw new sprofia(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":w\u0017x\u0016bYw\u001au\u001ce\n6\u00186\u001az\u0016e\u001crYp\u0010z\u001c8"));
      }

      if (!this.spr_u2046__u2502_/* $VF was: spr⁆│ */()) {
         throw new sprmmia(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ngov|~=wrvn3s|i3nfmcrai3nvxxt}z="));
      }

      this.spr_u2031_.spr_u233C__u252D_/* $VF was: spr⌼┭ */(i);
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u203C_;
   }

   @Override
   public int spr_u2501__u00A9_/* $VF was: spr━© */() {
      if (this.spr_u2018_) {
         throw new sprofia(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":w\u0017x\u0016bYw\u001au\u001ce\n6\u00186\u001az\u0016e\u001crYp\u0010z\u001c8"));
      } else if (this.spr_u203C_) {
         return this.spr_u2031_.spr_u00A7_/* $VF was: spr§ */();
      } else {
         throw new sprmmia(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ngov|~=wrvn3s|i3nfmcrai3ov|wt}z="));
      }
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      if (this.spr_u2018_) {
         throw new sprofia(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":w\u0017x\u0016bYw\u001au\u001ce\n6\u00186\u001az\u0016e\u001crYp\u0010z\u001c8"));
      } else if (!this.spr_u2046__u2502_/* $VF was: spr⁆│ */()) {
         throw new sprmmia(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ngov|~=wrvn3s|i3nfmcrai3nvxxt}z="));
      } else {
         return this.spr_u2031_.spr_u2026__u21A0_/* $VF was: spr…↠ */();
      }
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja("array", sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";c\u001fp\u001cdYu\u0018x\u0017y\r6\u001bsYx\fz\u00158"));
      }

      if (j < 0) {
         throw new sprawja("count", sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]r}0}xt|gtex3sfpqxa=axbhzovy="));
      }

      if (i < 0) {
         throw new sprawja(
            "offset", sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0016xTx\u001cq\u0018b\u0010`\u001c6\u0017c\u0014t\u001cdYd\u001cg\f\u007f\u000bs\u001d8")
         );
      }

      if (abyte.length - i < j) {
         throw new sprquha(
            sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Ru{`xg=rsw=\u007fx}zgu3jvov=|hg=|{3\u007f|h}y`=ura=guv=roa|j=|o3~|h}i3t`=tov|gxa=gurs3i{x3sfpqxa=|{3x\u007fx~x}i`=uo|p3t}yve3i|=guv=vsw=|{3i{x3n|ha~v=pr\u007fqv~gt|s="
            )
         );
      }

      if (this.spr_u2018_) {
         throw new sprofia(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":w\u0017x\u0016bYw\u001au\u001ce\n6\u00186\u001az\u0016e\u001crYp\u0010z\u001c8"));
      }

      if (this.spr_u2020_) {
         this.spr_u2031_.write(abyte, i, j);
      } else {
         throw new sprmmia(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ngov|~=wrvn3s|i3nfmcrai3jatgt}z="));
      }
   }

   @Override
   public sprmja spr_u2582__u2502_/* $VF was: spr▂│ */(byte[] abyte, int i, int j, sprljda sprljda, Object object) {
      if (abyte == null) {
         throw new sprkyja(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bc\u001fp\u001cd"));
      } else if (i < 0) {
         throw new sprawja("offset", sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]r}0}xt|gtex3sfpqxa=axbhzovy="));
      } else if (j < 0) {
         throw new sprawja(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017c\u0014T\u0000b\u001ce"), sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]r}0}xt|gtex3sfpqxa=axbhzovy="));
      } else if (abyte.length - i < j) {
         throw new sprquha(
            sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "6p\u001fe\u001cbYw\u0017rYz\u001cx\u001eb\u00116\u000es\u000bsYy\fbYy\u001f6\u001by\fx\u001deYp\u0016dYb\u0011sYw\u000bd\u0018oYy\u000b6\u001ay\fx\r6\u0010eYq\u000bs\u0018b\u001cdYb\u0011w\u00176\r~\u001c6\u0017c\u0014t\u001cdYy\u001f6\u001cz\u001c{\u001cx\reYp\u000by\u00146\u0010x\u001ds\u00016\ryYb\u0011sYs\u0017rYy\u001f6\r~\u001c6\ny\fd\u001asYu\u0016z\u0015s\u001ab\u0010y\u00178"
            )
         );
      } else if (this.spr_u2018_) {
         throw new sprofia(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("^rs}rg=r~px`n3|3~\u007fr`xw=ut\u007fx="));
      } else {
         return super.spr_u2582__u2502_/* $VF was: spr▂│ */(abyte, i, j, sprljda, object);
      }
   }

   public sprgfja(String s, int i) {
      this(s, i, i == 6 ? 2 : 3);
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      if (this.spr_u2018_) {
         throw new sprofia(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":w\u0017x\u0016bYw\u001au\u001ce\n6\u00186\u001az\u0016e\u001crYp\u0010z\u001c8"));
      } else if (!this.spr_u2046__u2502_/* $VF was: spr⁆│ */()) {
         throw new sprmmia(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ngov|~=wrvn3s|i3nfmcrai3nvxxt}z="));
      } else {
         return this.spr_u2031_.spr_u2543__u2122_/* $VF was: spr╃™ */();
      }
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja("array", sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";c\u001fp\u001cdYu\u0018x\u0017y\r6\u001bsYx\fz\u00158"));
      } else if (i < 0) {
         throw new sprawja("offset", sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]r}0}xt|gtex3sfpqxa=axbhzovy="));
      } else if (j < 0) {
         throw new sprawja(
            "count", sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0016xTx\u001cq\u0018b\u0010`\u001c6\u0017c\u0014t\u001cdYd\u001cg\f\u007f\u000bs\u001d8")
         );
      } else if (abyte.length - i < j) {
         throw new sprquha(
            sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Ru{`xg=rsw=\u007fx}zgu3jvov=|hg=|{3\u007f|h}y`=ura=guv=roa|j=|o3~|h}i3t`=tov|gxa=gurs3i{x3sfpqxa=|{3x\u007fx~x}i`=uo|p3t}yve3i|=guv=vsw=|{3i{x3n|ha~v=pr\u007fqv~gt|s="
            )
         );
      } else if (this.spr_u2018_) {
         throw new sprofia(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":w\u0017x\u0016bYw\u001au\u001ce\n6\u00186\u001az\u0016e\u001crYp\u0010z\u001c8"));
      } else if (this.spr_u203C_) {
         int k;
         return (k = this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j)) == -1 ? 0 : k;
      } else {
         throw new sprmmia(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ngov|~=wrvn3s|i3nfmcrai3ov|wt}z="));
      }
   }

   public sprgfja(String s, int i, int j, int k, int l) {
      this(l, s, i, j);
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      if (i < 0L) {
         throw new sprawja(
            "length", sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0016xTx\u001cq\u0018b\u0010`\u001c6\u0017c\u0014t\u001cdYd\u001cg\f\u007f\u000bs\u001d8")
         );
      }

      if (i == Long.MAX_VALUE) {
         throw new sprawja("length", sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ut\u007fx3qvsti{=gr|=qtt"));
      }

      if (this.spr_u2018_) {
         throw new sprofia(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":w\u0017x\u0016bYw\u001au\u001ce\n6\u00186\u001az\u0016e\u001crYp\u0010z\u001c8"));
      }

      if (!this.spr_u2046__u2502_/* $VF was: spr⁆│ */()) {
         throw new sprmmia(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ngov|~=wrvn3s|i3nfmcrai3nvxxt}z="));
      }

      if (!this.spr_u2020_) {
         throw new sprmmia(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*b\u000bs\u0018{Yr\u0016s\n6\u0017y\r6\nc\tf\u0016d\r6\u000ed\u0010b\u0010x\u001e8"));
      }

      this.spr_u2031_.spr_u215C__u2501_/* $VF was: spr⅜━ */(i);
   }

   @Override
   public void spr_u2526__u2502_/* $VF was: spr┦│ */(sprmja sprmja) {
      if (sprmja == null) {
         throw new sprkyja(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("rnjspOvnfqg"));
      }

      super.spr_u2526__u2502_/* $VF was: spr┦│ */(sprmja);
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      if (j < 0 || j > 2) {
         throw new sprquha(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0x\u000fw\u0015\u007f\u001d6\ns\u001c}Yy\u000b\u007f\u001e\u007f\u00178"));
      }

      if (this.spr_u2018_) {
         throw new sprofia(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("^rs}rg=r~px`n3|3~\u007fr`xw=ut\u007fx="));
      }

      if (!this.spr_u2046__u2502_/* $VF was: spr⁆│ */()) {
         throw new sprmmia(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*b\u000bs\u0018{Yr\u0016s\n6\u0017y\r6\nc\tf\u0016d\r6\ns\u001c}\u0010x\u001e8"));
      }

      sprgfja sprgfja;
      switch (j) {
         case 0:
            sprgfja = this;


            this.spr_u2031_.spr_u233C__u252D_/* $VF was: spr⌼┭ */(i);
            break;
         case 1:
            sprgfja = this;
            this.spr_u2031_.spr_u233C__u252D_/* $VF was: spr⌼┭ */(this.spr_u2031_.spr_u2543__u2122_/* $VF was: spr╃™ */() + i);
            break;
         case 2:
            this.spr_u2031_.spr_u233C__u252D_/* $VF was: spr⌼┭ */(this.spr_u2031_.spr_u2026__u21A0_/* $VF was: spr…↠ */() + i);
         default:
            sprgfja = this;
      }

      return sprgfja.spr_u2031_.spr_u2543__u2122_/* $VF was: spr╃™ */();
   }

   public sprgfja(String s, int i, int j) {
      this(-2, s, i, j);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      try {
         if (this.spr_u2031_ != null && !this.spr_u2031_.spr_u21C6__u2509_/* $VF was: spr⇆┉ */()) {
            this.spr_u2031_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      } catch (Throwable throwable) {
         this.spr_u2020_ = this.spr_u203C_ = false;
         this.spr_u201D_ = false;
         super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
         this.spr_u2018_ = true;
         throw throwable;
      }

      this.spr_u203C_ = false;
      this.spr_u2020_ = false;
      this.spr_u201D_ = false;
      super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
      this.spr_u2018_ = true;
   }

   @Override
   public void spr_u00AE__u2503_/* $VF was: spr®┃ */(byte i) {
      if (this.spr_u2018_) {
         throw new sprofia(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("^rs}rg=r~px`n3|3~\u007fr`xw=ut\u007fx="));
      }

      if (this.spr_u2020_) {
         this.spr_u2031_.write(i);
      } else {
         throw new sprmmia(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*b\u000bs\u0018{Yr\u0016s\n6\u0017y\r6\nc\tf\u0016d\r6\u000ed\u0010b\u0010x\u001e8"));
      }
   }

   public sprgfja(String s, int i, int j, int k) {
      this(s, i, j);
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return this.spr_u201D_;
   }
}
