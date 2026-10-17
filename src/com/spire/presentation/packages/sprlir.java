package com.spire.presentation.packages;

import com.spire.presentation.Shape;
import java.util.Iterator;

public class sprlir extends sprbgr {
   public sprjkr spr_u2046_;
   public String spr_u2122_;
   public sprtmr spr_u2021_;
   private static sprvqz spr_u2022_;
   public float spr_u00AE_ = 1.0F;
   private static sprvqz spr_u00A9_;
   public sprtmr spr_u2019_ = sprtmr.spr_u2031_;
   public sprhnr spr_u00B6_;
   public sprjkr spr_u201C_;
   private static sprvqz spr_u2018_;
   private static sprvqz spr_u2020_;
   public float spr_u2026_;
   public sprrjr spr_u203C_;
   public sprrjr spr_u201D_;
   public String spr_u2031_ = "";

   public sprlir(sprhfr sprhfr) {
      this.spr_u00B6_ = sprhnr.spr_u2026_;
      this.spr_u2046_ = sprjkr.spr_u2018_;
      this.spr_u2122_ = "";
      this.spr_u201C_ = sprjkr.spr_u2018_;
      this.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
   }

   public void spr_u2159__u253B_/* $VF was: spr⅙┻ */(sprckr sprckr, sprwgr sprwgr) {
      sprwvn sprwvn = this.spr_u2153__u253A_/* $VF was: spr⅓┺ */(this.spr_u2019_, this.spr_u2031_, this.spr_u2046_, this.spr_u201D_, sprckr, sprwgr);
      sprckr.spr_u21C6__u2540_/* $VF was: spr⇆╀ */(this.spr_u2021_, this.spr_u2122_, this.spr_u201C_, this.spr_u203C_);
      sprwvn sprwvnx = this.spr_u2153__u253A_/* $VF was: spr⅓┺ */(this.spr_u2021_, this.spr_u2122_, this.spr_u201C_, this.spr_u203C_, sprckr, sprwgr);
      if (!sprckr.spr_u21C7__u2540_/* $VF was: spr⇇╀ */(this)) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprckr.spr_u203C_, this);
         if (sprwvnx.size() != 0 && sprwvn.size() != 0) {
            int j;
            if (sprwvnx.size() != sprwvn.size()) {
               float f = this.spr_u2581__u253A_/* $VF was: spr▁┺ */(this.spr_u203C_, sprckr, (Shape)sprwvnx.get(0), 0.0F, false);

               int a;
               for (int l = a = 0; l < sprwvn.size(); l = a) {
                  sprrjr sprrjr = this.spr_u201D_;
                  Shape shape1 = (Shape)sprwvn.get(a);
                  a++;
                  this.spr_u2581__u253A_/* $VF was: spr▁┺ */(sprrjr, sprckr, shape1, f, true);
               }
            } else {
               for (int k = j = 0; k < sprwvnx.size(); k = j) {
                  float f1 = this.spr_u2581__u253A_/* $VF was: spr▁┺ */(this.spr_u203C_, sprckr, (Shape)sprwvnx.get(j), 0.0F, false);
                  sprrjr sprrjrx = this.spr_u201D_;
                  Shape shape = (Shape)sprwvn.get(j);
                  j++;
                  this.spr_u2581__u253A_/* $VF was: spr▁┺ */(sprrjrx, sprckr, shape, f1, true);
               }
            }
         }
      }
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "ch";
      astring[1] = "des";
      astring[2] = "self";
      spr_u2020_ = new sprvqz(astring);
      astring = new String[4];
      flag = true;
      astring[0] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\na\u001a");
      astring[1] = "gte";
      astring[2] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u001d ");
      astring[3] = "none";
      spr_u2018_ = new sprvqz(astring);
      astring = new String[10];
      flag = true;
      astring[0] = "all";
      astring[1] = "asst";
      astring[2] = "doc";
      astring[3] = "node";
      astring[4] = "nonAsst";
      astring[5] = "nonNorm";
      astring[6] = "norm";
      astring[7] = "parTrans";
      astring[8] = "pres";
      astring[9] = "sibTrans";
      spr_u00A9_ = new sprvqz(astring);
      astring = new String[64];
      flag = true;
      astring[0] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0003y\b~ v\t");
      astring[1] = "b";
      astring[2] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\f\"$$\u001b\"");
      astring[3] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\nw?q\u000b");
      astring[4] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b \u0007!-,\u001a1");
      astring[5] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r]\u000eb\b");
      astring[6] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\n\u000f#");
      astring[7] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0000~\u0001T\u0006c\u001b");
      astring[8] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n1\u001b\u001d");
      astring[9] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fd\u001dH v\t");
      astring[10] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n1\u001b\u001c");
      astring[11] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fd\u001dI v\t");
      astring[12] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r,\b(");
      astring[13] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n~\u000b]\u000eb\b");
      astring[14] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f+\r\u0015\b!");
      astring[15] = "h";
      astring[16] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("x.b'");
      astring[17] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\n\u000f#");
      astring[18] = "l";
      astring[19] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003]\u000eb\b");
      astring[20] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\n\u000f#");
      astring[21] = "none";
      astring[22] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001dy\u0002V\u0000~\u001bC\u0015");
      astring[23] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u00107\b\u0004\n&\u001d\u0017\b1\u0000*");
      astring[24] = "r";
      astring[25] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d]\u000eb\b");
      astring[26] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\n\u000f#");
      astring[27] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cu\fV\u0000~\u001bC\u0015");
      astring[28] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a \n\u0016\u0000':5");
      astring[29] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cy\rC\u001f");
      astring[30] = "sp";
      astring[31] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u001d \u0004\u0011\u0001,\n.");
      astring[32] = "t";
      astring[33] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b]\u000eb\b");
      astring[34] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\n\u000f#");
      astring[35] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb.");
      astring[36] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\u0007");
      astring[37] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb,");
      astring[38] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\u0001");
      astring[39] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb*");
      astring[40] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\u0003");
      astring[41] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb(");
      astring[42] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\r");
      astring[43] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb&");
      astring[44] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\u000f");
      astring[45] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb$");
      astring[46] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\t");
      astring[47] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb\"");
      astring[48] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\u000b");
      astring[49] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb ");
      astring[50] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\u0015");
      astring[51] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb>");
      astring[52] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\u0017");
      astring[53] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb<");
      astring[54] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\u0011");
      astring[55] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb:");
      astring[56] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\u0013");
      astring[57] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb8");
      astring[58] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\u001d");
      astring[59] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ac\nb6");
      astring[60] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a \u001b\u001f");
      astring[61] = "w";
      astring[62] = sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g.b'");
      astring[63] = sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\n\u000f#");
      spr_u2022_ = new sprvqz(astring);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public float spr_u2581__u253A_/* $VF was: spr▁┺ */(sprrjr sprrjr, sprckr sprckr, Shape shape, float f, boolean i) {
      float f1 = 0.0F;
      boolean flag;
      switch (sprczq.spr_u2031_[sprrjr.ordinal()]) {
         case 1:

            if (i) {
               flag = (boolean)i;
               shape.setWidth(f);
            } else {
               f1 = shape.getWidth();
               flag = (boolean)i;
            }
            break;
         case 2:
            if (i) {
               shape.setHeight(f);
               flag = (boolean)i;
            } else {
               f1 = shape.getHeight();
               flag = (boolean)i;
            }
            break;
         case 3:
            if (i) {
               sprckr.spr_u215A__u253E_/* $VF was: spr⅚┾ */(f);
               flag = (boolean)i;
            } else {
               f1 = sprckr.spr_u25A1__u253F_/* $VF was: spr□┿ */();
               flag = (boolean)i;
            }
            break;
         case 4:
         default:
            flag = (boolean)i;
      }

      if (flag) {
         return 0.0F;
      }

      switch (sprczq.spr_u201D_[this.spr_u00B6_.ordinal()]) {
         case 1:

            if (this.spr_u2026_ != 0.0F) {
               f1 = this.spr_u2026_;
            }
         default:
            float f2;
            return f2 = f1 * this.spr_u00AE_;
      }
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      this.spr_u00AE_ = sprhfr.spr_u258E__u253A_/* $VF was: spr▎┺ */("fact", "", 1.0F);
      this.spr_u2019_ = sprtmr.spr_u21C6__u253F_/* $VF was: spr⇆┿ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2020_, "for", "", sprtmr.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()));
      this.spr_u2031_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("forName", "", "");
      this.spr_u00B6_ = sprhnr.spr_u251F__u2541_/* $VF was: spr┟╁ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2018_, "op", "", sprhnr.spr_u2026_.spr_u2540_/* $VF was: spr╀ */()));
      this.spr_u2046_ = sprjkr.spr_u2524__u253F_/* $VF was: spr┤┿ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u00A9_, "ptType", "", sprjkr.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()));
      this.spr_u2021_ = sprtmr.spr_u21C6__u253F_/* $VF was: spr⇆┿ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2020_, "refFor", "", sprtmr.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()));
      this.spr_u2122_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("refForName", "", "");
      this.spr_u201C_ = sprjkr.spr_u2524__u253F_/* $VF was: spr┤┿ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u00A9_, "refPtType", "", sprjkr.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()));
      this.spr_u203C_ = sprrjr.spr_u222D__u2541_/* $VF was: spr∭╁ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2022_, "refType", "", -1));
      this.spr_u201D_ = sprrjr.spr_u222D__u2541_/* $VF was: spr∭╁ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2022_, "type", "", -1));
      String a = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("val", "", "0").toLowerCase();
      if (sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001q\u0001").equals(a)) {
         this.spr_u2026_ = Float.NaN;
      } else if (sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0007#").equals(a)) {
         this.spr_u2026_ = Float.POSITIVE_INFINITY;
      } else {
         this.spr_u2026_ = (float)spruwga.spr_u2120__u2530_/* $VF was: spr℠┰ */(a);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprwvn spr_u2153__u253A_/* $VF was: spr⅓┺ */(sprtmr sprtmr, String s, sprjkr sprjkr, sprrjr sprrjr, sprckr sprckr, sprwgr sprwgr) {
      sprwvn sprwvn = new sprwvn();
      switch (sprczq.spr_u203C_[sprtmr.ordinal()]) {
         case 1:

            for (Object __recoveredObject242 : sprckr.getChildNodes()) { sprckr sprckrx = (sprckr)__recoveredObject242;
               sprair sprair = null;
               Iterator a;
               Iterator iterator3 = a = sprckrx.spr_u2018_.iterator();

               while (iterator3.hasNext()) {
                  sprair ax;
                  if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((ax = (sprair)a.next()).spr_u201D_.spr_u00AE_, s) && !"".equals(s)) {
                     iterator3 = a;
                  } else if (sprjkr != sprjkr.spr_u2018_ && sprwgr.spr_u2581__u253F_/* $VF was: spr▁┿ */(ax.spr_u201D_.spr_u2013_, sprjkr, sprwgr.spr_u2046_) != null) {
                     iterator3 = a;
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, ax);
                  } else {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, ax);
                     iterator3 = a;
                  }
               }
            }
            break;
         default:
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprckr.spr_u2018_.get(0));
      }

      sprwvn sprwvn__local265_14 = new sprwvn();
      Iterator iterator1;
      Iterator iterator2 = iterator1 = sprwvn__local265_14.iterator();

      while (iterator2.hasNext()) {
         sprair sprair = (sprair)iterator1.next();
         Shape shape = this.spr_u322B__u20E1__u253A_/* $VF was: spr㈫⃡┺ */(sprwgr, sprair);
         iterator2 = iterator1;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn__local265_14, shape);
      }

      return sprwvn__local265_14;
   }

   public Shape spr_u322B__u20E1__u253A_/* $VF was: spr㈫⃡┺ */(sprwgr sprwgr, sprair sprair) {
      Iterator iterator = sprwgr.spr_u2046_.iterator();

      label36:
      while (true) {
         for (Iterator iterator2 = iterator; iterator2.hasNext(); iterator2 = iterator) {
            sprair sprairx;
            if ((sprairx = (sprair)iterator.next()).spr_u00A9_ != sprclr.spr_u203C_) {
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprairx.spr_u2019_, sprair.spr_u201D_.spr_u2013_)) {
                  Iterator iterator1 = sprwgr.spr_u252B__u253F_/* $VF was: spr┫┿ */(sprairx).spr_u00AC__u00AE_/* $VF was: spr¬® */().iterator();

                  while (iterator1.hasNext()) {
                     spremr ax;
                     if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((ax = (spremr)iterator1.next()).spr_u2019_.spr_u00AE_, sprair.spr_u201D_.spr_u00AE_)) {
                        return ax;
                     }
                  }
               }
               continue label36;
            }
         }

         return sprwgr;
      }
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) {
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2022_, "type", "", this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2020_, "for", "", this.spr_u2019_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("forName", "", this.spr_u2031_, "");
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2022_, "refType", "", this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2020_, "refFor", "", this.spr_u2021_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("refForName", "", this.spr_u2122_, "");
      sprhfr.spr_u2156__u253A_/* $VF was: spr⅖┺ */("fact", "", this.spr_u00AE_, 1.0F);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2018_, "op", "", this.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */(), sprhnr.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u00A9_, "ptType", "", this.spr_u2046_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u00A9_, "refPtType", "", this.spr_u201C_.spr_u2540_/* $VF was: spr╀ */(), -1);
      if (Float.isNaN(this.spr_u2026_)) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("val", "NaN");
      } else if (sprpaia.spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(this.spr_u00AE_)) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("val", sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("&^)"));
      } else {
         sprhfr.spr_u2156__u253A_/* $VF was: spr⅖┺ */("val", "", this.spr_u2026_, 0.0F);
      }
   }
}
