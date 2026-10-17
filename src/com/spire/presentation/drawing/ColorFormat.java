package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.KnownColors;
import com.spire.presentation.PortionEx;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.PptObject;
import com.spire.presentation.SystemColorType;
import com.spire.presentation.TextParagraphProperties;
import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.packages.spradr;
import com.spire.presentation.packages.spraqaa;
import com.spire.presentation.packages.sprawr;
import com.spire.presentation.packages.sprefa;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgfr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.spricr;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprkyq;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.spronca;
import com.spire.presentation.packages.sproyaa;
import com.spire.presentation.packages.sproyia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.spruer;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvqz;
import com.spire.presentation.packages.sprydr;
import java.awt.Color;
import java.lang.reflect.InvocationTargetException;

public class ColorFormat extends PptObject implements sprefa {
   public float spr_u203B_;
   public static String[] spr_u00A7_;
   private static final sprusca spr_u2046_;
   private ISlideComponent spr_u2122_;
   private spricr spr_u2021_;
   private static sprvqz spr_u2022_;
   private sprgfr spr_u00AE_;
   public static String[] spr_u00A9_;
   private static sprodr[] spr_u2019_;
   public static sprvqz spr_u00B6_;
   public float spr_u201C_;
   public int spr_u2018_;
   private static sprodr[] spr_u2020_;
   private static sprvqz spr_u2026_;
   private sprawr spr_u203C_ = new sprawr();
   public static sprvqz spr_u201D_;
   public float spr_u2031_;

   public sprodr spr_u2554__u2547_/* $VF was: spr╔╇ */() {
      sprodr a = this.spr_u2556__u2547_/* $VF was: spr╖╇ */();
      this.spr_u2021_.spr_u257D__u253B_/* $VF was: spr╽┻ */(a);
      return a;
   }

   public ColorFormat() {
      this.spr_u2021_ = new spricr();
   }

   public ColorFormat(ISlideComponent islidecomponent, SchemeColor schemecolor) throws Exception {
      this(islidecomponent);
      this.setSchemeColor(schemecolor);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2592__u2547_/* $VF was: spr▒╇ */(ColorType colortype) throws Exception {
      ColorFormat colorformat1;
      switch (spruer.spr_u2031_[colortype.ordinal()]) {
         case 1:
            colorformat1 = this;


            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u201C_);
            break;
         case 2:
            colorformat1 = this;
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u00A9_);
            break;
         case 3:
            colorformat1 = this;
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u2020_);
            break;
         case 4:
            colorformat1 = this;
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
            break;
         case 5:
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u2018_);
         default:
            colorformat1 = this;
      }

      colorformat1.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   private void spr_u2546__u253F_/* $VF was: spr╆┿ */() {
   }

   public float spr_u2507__u2557_/* $VF was: spr┇╗ */() throws Exception {
      return this.spr_u00AE_ == sprgfr.spr_u2019_ ? this.spr_u201C_ : this.spr_u2556__u2547_/* $VF was: spr╖╇ */().spr_u203C_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u251A__u2557_/* $VF was: spr┚╗ */(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx = sprhfr;
      switch (spr_u2046_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         case 0: {

            this.spr_u00AE_ = sprgfr.spr_u203C_;
            long a;
            this.spr_u201C_ = (byte)(((a = sprhfrx.spr_u2579__u253B_/* $VF was: spr╹┻ */("val", "", 0L)) & 4294967295L) >> 16) & 0xFF;
            this.spr_u2031_ = (byte)((a & 4294967295L) >> 8 & 255L) & 0xFF;
            this.spr_u203B_ = (byte)(a & 4294967295L & 255L) & 0xFF;
            sprhfrx = sprhfrx;
            break;
         }
         case 1: {
            this.spr_u00AE_ = sprgfr.spr_u2019_;
            this.spr_u201C_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("r", "", 0.0F) / 100.0F;
            this.spr_u2031_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("g", "", 0.0F) / 100.0F;
            this.spr_u203B_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("b", "", 0.0F) / 100.0F;
            float[] afloat3 = new float[1];
            boolean flag = true;
            afloat3[0] = this.spr_u201C_;
            float[] afloat2 = afloat3;
            afloat3 = new float[1];
            flag = true;
            afloat3[0] = this.spr_u2031_;
            float[] afloat = afloat3;
            afloat3 = new float[1];
            flag = true;
            afloat3[0] = this.spr_u203B_;
            float[] a = afloat3;
            spradr.spr_u21C7__u253B_/* $VF was: spr⇇┻ */(afloat2, afloat, a);
            this.spr_u201C_ = afloat2[0];
            this.spr_u2031_ = afloat[0];
            this.spr_u203B_ = a[0];
            sprhfrx = sprhfrx;
            break;
         }
         case 2:
            this.spr_u00AE_ = sprgfr.spr_u201C_;
            this.spr_u201C_ = sprhfrx.spr_u25A4__u253A_/* $VF was: spr▤┺ */("hue", "", 0.0F);
            this.spr_u201C_ %= 360.0F;
            if (this.spr_u201C_ < 0.0F) {
               this.spr_u201C_ += 360.0F;
            }

            this.spr_u2031_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("sat", "", 0.0F) / 100.0F;
            this.spr_u203B_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("lum", "", 0.0F) / 100.0F;
            sprhfrx = sprhfrx;
            break;
         case 3: {
            this.spr_u00AE_ = sprgfr.spr_u2026_;
            this.spr_u2018_ = sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2022_, "val", "", 0);
            int a;
            if ((a = (int)(sprhfrx.spr_u2579__u253B_/* $VF was: spr╹┻ */("lastClr", "", -1L) & 4294967295L)) >= 0) {
               sprhfrx = sprhfrx;
               this.spr_u2018_ |= a << 8 | 128;
            } else {
               sprhfrx = sprhfrx;
            }
            break;
         }
         case 4:
            this.spr_u00AE_ = sprgfr.spr_u00A9_;
            this.spr_u2018_ = sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2026_, "val", "", 0);
            sprhfrx = sprhfrx;
            break;
         case 5:
            this.spr_u00AE_ = sprgfr.spr_u2020_;
            this.spr_u2018_ = sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "val", "", 0);
            sprhfrx = sprhfrx;
            break;
         default:
            return;
      }

      sprhfr[] asprhfr = sprhfrx.spr_u2504__u253B_/* $VF was: spr┄┻ */(spr_u00A7_, s);
      int l = 0;
      this.spr_u2021_.spr_u222D_/* $VF was: spr∭ */();

      for (int a = 0; l < asprhfr.length; l = a) {
         Object object = spr_u00B6_.spr_u251A_/* $VF was: spr┚ */(asprhfr[a].spr_u25A7__u253B_/* $VF was: spr▧┻ */());
         sprydr sprydr = null;
         if (object != null) {
            sprydr = sprydr.spr_u2584__u2539_/* $VF was: spr▄┹ */(Integer.parseInt(object.toString()));
         }

         float f;
         ColorFormat colorformat1;
         switch (spruer.spr_u203C_[sprydr.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:

               f = 0.0F;
               colorformat1 = this;
               break;
            case 6:
            case 7:
               f = asprhfr[a].spr_u25A4__u253A_/* $VF was: spr▤┺ */("val", "", 0.0F);
               colorformat1 = this;
               break;
            default:
               f = asprhfr[a].spr_u2511__u253B_/* $VF was: spr┑┻ */("val", "", 100.0F) / 100.0F;
               colorformat1 = this;
         }

         a++;
         colorformat1.spr_u2021_.spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr, f);
      }
   }

   public void setKnownColor(KnownColors knowncolors) throws Exception {
      if (knowncolors == KnownColors.NONE) {
         if (this.spr_u00AE_ == sprgfr.spr_u00A9_) {
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
         } else {
            this.spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
         }
      } else {
         if (this.spr_u00AE_ != sprgfr.spr_u00A9_) {
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u00A9_);
         }

         this.spr_u2018_ = knowncolors.getValue();
      }
   }

   static {
      String[] astring4 = new String[6];
      boolean flag = true;
      astring4[0] = "srgbClr";
      astring4[1] = "scrgbClr";
      astring4[2] = "hslClr";
      astring4[3] = "schemeClr";
      astring4[4] = "sysClr";
      astring4[5] = "prstClr";
      spr_u00A9_ = astring4;
      sprodr[] asprodr = new sprodr[30];
      flag = true;
      boolean flag2 = false;
      asprodr[0] = new sprodr(sproyia.spr_u2512__u232D__uFEFF__u2014_/* $VF was: spr┒⌭﻿— */());
      asprodr[1] = new sprodr(sproyia.spr_u3028__u232D__uFEFF__u2014_/* $VF was: spr〨⌭﻿— */());
      asprodr[2] = new sprodr(sproyia.spr_u322F__u20E0__u232C__uFEFF__u2014_/* $VF was: spr㈯⃠⌬﻿— */());
      asprodr[3] = new sprodr(sproyia.spr_u215F__u232D__uFEFF__u2014_/* $VF was: spr⅟⌭﻿— */());
      asprodr[4] = new sprodr(sproyia.spr_u2504__u232D__uFEFF__u2014_/* $VF was: spr┄⌭﻿— */());
      asprodr[5] = new sprodr(sproyia.spr_u322B__u20E1__u232C__uFEFF__u2014_/* $VF was: spr㈫⃡⌬﻿— */());
      asprodr[6] = new sprodr(sproyia.spr_u233A__u232D__uFEFF__u2014_/* $VF was: spr⌺⌭﻿— */());
      asprodr[7] = new sprodr(sproyia.spr_u246B__u232D__uFEFF__u2014_/* $VF was: spr⑫⌭﻿— */());
      asprodr[8] = new sprodr(sproyia.spr_u257D__u232D__uFEFF__u2014_/* $VF was: spr╽⌭﻿— */());
      asprodr[9] = new sprodr(sproyia.spr_u2046__u232D__uFEFF__u2014_/* $VF was: spr⁆⌭﻿— */());
      asprodr[10] = new sprodr(sproyia.spr_u21C6__u232D__uFEFF__u2014_/* $VF was: spr⇆⌭﻿— */());
      asprodr[11] = new sprodr(sproyia.spr_u2553__u232D__uFEFF__u2014_/* $VF was: spr╓⌭﻿— */());
      asprodr[12] = new sprodr(sproyia.spr_u322B__u20E1__u232D__uFEFF__u2014_/* $VF was: spr㈫⃡⌭﻿— */());
      asprodr[13] = new sprodr(sproyia.spr_u2503__u257A_/* $VF was: spr┃╺ */());
      asprodr[14] = new sprodr(sproyia.spr_u257F__u232D__uFEFF__u2014_/* $VF was: spr╿⌭﻿— */());
      asprodr[15] = new sprodr(sproyia.spr_u215C__u2594_/* $VF was: spr⅜▔ */());
      asprodr[16] = new sprodr(sproyia.spr_u2517__u232D__uFEFF__u2014_/* $VF was: spr┗⌭﻿— */());
      asprodr[17] = new sprodr(sproyia.spr_u203C__u232E__uFEFF__u2014_/* $VF was: spr‼⌮﻿— */());
      asprodr[18] = new sprodr(sproyia.spr_u2031__u232D__uFEFF__u2014_/* $VF was: spr‱⌭﻿— */());
      asprodr[19] = new sprodr(sproyia.spr_u2042__u232E__uFEFF__u2014_/* $VF was: spr⁂⌮﻿— */());
      asprodr[20] = new sprodr(sproyia.spr_u2520__u232D__uFEFF__u2014_/* $VF was: spr┠⌭﻿— */());
      asprodr[21] = new sprodr(sproyia.spr_u2517__u232D__uFEFF__u2014_/* $VF was: spr┗⌭﻿— */());
      asprodr[22] = new sprodr(sproyia.spr_u2520__u232D__uFEFF__u2014_/* $VF was: spr┠⌭﻿— */());
      asprodr[23] = new sprodr(sproyia.spr_u2579__u232D__uFEFF__u2014_/* $VF was: spr╹⌭﻿— */());
      asprodr[24] = new sprodr(sproyia.spr_u2154__uFE3B_/* $VF was: spr⅔︻ */());
      asprodr[25] = new sprodr(sproyia.spr_u2447__u232D__uFEFF__u2014_/* $VF was: spr⑇⌭﻿— */());
      asprodr[26] = new sprodr(sproyia.spr_u322F__u20E0__u232C__uFEFF__u2014_/* $VF was: spr㈯⃠⌬﻿— */());
      asprodr[27] = new sprodr(sproyia.spr_u215F__u232D__uFEFF__u2014_/* $VF was: spr⅟⌭﻿— */());
      asprodr[28] = new sprodr(sproyia.spr_u2503__u257A_/* $VF was: spr┃╺ */());
      asprodr[29] = new sprodr(sproyia.spr_u2504__u232D__uFEFF__u2014_/* $VF was: spr┄⌭﻿— */());
      spr_u2020_ = asprodr;
      sprodr[] asprodr1 = new sprodr[140];
      flag = true;
      asprodr1[0] = new sprodr(sprmqja.spr_u2586__u233A__uFEFF__u2014_/* $VF was: spr▆⌺﻿— */());
      asprodr1[1] = new sprodr(sprmqja.spr_u2542__u2339__uFEFF__u2014_/* $VF was: spr╂⌹﻿— */());
      asprodr1[2] = new sprodr(sprmqja.spr_u00A9__u233A__uFEFF__u2014_/* $VF was: spr©⌺﻿— */());
      asprodr1[3] = new sprodr(sprmqja.spr_u2544__u233A__uFEFF__u2014_/* $VF was: spr╄⌺﻿— */());
      asprodr1[4] = new sprodr(sprmqja.spr_u258C__u233A__uFEFF__u2014_/* $VF was: spr▌⌺﻿— */());
      asprodr1[5] = new sprodr(sprmqja.spr_u322F__u20E0__u2339__uFEFF__u2014_/* $VF was: spr㈯⃠⌹﻿— */());
      asprodr1[6] = new sprodr(sprmqja.spr_u246B__u233A__uFEFF__u2014_/* $VF was: spr⑫⌺﻿— */());
      asprodr1[7] = new sprodr(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
      asprodr1[8] = new sprodr(sprmqja.spr_u2158__u2339__uFEFF__u2014_/* $VF was: spr⅘⌹﻿— */());
      asprodr1[9] = new sprodr(sprmqja.spr_u2519__u2547_/* $VF was: spr┙╇ */());
      asprodr1[10] = new sprodr(sprmqja.spr_u2544__u2339__uFEFF__u2014_/* $VF was: spr╄⌹﻿— */());
      asprodr1[11] = new sprodr(sprmqja.spr_u2327__u233A__uFEFF__u2014_/* $VF was: spr⌧⌺﻿— */());
      asprodr1[12] = new sprodr(sprmqja.spr_u2120__u2339__uFEFF__u2014_/* $VF was: spr℠⌹﻿— */());
      asprodr1[13] = new sprodr(sprmqja.spr_u3181__u233A__uFEFF__u2014_/* $VF was: sprㆁ⌺﻿— */());
      asprodr1[14] = new sprodr(sprmqja.spr_u2525__u233A__uFEFF__u2014_/* $VF was: spr┥⌺﻿— */());
      asprodr1[15] = new sprodr(sprmqja.spr_u2157__u233A__uFEFF__u2014_/* $VF was: spr⅗⌺﻿— */());
      asprodr1[16] = new sprodr(sprmqja.spr_u244A__u233A__uFEFF__u2014_/* $VF was: spr⑊⌺﻿— */());
      asprodr1[17] = new sprodr(sprmqja.spr_u203C__u233A__uFEFF__u2014_/* $VF was: spr‼⌺﻿— */());
      asprodr1[18] = new sprodr(sprmqja.spr_u222B__u233A__uFEFF__u2014_/* $VF was: spr∫⌺﻿— */());
      asprodr1[19] = new sprodr(sprmqja.spr_u2589__u233A__uFEFF__u2014_/* $VF was: spr▉⌺﻿— */());
      asprodr1[20] = new sprodr(sprmqja.spr_u2526__u25A0_/* $VF was: spr┦■ */());
      asprodr1[21] = new sprodr(sprmqja.spr_u2538__u25A1_/* $VF was: spr┸□ */());
      asprodr1[22] = new sprodr(sprmqja.spr_u2154__u25A0_/* $VF was: spr⅔■ */());
      asprodr1[23] = new sprodr(sprmqja.spr_u232E__u233A__uFEFF__u2014_/* $VF was: spr⌮⌺﻿— */());
      asprodr1[24] = new sprodr(sprmqja.spr_u2018__u25A1_/* $VF was: spr‘□ */());
      asprodr1[25] = new sprodr(sprmqja.spr_u2587__u25A1_/* $VF was: spr▇□ */());
      asprodr1[26] = new sprodr(sprmqja.spr_u21A1__u233A__uFEFF__u2014_/* $VF was: spr↡⌺﻿— */());
      asprodr1[27] = new sprodr(sprmqja.spr_u2547__u25A1_/* $VF was: spr╇□ */());
      asprodr1[28] = new sprodr(sprmqja.spr_u2547__u2339__uFEFF__u2014_/* $VF was: spr╇⌹﻿— */());
      asprodr1[29] = new sprodr(sprmqja.spr_u2542__u233A__uFEFF__u2014_/* $VF was: spr╂⌺﻿— */());
      asprodr1[30] = new sprodr(sprmqja.spr_u2531__u233A__uFEFF__u2014_/* $VF was: spr┱⌺﻿— */());
      asprodr1[31] = new sprodr(sprmqja.spr_u2525__u25A1_/* $VF was: spr┥□ */());
      asprodr1[32] = new sprodr(sprmqja.spr_u250B__u233A__uFEFF__u2014_/* $VF was: spr┋⌺﻿— */());
      asprodr1[33] = new sprodr(sprmqja.spr_u00AE__u233A__uFEFF__u2014_/* $VF was: spr®⌺﻿— */());
      asprodr1[34] = new sprodr(sprmqja.spr_u2521__u233A__uFEFF__u2014_/* $VF was: spr┡⌺﻿— */());
      asprodr1[35] = new sprodr(sprmqja.spr_u2515__u233A__uFEFF__u2014_/* $VF was: spr┕⌺﻿— */());
      asprodr1[36] = new sprodr(sprmqja.spr_u257F__u2339__uFEFF__u2014_/* $VF was: spr╿⌹﻿— */());
      asprodr1[37] = new sprodr(sprmqja.spr_u253A__u233A__uFEFF__u2014_/* $VF was: spr┺⌺﻿— */());
      asprodr1[38] = new sprodr(sprmqja.spr_u251E__u233A__uFEFF__u2014_/* $VF was: spr┞⌺﻿— */());
      asprodr1[39] = new sprodr(sprmqja.spr_u2328__u233A__uFEFF__u2014_/* $VF was: spr⌨⌺﻿— */());
      asprodr1[40] = new sprodr(sprmqja.spr_u233B__u233A__uFEFF__u2014_/* $VF was: spr⌻⌺﻿— */());
      asprodr1[41] = new sprodr(sprmqja.spr_u250C__u233A__uFEFF__u2014_/* $VF was: spr┌⌺﻿— */());
      asprodr1[42] = new sprodr(sprmqja.spr_u215B__u2339__uFEFF__u2014_/* $VF was: spr⅛⌹﻿— */());
      asprodr1[43] = new sprodr(sprmqja.spr_u2021__u233A__uFEFF__u2014_/* $VF was: spr‡⌺﻿— */());
      asprodr1[44] = new sprodr(sprmqja.spr_u250E__u233A__uFEFF__u2014_/* $VF was: spr┎⌺﻿— */());
      asprodr1[45] = new sprodr(sprmqja.spr_u2502__u233A__uFEFF__u2014_/* $VF was: spr│⌺﻿— */());
      asprodr1[46] = new sprodr(sprmqja.spr_u00AC__u233A__uFEFF__u2014_/* $VF was: spr¬⌺﻿— */());
      asprodr1[47] = new sprodr(sprmqja.spr_u251A__u233A__uFEFF__u2014_/* $VF was: spr┚⌺﻿— */());
      asprodr1[48] = new sprodr(sprmqja.spr_u251B__u233A__uFEFF__u2014_/* $VF was: spr┛⌺﻿— */());
      asprodr1[49] = new sprodr(sprmqja.spr_u25A0__u233A__uFEFF__u2014_/* $VF was: spr■⌺﻿— */());
      asprodr1[50] = new sprodr(sprmqja.spr_uFEFF__u2014__u2013__uFEFF__u2014_/* $VF was: spr﻿—–﻿— */());
      asprodr1[51] = new sprodr(sprmqja.spr_u2536__u2557_/* $VF was: spr┶╗ */());
      asprodr1[52] = new sprodr(sprmqja.spr_u257F__u233A__uFEFF__u2014_/* $VF was: spr╿⌺﻿— */());
      asprodr1[53] = new sprodr(sprmqja.spr_u2533__u233A__uFEFF__u2014_/* $VF was: spr┳⌺﻿— */());
      asprodr1[54] = new sprodr(sprmqja.spr_u2042__u233A__uFEFF__u2014_/* $VF was: spr⁂⌺﻿— */());
      asprodr1[55] = new sprodr(sprmqja.spr_u257B__u2339__uFEFF__u2014_/* $VF was: spr╻⌹﻿— */());
      asprodr1[56] = new sprodr(sprmqja.spr_u2554__u233A__uFEFF__u2014_/* $VF was: spr╔⌺﻿— */());
      asprodr1[57] = new sprodr(sprmqja.spr_u257B__u233A__uFEFF__u2014_/* $VF was: spr╻⌺﻿— */());
      asprodr1[58] = new sprodr(sprmqja.spr_u2546__u233A__uFEFF__u2014_/* $VF was: spr╆⌺﻿— */());
      asprodr1[59] = new sprodr(sprmqja.spr_u2444__u233A__uFEFF__u2014_/* $VF was: spr⑄⌺﻿— */());
      asprodr1[60] = new sprodr(sprmqja.spr_u232D__u233A__uFEFF__u2014_/* $VF was: spr⌭⌺﻿— */());
      asprodr1[61] = new sprodr(sprmqja.spr_u215D__u2339__uFEFF__u2014_/* $VF was: spr⅝⌹﻿— */());
      asprodr1[62] = new sprodr(sprmqja.spr_u21C6__u233A__uFEFF__u2014_/* $VF was: spr⇆⌺﻿— */());
      asprodr1[63] = new sprodr(sprmqja.spr_u25A7__u233A__uFEFF__u2014_/* $VF was: spr▧⌺﻿— */());
      asprodr1[64] = new sprodr(sprmqja.spr_u253C__u233A__uFEFF__u2014_/* $VF was: spr┼⌺﻿— */());
      asprodr1[65] = new sprodr(sprmqja.spr_u2529__u233A__uFEFF__u2014_/* $VF was: spr┩⌺﻿— */());
      asprodr1[66] = new sprodr(sprmqja.spr_u322C__u20DD__u2339__uFEFF__u2014_/* $VF was: spr㈬⃝⌹﻿— */());
      asprodr1[67] = new sprodr(sprmqja.spr_u251C__u25A0_/* $VF was: spr├■ */());
      asprodr1[68] = new sprodr(sprmqja.spr_u2519__u233A__uFEFF__u2014_/* $VF was: spr┙⌺﻿— */());
      asprodr1[69] = new sprodr(sprmqja.spr_u258A__u233A__uFEFF__u2014_/* $VF was: spr▊⌺﻿— */());
      asprodr1[70] = new sprodr(sprmqja.spr_u2550__u2339__uFEFF__u2014_/* $VF was: spr═⌹﻿— */());
      asprodr1[71] = new sprodr(sprmqja.spr_u2541__u2339__uFEFF__u2014_/* $VF was: spr╁⌹﻿— */());
      asprodr1[72] = new sprodr(sprmqja.spr_u25A9__u2339__uFEFF__u2014_/* $VF was: spr▩⌹﻿— */());
      asprodr1[73] = new sprodr(sprmqja.spr_u257A__u233A__uFEFF__u2014_/* $VF was: spr╺⌺﻿— */());
      asprodr1[74] = new sprodr(sprmqja.spr_u2588__u2339__uFEFF__u2014_/* $VF was: spr█⌹﻿— */());
      asprodr1[75] = new sprodr(sprmqja.spr_u251C__u233A__uFEFF__u2014_/* $VF was: spr├⌺﻿— */());
      asprodr1[76] = new sprodr(sprmqja.spr_u2504__u233A__uFEFF__u2014_/* $VF was: spr┄⌺﻿— */());
      asprodr1[77] = new sprodr(sprmqja.spr_u257A__u2339__uFEFF__u2014_/* $VF was: spr╺⌹﻿— */());
      asprodr1[78] = new sprodr(sprmqja.spr_u2023__u233A__uFEFF__u2014_/* $VF was: spr‣⌺﻿— */());
      asprodr1[79] = new sprodr(sprmqja.spr_u3004__u25A0_/* $VF was: spr〄■ */());
      asprodr1[80] = new sprodr(sprmqja.spr_u222D__u233A__uFEFF__u2014_/* $VF was: spr∭⌺﻿— */());
      asprodr1[81] = new sprodr(sprmqja.spr_u2523__u233A__uFEFF__u2014_/* $VF was: spr┣⌺﻿— */());
      asprodr1[82] = new sprodr(sprmqja.spr_u21C7__u233A__uFEFF__u2014_/* $VF was: spr⇇⌺﻿— */());
      asprodr1[83] = new sprodr(sprmqja.spr_u25D0__u233A__uFEFF__u2014_/* $VF was: spr◐⌺﻿— */());
      asprodr1[84] = new sprodr(sprmqja.spr_u253F__u233A__uFEFF__u2014_/* $VF was: spr┿⌺﻿— */());
      asprodr1[85] = new sprodr(sprmqja.spr_u2527__u233A__uFEFF__u2014_/* $VF was: spr┧⌺﻿— */());
      asprodr1[86] = new sprodr(sprmqja.spr_u257C__u233A__uFEFF__u2014_/* $VF was: spr╼⌺﻿— */());
      asprodr1[87] = new sprodr(sprmqja.spr_uFE34__u233A__uFEFF__u2014_/* $VF was: spr︴⌺﻿— */());
      asprodr1[88] = new sprodr(sprmqja.spr_u2243__u233A__uFEFF__u2014_/* $VF was: spr≃⌺﻿— */());
      asprodr1[89] = new sprodr(sprmqja.spr_u2020__u233A__uFEFF__u2014_/* $VF was: spr†⌺﻿— */());
      asprodr1[90] = new sprodr(sprmqja.spr_uFE3B__u233A__uFEFF__u2014_/* $VF was: spr︻⌺﻿— */());
      asprodr1[91] = new sprodr(sprmqja.spr_u2154__u2339__uFEFF__u2014_/* $VF was: spr⅔⌹﻿— */());
      asprodr1[92] = new sprodr(sprmqja.spr_u322B__u20E1__u233A__uFEFF__u2014_/* $VF was: spr㈫⃡⌺﻿— */());
      asprodr1[93] = new sprodr(sprmqja.spr_u2543__u233A__uFEFF__u2014_/* $VF was: spr╃⌺﻿— */());
      asprodr1[94] = new sprodr(sprmqja.spr_u2585__u2339__uFEFF__u2014_/* $VF was: spr▅⌹﻿— */());
      asprodr1[95] = new sprodr(sprmqja.spr_u2522__u233A__uFEFF__u2014_/* $VF was: spr┢⌺﻿— */());
      asprodr1[96] = new sprodr(sprmqja.spr_u2514__u233A__uFEFF__u2014_/* $VF was: spr└⌺﻿— */());
      asprodr1[97] = new sprodr(sprmqja.spr_u252B__u233A__uFEFF__u2014_/* $VF was: spr┫⌺﻿— */());
      asprodr1[98] = new sprodr(sprmqja.spr_u2109__u2339__uFEFF__u2014_/* $VF was: spr℉⌹﻿— */());
      asprodr1[99] = new sprodr(sprmqja.spr_u25A4__u233A__uFEFF__u2014_/* $VF was: spr▤⌺﻿— */());
      asprodr1[100] = new sprodr(sprmqja.spr_u25CD__u2339__uFEFF__u2014_/* $VF was: spr◍⌹﻿— */());
      asprodr1[101] = new sprodr(sprmqja.spr_u232B__u233A__uFEFF__u2014_/* $VF was: spr⌫⌺﻿— */());
      asprodr1[102] = new sprodr(sprmqja.spr_u2580__u233A__uFEFF__u2014_/* $VF was: spr▀⌺﻿— */());
      asprodr1[103] = new sprodr(sprmqja.spr_u2022__u233A__uFEFF__u2014_/* $VF was: spr•⌺﻿— */());
      asprodr1[104] = new sprodr(sprmqja.spr_u2511__u233A__uFEFF__u2014_/* $VF was: spr┑⌺﻿— */());
      asprodr1[105] = new sprodr(sprmqja.spr_u253D__u233A__uFEFF__u2014_/* $VF was: spr┽⌺﻿— */());
      asprodr1[106] = new sprodr(sprmqja.spr_u258E__u2339__uFEFF__u2014_/* $VF was: spr▎⌹﻿— */());
      asprodr1[107] = new sprodr(sprmqja.spr_u2584__u2339__uFEFF__u2014_/* $VF was: spr▄⌹﻿— */());
      asprodr1[108] = new sprodr(sprmqja.spr_u2557__u233A__uFEFF__u2014_/* $VF was: spr╗⌺﻿— */());
      asprodr1[109] = new sprodr(sprmqja.spr_u2583__u2339__uFEFF__u2014_/* $VF was: spr▃⌹﻿— */());
      asprodr1[110] = new sprodr(sprmqja.spr_u2512__u233A__uFEFF__u2014_/* $VF was: spr┒⌺﻿— */());
      asprodr1[111] = new sprodr(sprmqja.spr_u2516__u233A__uFEFF__u2014_/* $VF was: spr┖⌺﻿— */());
      asprodr1[112] = new sprodr(sprmqja.spr_u2543__u2339__uFEFF__u2014_/* $VF was: spr╃⌹﻿— */());
      asprodr1[113] = new sprodr(sprmqja.spr_u2586__u2547_/* $VF was: spr▆╇ */());
      asprodr1[114] = new sprodr(sprmqja.spr_u258D__u233A__uFEFF__u2014_/* $VF was: spr▍⌺﻿— */());
      asprodr1[115] = new sprodr(sprmqja.spr_u2582__u233A__uFEFF__u2014_/* $VF was: spr▂⌺﻿— */());
      asprodr1[116] = new sprodr(sprmqja.spr_u258F__u2339__uFEFF__u2014_/* $VF was: spr▏⌹﻿— */());
      asprodr1[117] = new sprodr(sprmqja.spr_u2545__u233A__uFEFF__u2014_/* $VF was: spr╅⌺﻿— */());
      asprodr1[118] = new sprodr(sprmqja.spr_u00A7__u233A__uFEFF__u2014_/* $VF was: spr§⌺﻿— */());
      asprodr1[119] = new sprodr(sprmqja.spr_u2546__u2339__uFEFF__u2014_/* $VF was: spr╆⌹﻿— */());
      asprodr1[120] = new sprodr(sprmqja.spr_u25D1__u2339__uFEFF__u2014_/* $VF was: spr◑⌹﻿— */());
      asprodr1[121] = new sprodr(sprmqja.spr_u2590__u233A__uFEFF__u2014_/* $VF was: spr▐⌺﻿— */());
      asprodr1[122] = new sprodr(sprmqja.spr_u2503__u233A__uFEFF__u2014_/* $VF was: spr┃⌺﻿— */());
      asprodr1[123] = new sprodr(sprmqja.spr_u257D__u2339__uFEFF__u2014_/* $VF was: spr╽⌹﻿— */());
      asprodr1[124] = new sprodr(sprmqja.spr_u2156__u233A__uFEFF__u2014_/* $VF was: spr⅖⌺﻿— */());
      asprodr1[125] = new sprodr(sprmqja.spr_u3004__u2339__uFEFF__u2014_/* $VF was: spr〄⌹﻿— */());
      asprodr1[126] = new sprodr(sprmqja.spr_u2526__u233A__uFEFF__u2014_/* $VF was: spr┦⌺﻿— */());
      asprodr1[127] = new sprodr(sprmqja.spr_u2588__u233A__uFEFF__u2014_/* $VF was: spr█⌺﻿— */());
      asprodr1[128] = new sprodr(sprmqja.spr_u2540__u2339__uFEFF__u2014_/* $VF was: spr╀⌹﻿— */());
      asprodr1[129] = new sprodr(sprmqja.spr_u258F__u233A__uFEFF__u2014_/* $VF was: spr▏⌺﻿— */());
      asprodr1[130] = new sprodr(sprmqja.spr_u2553__u2339__uFEFF__u2014_/* $VF was: spr╓⌹﻿— */());
      asprodr1[131] = new sprodr(sprmqja.spr_u25CD__u233A__uFEFF__u2014_/* $VF was: spr◍⌺﻿— */());
      asprodr1[132] = new sprodr(sprmqja.spr_u2587__u233A__uFEFF__u2014_/* $VF was: spr▇⌺﻿— */());
      asprodr1[133] = new sprodr(sprmqja.spr_u2584__u233A__uFEFF__u2014_/* $VF was: spr▄⌺﻿— */());
      asprodr1[134] = new sprodr(sprmqja.spr_u201D__u233A__uFEFF__u2014_/* $VF was: spr”⌺﻿— */());
      asprodr1[135] = new sprodr(sprmqja.spr_u2501__u233A__uFEFF__u2014_/* $VF was: spr━⌺﻿— */());
      asprodr1[136] = new sprodr(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */());
      asprodr1[137] = new sprodr(sprmqja.spr_u257C__u2339__uFEFF__u2014_/* $VF was: spr╼⌹﻿— */());
      asprodr1[138] = new sprodr(sprmqja.spr_u2588__u25A0_/* $VF was: spr█■ */());
      asprodr1[139] = new sprodr(sprmqja.spr_u2157__u2339__uFEFF__u2014_/* $VF was: spr⅗⌹﻿— */());
      spr_u2019_ = asprodr1;
      String[] astring = new String[30];
      boolean flag1 = true;
      astring[0] = "scrollBar";
      astring[1] = "background";
      astring[2] = "activeCaption";
      astring[3] = "inactiveCaption";
      astring[4] = "menu";
      astring[5] = "window";
      astring[6] = "windowFrame";
      astring[7] = "menuText";
      astring[8] = "windowText";
      astring[9] = "captionText";
      astring[10] = "activeBorder";
      astring[11] = "inactiveBorder";
      astring[12] = "appWorkspace";
      astring[13] = "highlight";
      astring[14] = "highlightText";
      astring[15] = "btnFace";
      astring[16] = "btnShadow";
      astring[17] = "grayText";
      astring[18] = "btnText";
      astring[19] = "inactiveCaptionText";
      astring[20] = "btnHighlight";
      astring[21] = "3dDkShadow";
      astring[22] = "3dLight";
      astring[23] = "infoText";
      astring[24] = "infoBk";
      astring[25] = "hotLight";
      astring[26] = "gradientActiveCaption";
      astring[27] = "gradientInactiveCaption";
      astring[28] = "menuHighlight";
      astring[29] = "menuBar";
      spr_u2022_ = new sprvqz(astring);
      String[] astring1 = new String[140];
      flag1 = true;
      astring1[0] = "aliceBlue";
      astring1[1] = "antiqueWhite";
      astring1[2] = "aqua";
      astring1[3] = "aquamarine";
      astring1[4] = "azure";
      astring1[5] = "beige";
      astring1[6] = "bisque";
      astring1[7] = "black";
      astring1[8] = "blanchedAlmond";
      astring1[9] = "blue";
      astring1[10] = "blueViolet";
      astring1[11] = "brown";
      astring1[12] = "burlyWood";
      astring1[13] = "cadetBlue";
      astring1[14] = "chartreuse";
      astring1[15] = "chocolate";
      astring1[16] = "coral";
      astring1[17] = "cornflowerBlue";
      astring1[18] = "cornsilk";
      astring1[19] = "crimson";
      astring1[20] = "cyan";
      astring1[21] = "dkBlue";
      astring1[22] = "dkCyan";
      astring1[23] = "dkGoldenrod";
      astring1[24] = "dkGray";
      astring1[25] = "dkGreen";
      astring1[26] = "dkKhaki";
      astring1[27] = "dkMagenta";
      astring1[28] = "dkOliveGreen";
      astring1[29] = "dkOrange";
      astring1[30] = "dkOrchid";
      astring1[31] = "dkRed";
      astring1[32] = "dkSalmon";
      astring1[33] = "dkSeaGreen";
      astring1[34] = "dkSlateBlue";
      astring1[35] = "dkSlateGray";
      astring1[36] = "dkTurquoise";
      astring1[37] = "dkViolet";
      astring1[38] = "deepPink";
      astring1[39] = "deepSkyBlue";
      astring1[40] = "dimGray";
      astring1[41] = "dodgerBlue";
      astring1[42] = "firebrick";
      astring1[43] = "floralWhite";
      astring1[44] = "forestGreen";
      astring1[45] = "fuchsia";
      astring1[46] = "gainsboro";
      astring1[47] = "ghostWhite";
      astring1[48] = "gold";
      astring1[49] = "goldenrod";
      astring1[50] = "gray";
      astring1[51] = "green";
      astring1[52] = "greenYellow";
      astring1[53] = "honeydew";
      astring1[54] = "hotPink";
      astring1[55] = "indianRed";
      astring1[56] = "indigo";
      astring1[57] = "ivory";
      astring1[58] = "khaki";
      astring1[59] = "lavender";
      astring1[60] = "lavenderBlush";
      astring1[61] = "lawnGreen";
      astring1[62] = "lemonChiffon";
      astring1[63] = "ltBlue";
      astring1[64] = "ltCoral";
      astring1[65] = "ltCyan";
      astring1[66] = "ltGoldenrodYellow";
      astring1[67] = "ltGray";
      astring1[68] = "ltGreen";
      astring1[69] = "ltPink";
      astring1[70] = "ltSalmon";
      astring1[71] = "ltSeaGreen";
      astring1[72] = "ltSkyBlue";
      astring1[73] = "ltSlateGray";
      astring1[74] = "ltSteelBlue";
      astring1[75] = "ltYellow";
      astring1[76] = "lime";
      astring1[77] = "limeGreen";
      astring1[78] = "linen";
      astring1[79] = "magenta";
      astring1[80] = "maroon";
      astring1[81] = "medAquamarine";
      astring1[82] = "medBlue";
      astring1[83] = "medOrchid";
      astring1[84] = "medPurple";
      astring1[85] = "medSeaGreen";
      astring1[86] = "medSlateBlue";
      astring1[87] = "medSpringGreen";
      astring1[88] = "medTurquoise";
      astring1[89] = "medVioletRed";
      astring1[90] = "midnightBlue";
      astring1[91] = "mintCream";
      astring1[92] = "mistyRose";
      astring1[93] = "moccasin";
      astring1[94] = "navajoWhite";
      astring1[95] = "navy";
      astring1[96] = "oldLace";
      astring1[97] = "olive";
      astring1[98] = "oliveDrab";
      astring1[99] = "orange";
      astring1[100] = "orangeRed";
      astring1[101] = "orchid";
      astring1[102] = "paleGoldenrod";
      astring1[103] = "paleGreen";
      astring1[104] = "paleTurquoise";
      astring1[105] = "paleVioletRed";
      astring1[106] = "papayaWhip";
      astring1[107] = "peachPuff";
      astring1[108] = "peru";
      astring1[109] = "pink";
      astring1[110] = "plum";
      astring1[111] = "powderBlue";
      astring1[112] = "purple";
      astring1[113] = "red";
      astring1[114] = "rosyBrown";
      astring1[115] = "royalBlue";
      astring1[116] = "saddleBrown";
      astring1[117] = "salmon";
      astring1[118] = "sandyBrown";
      astring1[119] = "seaGreen";
      astring1[120] = "seaShell";
      astring1[121] = "sienna";
      astring1[122] = "silver";
      astring1[123] = "skyBlue";
      astring1[124] = "slateBlue";
      astring1[125] = "slateGray";
      astring1[126] = "snow";
      astring1[127] = "springGreen";
      astring1[128] = "steelBlue";
      astring1[129] = "tan";
      astring1[130] = "teal";
      astring1[131] = "thistle";
      astring1[132] = "tomato";
      astring1[133] = "turquoise";
      astring1[134] = "violet";
      astring1[135] = "wheat";
      astring1[136] = "white";
      astring1[137] = "whiteSmoke";
      astring1[138] = "yellow";
      astring1[139] = "yellowGreen";
      spr_u2026_ = new sprvqz(astring1);
      String[] astring2 = new String[17];
      flag1 = true;
      astring2[0] = "bg1";
      astring2[1] = "tx1";
      astring2[2] = "bg2";
      astring2[3] = "tx2";
      astring2[4] = "accent1";
      astring2[5] = "accent2";
      astring2[6] = "accent3";
      astring2[7] = "accent4";
      astring2[8] = "accent5";
      astring2[9] = "accent6";
      astring2[10] = "hlink";
      astring2[11] = "folHlink";
      astring2[12] = "phClr";
      astring2[13] = "dk1";
      astring2[14] = "lt1";
      astring2[15] = "dk2";
      astring2[16] = "lt2";
      spr_u201D_ = new sprvqz(astring2);
      astring4 = new String[28];
      flag = true;
      astring4[0] = "tint";
      astring4[1] = "shade";
      astring4[2] = "comp";
      astring4[3] = "inv";
      astring4[4] = "gray";
      astring4[5] = "alpha";
      astring4[6] = "alphaOff";
      astring4[7] = "alphaMod";
      astring4[8] = "hue";
      astring4[9] = "hueOff";
      astring4[10] = "hueMod";
      astring4[11] = "sat";
      astring4[12] = "satOff";
      astring4[13] = "satMod";
      astring4[14] = "lum";
      astring4[15] = "lumOff";
      astring4[16] = "lumMod";
      astring4[17] = "red";
      astring4[18] = "redOff";
      astring4[19] = "redMod";
      astring4[20] = "green";
      astring4[21] = "greenOff";
      astring4[22] = "greenMod";
      astring4[23] = "blue";
      astring4[24] = "blueOff";
      astring4[25] = "blueMod";
      astring4[26] = "gamma";
      astring4[27] = "invGamma";
      spr_u00A7_ = astring4;
      spr_u00B6_ = new sprvqz(spr_u00A7_);
      String[] astring3 = new String[6];
      flag1 = true;
      astring3[0] = "srgbClr";
      astring3[1] = "scrgbClr";
      astring3[2] = "hslClr";
      astring3[3] = "sysClr";
      astring3[4] = "prstClr";
      astring3[5] = "schemeClr";
      spr_u2046_ = new sprusca(astring3);
   }

   public sprgfr spr_u2522__u2547_/* $VF was: spr┢╇ */() {
      return this.spr_u00AE_;
   }

   public sprmqja spr_u2121__u2539_/* $VF was: spr℡┹ */() {
      return this.spr_u2528__u2547_/* $VF was: spr┨╇ */(null);
   }

   public void setHue(float f) throws Exception {
      if (this.spr_u00AE_ != sprgfr.spr_u201C_) {
         this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u201C_);
      }

      if ((f = f % 360.0F) < 0.0F) {
         f += 360.0F;
      }

      this.spr_u201C_ = f;
   }

   public void setB(byte i) throws Exception {
      if (this.spr_u00AE_ != sprgfr.spr_u203C_) {
         this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
      }

      this.spr_u203B_ = spr_u3027__u253A_/* $VF was: spr〧┺ */(i & 0xFF, 0.0F, 255.0F);
   }

   public void spr_u2447__u2547_/* $VF was: spr⑇╇ */(int i, int j, int k) throws Exception {
      this.spr_u2021_.spr_u222D_/* $VF was: spr∭ */();
      if (j < 255) {
         this.spr_u2021_.spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2022_, j / 255.0F);
      }

      int l = 0;
      if ((i & 0xFF000000) == -33554432) {
         l = 1;
      }

      if ((i & 4294967295L & 4261412864L) == 4261412864L) {
         i &= 16777215;
      }

      byte a;
      if (((a = (byte)((i & 4294967295L) >> 24)) & 255 & 27) != 0) {
         this.setSchemeColor(spronca.spr_u25A5__u2156_/* $VF was: spr▥⅖ */((a & 255 & 8) != 0 ? (int)(i & 4294967295L & 65535L) : a & 0xFF));
      } else if ((a & 255 & 4) != 0 && (i & 4294967295L & 16777208L) == 0L) {
         this.setSchemeColor(spronca.spr_u25A5__u2156_/* $VF was: spr▥⅖ */(a & 255));
      } else if ((i & 4294967295L) == 0L && j == 255 && k == 1 && l == 0) {
         this.setSchemeColor(spronca.spr_u25A5__u2156_/* $VF was: spr▥⅖ */(0));
      } else {
         this.spr_u25A9__u00A7_/* $VF was: spr▩§ */(spraqaa.spr_u2541__u25A5_/* $VF was: spr╁▥ */(j, i));
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ColorType getColorType() {
      ColorType colortype = ColorType.NONE;
      switch (spruer.spr_u201D_[this.spr_u2522__u2547_/* $VF was: spr┢╇ */().ordinal()]) {
         case 1:

            colortype = ColorType.RGB;
            return ColorType.RGB;
         case 3:
            colortype = ColorType.HSL;
            return ColorType.HSL;
         case 4:
            colortype = ColorType.SCHEME;
         case 2:
         default:
            return colortype;
         case 5:
            colortype = ColorType.KNOWN_COLOR;
            return ColorType.KNOWN_COLOR;
         case 6:
            colortype = ColorType.SCHEME;
            return ColorType.SCHEME;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setColorType(ColorType colortype) throws Exception {
      switch (spruer.spr_u2031_[colortype.ordinal()]) {
         case 1:

            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u201C_);
            return;
         case 2:
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u00A9_);
            return;
         case 3:
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u2020_);
            return;
         case 4:
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
            return;
         case 5:
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u2018_);
      }
   }

   public void setSaturation(float f) throws Exception {
      if (this.spr_u00AE_ != sprgfr.spr_u201C_) {
         this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u201C_);
      }

      this.spr_u2031_ = spr_u3027__u253A_/* $VF was: spr〧┺ */(f, 0.0F, 1.0F);
   }

      public void spr_u2476__u2557_(com.spire.presentation.packages.sprksaa arg0, com.spire.presentation.packages.sprksaa arg1, int arg2, int arg3, long arg4) throws java.lang.Exception {
      long recoveredValue0 = com.spire.presentation.packages.sproyaa.spr_u252E__u25A4_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprksaa)(arg1), (int)(arg3), (long)(65536L));
      long recoveredValue1 = (recoveredValue0 & 4294967295L);
      int recoveredValue2 = com.spire.presentation.packages.spraqaa.spr_u2444__u25A4_((long)(recoveredValue1));
      int recoveredValue3 = recoveredValue2;
      long recoveredValue4 = com.spire.presentation.packages.sproyaa.spr_u252E__u25A4_((com.spire.presentation.packages.sprksaa)(arg0), (com.spire.presentation.packages.sprksaa)(arg1), (int)(arg2), (long)(arg4));
      int recoveredValue5 = (int)(recoveredValue4);
      ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2447__u2547_((int)(recoveredValue5), (int)(recoveredValue3), (int)(0));
      return;
   }


   public float getHue() throws Exception {
      if (this.spr_u00AE_ == sprgfr.spr_u201C_) {
         return this.spr_u201C_;
      }

      sprodr a;
      sprodr sprodrx = a = this.spr_u2556__u2547_/* $VF was: spr╖╇ */();
      return spr_u2530__u2547_/* $VF was: spr┰╇ */(sprodrx.spr_u203C_, sprodrx.spr_u2026_, a.spr_u2031_);
   }

   @Override
   public int hashCode() {
      return 33795;
   }

   public void spr_u2247__u2557_/* $VF was: spr≇╗ */(sprksaa sprksaa, int i, int j, long k) throws Exception {
      this.spr_u2476__u2557_/* $VF was: spr⑶╗ */(sprksaa, null, i, j, k);
   }

   public sprmqja spr_u222D__u2557_/* $VF was: spr∭╗ */() throws Exception {
      sprodr a;
      return sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
         (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(spr_u3027__u253A_/* $VF was: spr〧┺ */((a = this.spr_u2556__u2547_/* $VF was: spr╖╇ */()).spr_u2020_ * 255.0F, 0.0F, 255.0F)),
         (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(spr_u3027__u253A_/* $VF was: spr〧┺ */(a.spr_u203C_ * 255.0F, 0.0F, 255.0F)),
         (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(spr_u3027__u253A_/* $VF was: spr〧┺ */(a.spr_u2026_ * 255.0F, 0.0F, 255.0F)),
         (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(spr_u3027__u253A_/* $VF was: spr〧┺ */(a.spr_u2031_ * 255.0F, 0.0F, 255.0F))
      );
   }

   public ColorFormat(ISlideComponent islidecomponent) throws Exception {
      this.spr_u2021_ = new spricr();
      this.spr_u2122_ = islidecomponent;
      this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u2018_);
   }

   public void setSchemeColor(SchemeColor schemecolor) throws Exception {
      if (schemecolor == SchemeColor.NONE && this.spr_u00AE_ == sprgfr.spr_u2020_) {
         this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
      } else {
         if (this.spr_u00AE_ != sprgfr.spr_u2020_) {
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u2020_);
         }

         this.spr_u2018_ = schemecolor.getValue();
      }
   }

   public void spr_u2440__u2557_/* $VF was: spr⑀╗ */(float f) throws Exception {
      if (this.spr_u00AE_ != sprgfr.spr_u2019_) {
         this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u2019_);
      }

      this.spr_u201C_ = spr_u3027__u253A_/* $VF was: spr〧┺ */(f, 0.0F, 1.0F);
   }

   public sprmqja spr_u258B__u2547_/* $VF was: spr▋╇ */(ActiveSlide activeslide, sprodr sprodr) {
      sprodr sprodrx = null;
      label19: {
         try {
            sprodrx = this.spr_u2121__u2547_/* $VF was: spr℡╇ */(activeslide, sprodr);
         } catch (Exception exception) {
            sprodrx = sprodrx;
            exception.printStackTrace();
            break label19;
         }

         sprodrx = sprodrx;
      }

      if (sprodrx == null) {
         return sprmqja.spr_u2031_;
      }

      this.spr_u2021_.spr_u257D__u253B_/* $VF was: spr╽┻ */(sprodrx);
      return sprodrx.spr_u224C__u00B6_/* $VF was: spr≌¶ */();
   }

   public void setColor(Color color) {
      this.spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(color));
   }

   public ColorFormat(ISlideComponent islidecomponent, ColorFormat colorformat1) throws Exception {
      this(islidecomponent);
      this.spr_u201C_ = colorformat1.spr_u201C_;
      this.spr_u2031_ = colorformat1.spr_u2031_;
      this.spr_u203B_ = colorformat1.spr_u203B_;
      this.spr_u00AE_ = colorformat1.spr_u00AE_;
      this.spr_u2018_ = colorformat1.spr_u2018_;
      this.spr_u2021_ = (spricr)colorformat1.spr_u2021_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }

   public float getTransparency() {
      int a;
      for (int j = a = 0; j < this.spr_u2021_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++a) {
         if (this.spr_u2021_.spr_u2534_/* $VF was: spr┴ */(a).spr_u00AC__u253C_/* $VF was: spr¬┼ */() == sprydr.spr_u2022_) {
            return (float)sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(1.0F - this.spr_u2021_.spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */(), 2);
         }
      }

      return 0.0F;
   }

   public void spr_u252F__u2557_/* $VF was: spr┯╗ */(float f, float f1, float f2) {
      this.spr_u201C_ = f;
      this.spr_u2031_ = f1;
      this.spr_u203B_ = f2;
   }

   public sprawr spr_u00A7__u253A_/* $VF was: spr§┺ */() {
      return this.spr_u203C_;
   }

   public void spr_u2527__u2547_/* $VF was: spr┧╇ */(sprmqja sprmqja, int i) throws Exception {
      this.spr_u2021_.spr_u222D_/* $VF was: spr∭ */();
      if (sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
         this.spr_u2021_.spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2022_, sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 255.0F);
      }

      if (i < 0) {
         this.spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
      } else {
         this.setSchemeColor(spronca.spr_u25A5__u2156_/* $VF was: spr▥⅖ */(i));
      }
   }

   public static sprodr spr_u258F__u2547_/* $VF was: spr▏╇ */(float f, float f1, float f2) {
      return sprodr.spr_u25A5__u253B_/* $VF was: spr▥┻ */(f, f1, f2);
   }

   public void setSystemColor(SystemColorType systemcolortype) throws Exception {
      if (systemcolortype == SystemColorType.NONE && this.spr_u00AE_ == sprgfr.spr_u2026_) {
         this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
      } else {
         if (this.spr_u00AE_ != sprgfr.spr_u2026_) {
            this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u2026_);
            this.spr_u2018_ = systemcolortype.getValue();
         }
      }
   }

   public sprhfr spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfr sprhfr, String s, boolean i) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      return this.spr_u21C7__u2557_/* $VF was: spr⇇╗ */(sprhfr, s, "http://schemas.openxmlformats.org/drawingml/2006/main", (boolean)i);
   }

   public byte getB() throws Exception {
      return this.spr_u00AE_ == sprgfr.spr_u203C_ ? (byte)this.spr_u203B_ : this.spr_u222D__u2557_/* $VF was: spr∭╗ */().spr_u2512__u00AC_/* $VF was: spr┒¬ */();
   }

   public int spr_u201C__u2557_/* $VF was: spr“╗ */() {
      return this.spr_u2018_;
   }

   public static void spr_u251F__u2547_/* $VF was: spr┟╇ */(sprhfr sprhfr) {
      sprhfr.spr_u322C__u20DD__u253B_/* $VF was: spr㈬⃝┻ */(spr_u00A9_, "http://schemas.openxmlformats.org/drawingml/2006/main");
   }

   public byte getG() throws Exception {
      return this.spr_u00AE_ == sprgfr.spr_u203C_ ? (byte)this.spr_u2031_ : this.spr_u222D__u2557_/* $VF was: spr∭╗ */().spr_u2584__u2020_/* $VF was: spr▄† */();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprodr spr_u2159__u2547_/* $VF was: spr⅙╇ */() {
      switch (spruer.spr_u201D_[this.spr_u00AE_.ordinal()]) {
         case 1:
            return new sprodr(this.spr_u201C_ / 255.0F, this.spr_u2031_ / 255.0F, this.spr_u203B_ / 255.0F);
         case 2:
            return new sprodr(this.spr_u201C_, this.spr_u2031_, this.spr_u203B_);
         case 3:

            return spr_u258F__u2547_/* $VF was: spr▏╇ */(this.spr_u201C_, this.spr_u2031_, this.spr_u203B_);
         case 4:
            return new sprodr(spr_u2020_[this.spr_u2018_ & 127]);
         case 5:
            return new sprodr(spr_u2019_[this.spr_u2018_]);
         case 6:
            if (this.spr_u2122_ != null) {
               if (this.spr_u2122_ instanceof GradientFillFormat) {
                  return new sprodr(this.spr_u201C_ / 255.0F, this.spr_u2031_ / 255.0F, this.spr_u203B_ / 255.0F);
               }

               ActiveSlide activeslide = null;

               ActiveSlide activeslide1;
               label33: {
                  try {
                     activeslide = this.spr_u2122_.getSlide();
                  } catch (Exception exception) {
                     activeslide1 = activeslide;
                     exception.printStackTrace();
                     break label33;
                  }

                  activeslide1 = activeslide;
               }

               if (activeslide1 != null && activeslide.getTheme() != null) {
                  return activeslide.spr_u2592__u2153_/* $VF was: spr▒⅓ */(this.getSchemeColor()).spr_u2554__u2547_/* $VF was: spr╔╇ */();
               }
            }

            return new sprodr(0.0F, 0.0F, 0.0F);
         default:
            return new sprodr(Float.NaN, Float.NaN, Float.NaN);
      }
   }

   public void spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja sprmqja) {
      this.spr_u00AE_ = sprgfr.spr_u203C_;
      this.spr_u201C_ = sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
      this.spr_u2031_ = sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
      this.spr_u203B_ = sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
      this.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u222D_/* $VF was: spr∭ */();
      if (sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() != 255) {
         this.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2022_, sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 255.0F);
      }
   }

   public Color getColor() {
      sprodr a = this.spr_u2556__u2547_/* $VF was: spr╖╇ */();
      this.spr_u2021_.spr_u257D__u253B_/* $VF was: spr╽┻ */(a);
      return sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(a.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
   }

   public float spr_u250F__u2547_/* $VF was: spr┏╇ */() throws Exception {
      return this.spr_u00AE_ == sprgfr.spr_u2019_ ? this.spr_u2031_ : this.spr_u2556__u2547_/* $VF was: spr╖╇ */().spr_u2026_;
   }

   public SchemeColor getSchemeColor() {
      return this.spr_u00AE_ != sprgfr.spr_u2020_ ? SchemeColor.NONE : SchemeColor.getSchemeColorFromValue(this.spr_u2018_);
   }

   public void setG(byte i) throws Exception {
      if (this.spr_u00AE_ != sprgfr.spr_u203C_) {
         this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
      }

      this.spr_u2031_ = spr_u3027__u253A_/* $VF was: spr〧┺ */(i & 0xFF, 0.0F, 255.0F);
   }

   public sprodr spr_u2528__u2557_/* $VF was: spr┨╗ */(ActiveSlide activeslide, sprodr sprodr) {
      sprodr sprodrx = null;

      ColorFormat colorformat1;
      label14: {
         try {
            sprodrx = this.spr_u2121__u2547_/* $VF was: spr℡╇ */(activeslide, sprodr);
         } catch (Exception exception) {
            colorformat1 = this;
            exception.printStackTrace();
            break label14;
         }

         colorformat1 = this;
      }

      colorformat1.spr_u2021_.spr_u257D__u253B_/* $VF was: spr╽┻ */(sprodrx);
      return sprodrx;
   }

   public void setBrightness(float f) {
      int a;
      for (int j = a = this.spr_u2021_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1; j >= 0; j = --a) {
         if (this.spr_u2021_.spr_u2534_/* $VF was: spr┴ */(a).spr_u00AC__u253C_/* $VF was: spr¬┼ */() == sprydr.spr_u00AE_
            || this.spr_u2021_.spr_u2534_/* $VF was: spr┴ */(a).spr_u00AC__u253C_/* $VF was: spr¬┼ */() == sprydr.spr_uFE3C_) {
            this.spr_u2021_.spr_u233B__u00A9_/* $VF was: spr⌻© */(a);
         }
      }

      if (f > 0.0F) {
         this.spr_u2021_.spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_uFE3C_, 1.0F - spr_u3027__u253A_/* $VF was: spr〧┺ */(f, 0.0F, 1.0F));
         this.spr_u2021_.spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u00AE_, spr_u3027__u253A_/* $VF was: spr〧┺ */(f, 0.0F, 1.0F));
      } else {
         this.spr_u2021_.spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_uFE3C_, 1.0F - spr_u3027__u253A_/* $VF was: spr〧┺ */(Math.abs(f), 0.0F, 1.0F));
      }
   }

   public ColorFormat(ISlideComponent islidecomponent, sprmqja sprmqja) throws Exception {
      this(islidecomponent);
      this.spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
   }

   public Color getRawSchemeColor() throws Exception {
      PortionFormatEx portionformatex = (PortionFormatEx)((FillFormat)this.spr_u222F__u2026_/* $VF was: spr∯… */()).spr_u222F__u2026_/* $VF was: spr∯… */();
      sprodr sprodr = new sprodr(0.0F, 0.0F, 0.0F);
      ColorFormat colorformat1;
      if (portionformatex.spr_u222F__u2026_/* $VF was: spr∯… */() instanceof TextParagraphProperties) {
         TextParagraphProperties textparagraphproperties = (TextParagraphProperties)portionformatex.spr_u222F__u2026_/* $VF was: spr∯… */();
         sprodr = new sprodr(textparagraphproperties.spr_u00AE_);
         colorformat1 = this;
      } else {
         sprenr a;
         PortionEx portionex;
         if (portionformatex.spr_u222F__u2026_/* $VF was: spr∯… */() instanceof PortionEx
            && (portionex = (PortionEx)portionformatex.spr_u222F__u2026_/* $VF was: spr∯… */()).getParagraph() != null
            && (a = (sprenr)portionex.getParagraph().spr_u2594__u2156_().spr_u201C_.spr_u06E9_).getShapeStyle() != null) {
            sprodr sprodrx = sprodr = a.getShapeStyle().getFontColor().spr_u2554__u2547_/* $VF was: spr╔╇ */();
            if (Float.isNaN(sprodrx.spr_u2020_ + sprodrx.spr_u203C_ + sprodr.spr_u2026_ + sprodr.spr_u2031_)) {
               sprodr = new sprodr(0.0F, 0.0F, 0.0F);
            }
         }

         colorformat1 = this;
      }

      return sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(colorformat1.spr_u258B__u2547_/* $VF was: spr▋╇ */(this.spr_u222F__u2026_/* $VF was: spr∯… */().getSlide(), sprodr));
   }

   public spricr spr_u2122__u2557_/* $VF was: spr™╗ */() {
      return this.spr_u2021_;
   }

   public sprmqja spr_u2528__u2547_/* $VF was: spr┨╇ */(ActiveSlide activeslide) {
      sprodr a = this.spr_u2532__u2547_/* $VF was: spr┲╇ */(activeslide);
      this.spr_u2021_.spr_u257D__u253B_/* $VF was: spr╽┻ */(a);
      return a.spr_u224C__u00B6_/* $VF was: spr≌¶ */();
   }

   public void spr_u2543__u2557_/* $VF was: spr╃╗ */(sprhfr sprhfr, String s, String s1) throws Exception {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) == null) {
         this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u2018_);
      } else {
         this.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfrx, false);
      }
   }

   public static float spr_u253E__u2547_(float p, float q, float t) {
      if (t < 0.0F) t += 360.0F;
      if (t >= 360.0F) t -= 360.0F;
      if (t < 180.0F) {
         if (t < 60.0F) return p + (q - p) * t / 60.0F;
         return q;
      }
      if (t < 240.0F) return p + (q - p) * (240.0F - t) / 60.0F;
      return p;
   }

   public static float spr_u3027__u253A_/* $VF was: spr〧┺ */(float f, float f1, float f2) {
      if (f < f1) {
         f = f1;
      }

      if (f > f2) {
         f = f2;
      }

      return f;
   }

   private static float spr_u2046__u2557_/* $VF was: spr⁆╗ */(float r, float g, float b) {
      float min = Math.min(r, Math.min(g, b));
      float max = Math.max(r, Math.max(g, b));
      if (min == max) return 0.0F;
      float sum = min + max;
      return sum > 1.0F ? (max - min) / (2.0F - sum) : (max - min) / sum;
   }

   private static float spr_u2530__u2547_/* $VF was: spr┰╇ */(float r, float g, float b) {
      float min = Math.min(r, Math.min(g, b));
      float max = Math.max(r, Math.max(g, b));
      if (min == max) return 0.0F;
      if (max == r) return 60.0F * (g - b) / (max - min) + (g < b ? 360.0F : 0.0F);
      if (max == g) return 60.0F * (b - r) / (max - min) + 360.0F;
      return 60.0F * (r - g) / (max - min) + 360.0F;
   }

   private static float spr_u322D__u20DF__u2547_/* $VF was: spr㈭⃟╇ */(float r, float g, float b) {
      return (Math.min(r, Math.min(g, b)) + Math.max(r, Math.max(g, b))) / 2.0F;
   }

   public sprmqja spr_u250C__u2547_/* $VF was: spr┌╇ */() {
      sprodr a = this.spr_u2159__u2547_/* $VF was: spr⅙╇ */();
      this.spr_u2021_.spr_u257D__u253B_/* $VF was: spr╽┻ */(a);
      return a.spr_u224C__u00B6_/* $VF was: spr≌¶ */();
   }

   public void spr_u224C__u2557_/* $VF was: spr≌╗ */(sprmqja sprmqja) {
      this.spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
   }

   public SystemColorType getSystemColor() {
      return this.spr_u00AE_ != sprgfr.spr_u2026_ ? SystemColorType.NONE : SystemColorType.getSystemColorTypeFromValue(this.spr_u2018_ & 127);
   }

   public void spr_u25A4__u2547_/* $VF was: spr▤╇ */(ColorFormat colorformat1) {
      this.spr_u201C_ = colorformat1.spr_u201C_;
      this.spr_u2031_ = colorformat1.spr_u2031_;
      this.spr_u203B_ = colorformat1.spr_u203B_;
      this.spr_u00AE_ = colorformat1.spr_u00AE_;
      this.spr_u2018_ = colorformat1.spr_u2018_;
      this.spr_u2021_ = (spricr)colorformat1.spr_u2021_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }

   public void spr_u2591__u2547_/* $VF was: spr░╇ */(float f) throws Exception {
      if (this.spr_u00AE_ != sprgfr.spr_u2019_) {
         this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u2019_);
      }

      this.spr_u2031_ = spr_u3027__u253A_/* $VF was: spr〧┺ */(f, 0.0F, 1.0F);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public com.spire.presentation.packages.sprhfr spr_u21C7__u2557_(com.spire.presentation.packages.sprhfr arg0, java.lang.String arg1, java.lang.String arg2, boolean arg3) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      com.spire.presentation.packages.sprkyq recoveredValue0 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2326__u253B_();
      com.spire.presentation.packages.sprkyq recoveredValue1 = recoveredValue0;
      if (arg1 == null) {
         java.lang.Object recoveredValue2 = null;
         com.spire.presentation.packages.sprgfr recoveredValue3 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
         int recoveredValue4 = ((com.spire.presentation.packages.sprgfr)(recoveredValue3)).spr_u2540_();
         com.spire.presentation.packages.sprgfr recoveredValue5 = com.spire.presentation.packages.sprgfr.spr_u203C_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprgfr)(recoveredValue5)).spr_u2540_();
         java.lang.String recoveredValue20;
         joinrecoveredValue7: {
   if (recoveredValue4 < recoveredValue6) {
            recoveredValue20 = (java.lang.String)((java.lang.String)(recoveredValue2));
            break joinrecoveredValue7;
         } else {
            com.spire.presentation.packages.sprgfr recoveredValue9 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
            int recoveredValue10 = ((com.spire.presentation.packages.sprgfr)(recoveredValue9)).spr_u2540_();
            com.spire.presentation.packages.sprgfr recoveredValue11 = com.spire.presentation.packages.sprgfr.spr_u00A9_;
            int recoveredValue12 = ((com.spire.presentation.packages.sprgfr)(recoveredValue11)).spr_u2540_();
            if (recoveredValue10 > recoveredValue12) {
               recoveredValue20 = (java.lang.String)((java.lang.String)(recoveredValue2));
               break joinrecoveredValue7;
            } else {
               java.lang.String[] recoveredValue14 = com.spire.presentation.drawing.ColorFormat.spr_u00A9_;
               com.spire.presentation.packages.sprgfr recoveredValue15 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
               int recoveredValue16 = ((com.spire.presentation.packages.sprgfr)(recoveredValue15)).spr_u2540_();
               java.lang.String recoveredValue17 = recoveredValue14[recoveredValue16];
               java.lang.String recoveredValue18 = recoveredValue17;
               recoveredValue20 = (java.lang.String)(recoveredValue18);
               break joinrecoveredValue7;
            }
         }
         }
         if (recoveredValue20 == null) {
            return (com.spire.presentation.packages.sprhfr)(arg0);
         } else {
            java.lang.String recoveredValue21 = "http://schemas.openxmlformats.org/drawingml/2006/main";
            com.spire.presentation.packages.sprhfr recoveredValue22 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue20), (java.lang.String)(recoveredValue21));
            com.spire.presentation.packages.sprhfr recoveredValue23 = recoveredValue22;
            int[] recoveredValue24 = com.spire.presentation.packages.spruer.spr_u201D_;
            com.spire.presentation.packages.sprgfr recoveredValue25 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
            int recoveredValue26 = ((com.spire.presentation.packages.sprgfr)(recoveredValue25)).ordinal();
            int recoveredValue27 = recoveredValue24[recoveredValue26];
            switch ((int)(recoveredValue27)) {
               case 1: default: {
               float recoveredValue28 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
               double recoveredValue29 = (double)(recoveredValue28);
               double recoveredValue30 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue29));
               long recoveredValue31 = (long)(recoveredValue30);
               long recoveredValue32 = (recoveredValue31 << 16);
               long recoveredValue33 = (recoveredValue32 & 4294967295L);
               float recoveredValue34 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
               double recoveredValue35 = (double)(recoveredValue34);
               double recoveredValue36 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue35));
               long recoveredValue37 = (long)(recoveredValue36);
               long recoveredValue38 = (recoveredValue37 << 8);
               long recoveredValue39 = (recoveredValue38 & 4294967295L);
               long recoveredValue40 = (recoveredValue33 + recoveredValue39);
               float recoveredValue41 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
               double recoveredValue42 = (double)(recoveredValue41);
               double recoveredValue43 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue42));
               long recoveredValue44 = (long)(recoveredValue43);
               long recoveredValue45 = (recoveredValue44 & 4294967295L);
               long recoveredValue46 = (recoveredValue40 + recoveredValue45);
               long recoveredValue47 = recoveredValue46;
               java.lang.String recoveredValue48 = "val";
               java.lang.String recoveredValue49 = "";
               ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u2585__u253A_((java.lang.String)(recoveredValue48), (java.lang.String)(recoveredValue49), (long)(recoveredValue47));
               com.spire.presentation.packages.spricr recoveredValue50 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
               java.util.Iterator recoveredValue51 = ((java.lang.Iterable)(recoveredValue50)).iterator();
               java.util.Iterator recoveredValue52 = recoveredValue51;
               looprecoveredValue53: while (true) {
                  boolean recoveredValue54 = ((java.util.Iterator)(recoveredValue52)).hasNext();
                  if ((recoveredValue54 ? 1 : 0) == 0) {
                     return (com.spire.presentation.packages.sprhfr)(arg0);
                  } else {
                     java.lang.Object recoveredValue55 = ((java.util.Iterator)(recoveredValue52)).next();
                     com.spire.presentation.packages.spradr recoveredValue56 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue55));
                     com.spire.presentation.packages.spradr recoveredValue57 = recoveredValue56;
                     java.lang.String[] recoveredValue58 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                     com.spire.presentation.packages.sprydr recoveredValue59 = ((com.spire.presentation.packages.spradr)(recoveredValue57)).spr_u00AC__u253C_();
                     int recoveredValue60 = ((com.spire.presentation.packages.sprydr)(recoveredValue59)).spr_u2540_();
                     java.lang.String recoveredValue61 = recoveredValue58[recoveredValue60];
                     com.spire.presentation.packages.sprhfr recoveredValue62 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue61), (java.lang.String)(arg2));
                     com.spire.presentation.packages.sprhfr recoveredValue63 = recoveredValue62;
                     int[] recoveredValue64 = com.spire.presentation.packages.spruer.spr_u203C_;
                     com.spire.presentation.packages.sprydr recoveredValue65 = ((com.spire.presentation.packages.spradr)(recoveredValue57)).spr_u00AC__u253C_();
                     int recoveredValue66 = ((com.spire.presentation.packages.sprydr)(recoveredValue65)).ordinal();
                     int recoveredValue67 = recoveredValue64[recoveredValue66];
                     switch ((int)(recoveredValue67)) {
                        case 1: case 2: case 3: case 4: case 5: {
                        continue looprecoveredValue53;
                        }
                        case 6: case 7: {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprhfr recoveredValue68 = (com.spire.presentation.packages.sprhfr)(recoveredValue63);
                           looprecoveredValue69: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue70 = (com.spire.presentation.packages.sprhfr)(recoveredValue68);
                                 recoveredValue68 = recoveredValue70;
                                 continue looprecoveredValue69;
                              } else {
                                 java.lang.String recoveredValue71 = "val";
                                 java.lang.String recoveredValue72 = "";
                                 float recoveredValue73 = ((com.spire.presentation.packages.spradr)(recoveredValue57)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue68)).spr_u250A__u253B_((java.lang.String)(recoveredValue71), (java.lang.String)(recoveredValue72), (float)(recoveredValue73));
                                 continue looprecoveredValue53;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue74 = "val";
                           java.lang.String recoveredValue75 = "";
                           float recoveredValue76 = ((com.spire.presentation.packages.spradr)(recoveredValue57)).spr_u322D__u20DF__u224B_();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue63)).spr_u250A__u253B_((java.lang.String)(recoveredValue74), (java.lang.String)(recoveredValue75), (float)(recoveredValue76));
                           continue looprecoveredValue53;
                        }
                        }
                        default: {
                        java.lang.String recoveredValue77 = "val";
                        java.lang.String recoveredValue78 = "";
                        float recoveredValue79 = ((com.spire.presentation.packages.spradr)(recoveredValue57)).spr_u322D__u20DF__u224B_();
                        float recoveredValue80 = (recoveredValue79 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue63)).spr_u258D__u253A_((java.lang.String)(recoveredValue77), (java.lang.String)(recoveredValue78), (float)(recoveredValue80));
                        continue looprecoveredValue53;
                        }
                     }
                  }
               }
               }
               case 2: {
               com.spire.presentation.drawing.ColorFormat recoveredValue81 = (com.spire.presentation.drawing.ColorFormat)(this);
               looprecoveredValue82: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.drawing.ColorFormat recoveredValue83 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue81);
                     recoveredValue81 = recoveredValue83;
                     continue looprecoveredValue82;
                  } else {
                     float recoveredValue84 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue81)).spr_u201C_;
                     float recoveredValue85 = recoveredValue84;
                     float recoveredValue86 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue81)).spr_u2031_;
                     float recoveredValue87 = recoveredValue86;
                     float recoveredValue88 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue81)).spr_u203B_;
                     float recoveredValue89 = recoveredValue88;
                     float[] recoveredValue90 = new float[1];
                     recoveredValue90[0] = recoveredValue85;
                     float[] recoveredValue91 = recoveredValue90;
                     float[] recoveredValue92 = new float[1];
                     recoveredValue92[0] = recoveredValue87;
                     float[] recoveredValue93 = recoveredValue92;
                     float[] recoveredValue94 = new float[1];
                     recoveredValue94[0] = recoveredValue89;
                     float[] recoveredValue95 = recoveredValue94;
                     com.spire.presentation.packages.spradr.spr_u250D__u253B_((float[])(recoveredValue91), (float[])(recoveredValue93), (float[])(recoveredValue95));
                     float recoveredValue96 = recoveredValue91[0];
                     float recoveredValue97 = recoveredValue96;
                     float recoveredValue98 = recoveredValue93[0];
                     float recoveredValue99 = recoveredValue98;
                     float recoveredValue100 = recoveredValue94[0];
                     float recoveredValue101 = recoveredValue100;
                     java.lang.String recoveredValue102 = "b";
                     java.lang.String recoveredValue103 = "g";
                     java.lang.String recoveredValue104 = "r";
                     java.lang.String recoveredValue105 = "";
                     float recoveredValue106 = (recoveredValue97 * 100.0F);
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u258D__u253A_((java.lang.String)(recoveredValue104), (java.lang.String)(recoveredValue105), (float)(recoveredValue106));
                     java.lang.String recoveredValue107 = "";
                     float recoveredValue108 = (recoveredValue99 * 100.0F);
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u258D__u253A_((java.lang.String)(recoveredValue103), (java.lang.String)(recoveredValue107), (float)(recoveredValue108));
                     java.lang.String recoveredValue109 = "";
                     float recoveredValue110 = (recoveredValue99 * 100.0F);
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u258D__u253A_((java.lang.String)(recoveredValue102), (java.lang.String)(recoveredValue109), (float)(recoveredValue110));
                     com.spire.presentation.packages.spricr recoveredValue111 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue81)).spr_u2021_;
                     java.util.Iterator recoveredValue112 = ((java.lang.Iterable)(recoveredValue111)).iterator();
                     java.util.Iterator recoveredValue113 = recoveredValue112;
                     looprecoveredValue114: while (true) {
                        boolean recoveredValue115 = ((java.util.Iterator)(recoveredValue113)).hasNext();
                        if ((recoveredValue115 ? 1 : 0) == 0) {
                           return (com.spire.presentation.packages.sprhfr)(arg0);
                        } else {
                           java.lang.Object recoveredValue116 = ((java.util.Iterator)(recoveredValue113)).next();
                           com.spire.presentation.packages.spradr recoveredValue117 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue116));
                           com.spire.presentation.packages.spradr recoveredValue118 = recoveredValue117;
                           java.lang.String[] recoveredValue119 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                           com.spire.presentation.packages.sprydr recoveredValue120 = ((com.spire.presentation.packages.spradr)(recoveredValue118)).spr_u00AC__u253C_();
                           int recoveredValue121 = ((com.spire.presentation.packages.sprydr)(recoveredValue120)).spr_u2540_();
                           java.lang.String recoveredValue122 = recoveredValue119[recoveredValue121];
                           com.spire.presentation.packages.sprhfr recoveredValue123 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue122), (java.lang.String)(arg2));
                           com.spire.presentation.packages.sprhfr recoveredValue124 = recoveredValue123;
                           int[] recoveredValue125 = com.spire.presentation.packages.spruer.spr_u203C_;
                           com.spire.presentation.packages.sprydr recoveredValue126 = ((com.spire.presentation.packages.spradr)(recoveredValue118)).spr_u00AC__u253C_();
                           int recoveredValue127 = ((com.spire.presentation.packages.sprydr)(recoveredValue126)).ordinal();
                           int recoveredValue128 = recoveredValue125[recoveredValue127];
                           switch ((int)(recoveredValue128)) {
                              case 1: case 2: case 3: case 4: case 5: {
                              continue looprecoveredValue114;
                              }
                              case 6: case 7: {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue129 = (com.spire.presentation.packages.sprhfr)(recoveredValue124);
                                 looprecoveredValue130: while (true) {
                                    if (0 != 0) {
                                       com.spire.presentation.packages.sprhfr recoveredValue131 = (com.spire.presentation.packages.sprhfr)(recoveredValue129);
                                       recoveredValue129 = recoveredValue131;
                                       continue looprecoveredValue130;
                                    } else {
                                       java.lang.String recoveredValue132 = "val";
                                       java.lang.String recoveredValue133 = "";
                                       float recoveredValue134 = ((com.spire.presentation.packages.spradr)(recoveredValue118)).spr_u322D__u20DF__u224B_();
                                       ((com.spire.presentation.packages.sprhfr)(recoveredValue129)).spr_u250A__u253B_((java.lang.String)(recoveredValue132), (java.lang.String)(recoveredValue133), (float)(recoveredValue134));
                                       continue looprecoveredValue114;
                                    }
                                 }
                              } else {
                                 java.lang.String recoveredValue135 = "val";
                                 java.lang.String recoveredValue136 = "";
                                 float recoveredValue137 = ((com.spire.presentation.packages.spradr)(recoveredValue118)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue124)).spr_u250A__u253B_((java.lang.String)(recoveredValue135), (java.lang.String)(recoveredValue136), (float)(recoveredValue137));
                                 continue looprecoveredValue114;
                              }
                              }
                              default: {
                              java.lang.String recoveredValue138 = "val";
                              java.lang.String recoveredValue139 = "";
                              float recoveredValue140 = ((com.spire.presentation.packages.spradr)(recoveredValue118)).spr_u322D__u20DF__u224B_();
                              float recoveredValue141 = (recoveredValue140 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue124)).spr_u258D__u253A_((java.lang.String)(recoveredValue138), (java.lang.String)(recoveredValue139), (float)(recoveredValue141));
                              continue looprecoveredValue114;
                              }
                           }
                        }
                     }
                  }
               }
               }
               case 3: {
               float recoveredValue142 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
               float recoveredValue143 = (recoveredValue142 % 360.0F);
               ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue143;
               float recoveredValue144 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
               int recoveredValue145 = (recoveredValue144 < 0.0F ? -1 : recoveredValue144 == 0.0F ? 0 : 1);
               joinrecoveredValue146: {
         if (recoveredValue145 >= 0) {
                  
                  break joinrecoveredValue146;
               } else {
                  float recoveredValue148 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  float recoveredValue149 = (recoveredValue148 + 360.0F);
                  ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue149;
                  
                  break joinrecoveredValue146;
               }
               }
               java.lang.String recoveredValue151 = "lum";
               java.lang.String recoveredValue152 = "sat";
               java.lang.String recoveredValue153 = "hue";
               java.lang.String recoveredValue154 = "";
               float recoveredValue155 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
               ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u250A__u253B_((java.lang.String)(recoveredValue153), (java.lang.String)(recoveredValue154), (float)(recoveredValue155));
               java.lang.String recoveredValue156 = "";
               float recoveredValue157 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
               float recoveredValue158 = (recoveredValue157 * 100.0F);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u258D__u253A_((java.lang.String)(recoveredValue152), (java.lang.String)(recoveredValue156), (float)(recoveredValue158));
               java.lang.String recoveredValue159 = "";
               float recoveredValue160 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
               float recoveredValue161 = (recoveredValue160 * 100.0F);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u258D__u253A_((java.lang.String)(recoveredValue151), (java.lang.String)(recoveredValue159), (float)(recoveredValue161));
               com.spire.presentation.packages.spricr recoveredValue162 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
               java.util.Iterator recoveredValue163 = ((java.lang.Iterable)(recoveredValue162)).iterator();
               java.util.Iterator recoveredValue164 = recoveredValue163;
               looprecoveredValue165: while (true) {
                  boolean recoveredValue166 = ((java.util.Iterator)(recoveredValue164)).hasNext();
                  if ((recoveredValue166 ? 1 : 0) == 0) {
                     return (com.spire.presentation.packages.sprhfr)(arg0);
                  } else {
                     java.lang.Object recoveredValue167 = ((java.util.Iterator)(recoveredValue164)).next();
                     com.spire.presentation.packages.spradr recoveredValue168 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue167));
                     com.spire.presentation.packages.spradr recoveredValue169 = recoveredValue168;
                     java.lang.String[] recoveredValue170 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                     com.spire.presentation.packages.sprydr recoveredValue171 = ((com.spire.presentation.packages.spradr)(recoveredValue169)).spr_u00AC__u253C_();
                     int recoveredValue172 = ((com.spire.presentation.packages.sprydr)(recoveredValue171)).spr_u2540_();
                     java.lang.String recoveredValue173 = recoveredValue170[recoveredValue172];
                     com.spire.presentation.packages.sprhfr recoveredValue174 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue173), (java.lang.String)(arg2));
                     com.spire.presentation.packages.sprhfr recoveredValue175 = recoveredValue174;
                     int[] recoveredValue176 = com.spire.presentation.packages.spruer.spr_u203C_;
                     com.spire.presentation.packages.sprydr recoveredValue177 = ((com.spire.presentation.packages.spradr)(recoveredValue169)).spr_u00AC__u253C_();
                     int recoveredValue178 = ((com.spire.presentation.packages.sprydr)(recoveredValue177)).ordinal();
                     int recoveredValue179 = recoveredValue176[recoveredValue178];
                     switch ((int)(recoveredValue179)) {
                        case 1: case 2: case 3: case 4: case 5: {
                        continue looprecoveredValue165;
                        }
                        case 6: case 7: {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprhfr recoveredValue180 = (com.spire.presentation.packages.sprhfr)(recoveredValue175);
                           looprecoveredValue181: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue182 = (com.spire.presentation.packages.sprhfr)(recoveredValue180);
                                 recoveredValue180 = recoveredValue182;
                                 continue looprecoveredValue181;
                              } else {
                                 java.lang.String recoveredValue183 = "val";
                                 java.lang.String recoveredValue184 = "";
                                 float recoveredValue185 = ((com.spire.presentation.packages.spradr)(recoveredValue169)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue180)).spr_u250A__u253B_((java.lang.String)(recoveredValue183), (java.lang.String)(recoveredValue184), (float)(recoveredValue185));
                                 continue looprecoveredValue165;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue186 = "val";
                           java.lang.String recoveredValue187 = "";
                           float recoveredValue188 = ((com.spire.presentation.packages.spradr)(recoveredValue169)).spr_u322D__u20DF__u224B_();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue175)).spr_u250A__u253B_((java.lang.String)(recoveredValue186), (java.lang.String)(recoveredValue187), (float)(recoveredValue188));
                           continue looprecoveredValue165;
                        }
                        }
                        default: {
                        java.lang.String recoveredValue189 = "val";
                        java.lang.String recoveredValue190 = "";
                        float recoveredValue191 = ((com.spire.presentation.packages.spradr)(recoveredValue169)).spr_u322D__u20DF__u224B_();
                        float recoveredValue192 = (recoveredValue191 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue175)).spr_u258D__u253A_((java.lang.String)(recoveredValue189), (java.lang.String)(recoveredValue190), (float)(recoveredValue192));
                        continue looprecoveredValue165;
                        }
                     }
                  }
               }
               }
               case 4: {
               com.spire.presentation.packages.sprvqz recoveredValue193 = com.spire.presentation.drawing.ColorFormat.spr_u2022_;
               java.lang.String recoveredValue194 = "val";
               java.lang.String recoveredValue195 = "";
               com.spire.presentation.SystemColorType recoveredValue196 = ((com.spire.presentation.drawing.ColorFormat)(this)).getSystemColor();
               int recoveredValue197 = ((com.spire.presentation.SystemColorType)(recoveredValue196)).getValue();
               ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue193), (java.lang.String)(recoveredValue194), (java.lang.String)(recoveredValue195), (int)(recoveredValue197));
               int recoveredValue198 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
               int recoveredValue199 = (recoveredValue198 & 128);
               joinrecoveredValue200: {
         if (recoveredValue199 == 0) {
                  
                  break joinrecoveredValue200;
               } else {
                  java.lang.String recoveredValue202 = "lastClr";
                  java.lang.String recoveredValue203 = "";
                  int recoveredValue204 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  long recoveredValue205 = (long)(recoveredValue204);
                  long recoveredValue206 = (recoveredValue205 >> 8);
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u2585__u253A_((java.lang.String)(recoveredValue202), (java.lang.String)(recoveredValue203), (long)(recoveredValue206));
                  
                  break joinrecoveredValue200;
               }
               }
               com.spire.presentation.packages.spricr recoveredValue208 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
               java.util.Iterator recoveredValue209 = ((java.lang.Iterable)(recoveredValue208)).iterator();
               java.util.Iterator recoveredValue210 = recoveredValue209;
               looprecoveredValue211: while (true) {
                  boolean recoveredValue212 = ((java.util.Iterator)(recoveredValue210)).hasNext();
                  if ((recoveredValue212 ? 1 : 0) == 0) {
                     return (com.spire.presentation.packages.sprhfr)(arg0);
                  } else {
                     java.lang.Object recoveredValue213 = ((java.util.Iterator)(recoveredValue210)).next();
                     com.spire.presentation.packages.spradr recoveredValue214 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue213));
                     com.spire.presentation.packages.spradr recoveredValue215 = recoveredValue214;
                     java.lang.String[] recoveredValue216 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                     com.spire.presentation.packages.sprydr recoveredValue217 = ((com.spire.presentation.packages.spradr)(recoveredValue215)).spr_u00AC__u253C_();
                     int recoveredValue218 = ((com.spire.presentation.packages.sprydr)(recoveredValue217)).spr_u2540_();
                     java.lang.String recoveredValue219 = recoveredValue216[recoveredValue218];
                     com.spire.presentation.packages.sprhfr recoveredValue220 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue219), (java.lang.String)(arg2));
                     com.spire.presentation.packages.sprhfr recoveredValue221 = recoveredValue220;
                     int[] recoveredValue222 = com.spire.presentation.packages.spruer.spr_u203C_;
                     com.spire.presentation.packages.sprydr recoveredValue223 = ((com.spire.presentation.packages.spradr)(recoveredValue215)).spr_u00AC__u253C_();
                     int recoveredValue224 = ((com.spire.presentation.packages.sprydr)(recoveredValue223)).ordinal();
                     int recoveredValue225 = recoveredValue222[recoveredValue224];
                     switch ((int)(recoveredValue225)) {
                        case 1: case 2: case 3: case 4: case 5: {
                        continue looprecoveredValue211;
                        }
                        case 6: case 7: {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprhfr recoveredValue226 = (com.spire.presentation.packages.sprhfr)(recoveredValue221);
                           looprecoveredValue227: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue228 = (com.spire.presentation.packages.sprhfr)(recoveredValue226);
                                 recoveredValue226 = recoveredValue228;
                                 continue looprecoveredValue227;
                              } else {
                                 java.lang.String recoveredValue229 = "val";
                                 java.lang.String recoveredValue230 = "";
                                 float recoveredValue231 = ((com.spire.presentation.packages.spradr)(recoveredValue215)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue226)).spr_u250A__u253B_((java.lang.String)(recoveredValue229), (java.lang.String)(recoveredValue230), (float)(recoveredValue231));
                                 continue looprecoveredValue211;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue232 = "val";
                           java.lang.String recoveredValue233 = "";
                           float recoveredValue234 = ((com.spire.presentation.packages.spradr)(recoveredValue215)).spr_u322D__u20DF__u224B_();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue221)).spr_u250A__u253B_((java.lang.String)(recoveredValue232), (java.lang.String)(recoveredValue233), (float)(recoveredValue234));
                           continue looprecoveredValue211;
                        }
                        }
                        default: {
                        java.lang.String recoveredValue235 = "val";
                        java.lang.String recoveredValue236 = "";
                        float recoveredValue237 = ((com.spire.presentation.packages.spradr)(recoveredValue215)).spr_u322D__u20DF__u224B_();
                        float recoveredValue238 = (recoveredValue237 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue221)).spr_u258D__u253A_((java.lang.String)(recoveredValue235), (java.lang.String)(recoveredValue236), (float)(recoveredValue238));
                        continue looprecoveredValue211;
                        }
                     }
                  }
               }
               }
               case 5: {
               com.spire.presentation.packages.sprvqz recoveredValue239 = com.spire.presentation.drawing.ColorFormat.spr_u2026_;
               java.lang.String recoveredValue240 = "val";
               java.lang.String recoveredValue241 = "";
               int recoveredValue242 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue239), (java.lang.String)(recoveredValue240), (java.lang.String)(recoveredValue241), (int)(recoveredValue242));
               com.spire.presentation.packages.spricr recoveredValue243 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
               java.util.Iterator recoveredValue244 = ((java.lang.Iterable)(recoveredValue243)).iterator();
               java.util.Iterator recoveredValue245 = recoveredValue244;
               looprecoveredValue246: while (true) {
                  boolean recoveredValue247 = ((java.util.Iterator)(recoveredValue245)).hasNext();
                  if ((recoveredValue247 ? 1 : 0) == 0) {
                     return (com.spire.presentation.packages.sprhfr)(arg0);
                  } else {
                     java.lang.Object recoveredValue248 = ((java.util.Iterator)(recoveredValue245)).next();
                     com.spire.presentation.packages.spradr recoveredValue249 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue248));
                     com.spire.presentation.packages.spradr recoveredValue250 = recoveredValue249;
                     java.lang.String[] recoveredValue251 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                     com.spire.presentation.packages.sprydr recoveredValue252 = ((com.spire.presentation.packages.spradr)(recoveredValue250)).spr_u00AC__u253C_();
                     int recoveredValue253 = ((com.spire.presentation.packages.sprydr)(recoveredValue252)).spr_u2540_();
                     java.lang.String recoveredValue254 = recoveredValue251[recoveredValue253];
                     com.spire.presentation.packages.sprhfr recoveredValue255 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue254), (java.lang.String)(arg2));
                     com.spire.presentation.packages.sprhfr recoveredValue256 = recoveredValue255;
                     int[] recoveredValue257 = com.spire.presentation.packages.spruer.spr_u203C_;
                     com.spire.presentation.packages.sprydr recoveredValue258 = ((com.spire.presentation.packages.spradr)(recoveredValue250)).spr_u00AC__u253C_();
                     int recoveredValue259 = ((com.spire.presentation.packages.sprydr)(recoveredValue258)).ordinal();
                     int recoveredValue260 = recoveredValue257[recoveredValue259];
                     switch ((int)(recoveredValue260)) {
                        case 1: case 2: case 3: case 4: case 5: {
                        continue looprecoveredValue246;
                        }
                        case 6: case 7: {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprhfr recoveredValue261 = (com.spire.presentation.packages.sprhfr)(recoveredValue256);
                           looprecoveredValue262: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue263 = (com.spire.presentation.packages.sprhfr)(recoveredValue261);
                                 recoveredValue261 = recoveredValue263;
                                 continue looprecoveredValue262;
                              } else {
                                 java.lang.String recoveredValue264 = "val";
                                 java.lang.String recoveredValue265 = "";
                                 float recoveredValue266 = ((com.spire.presentation.packages.spradr)(recoveredValue250)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue261)).spr_u250A__u253B_((java.lang.String)(recoveredValue264), (java.lang.String)(recoveredValue265), (float)(recoveredValue266));
                                 continue looprecoveredValue246;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue267 = "val";
                           java.lang.String recoveredValue268 = "";
                           float recoveredValue269 = ((com.spire.presentation.packages.spradr)(recoveredValue250)).spr_u322D__u20DF__u224B_();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue256)).spr_u250A__u253B_((java.lang.String)(recoveredValue267), (java.lang.String)(recoveredValue268), (float)(recoveredValue269));
                           continue looprecoveredValue246;
                        }
                        }
                        default: {
                        java.lang.String recoveredValue270 = "val";
                        java.lang.String recoveredValue271 = "";
                        float recoveredValue272 = ((com.spire.presentation.packages.spradr)(recoveredValue250)).spr_u322D__u20DF__u224B_();
                        float recoveredValue273 = (recoveredValue272 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue256)).spr_u258D__u253A_((java.lang.String)(recoveredValue270), (java.lang.String)(recoveredValue271), (float)(recoveredValue273));
                        continue looprecoveredValue246;
                        }
                     }
                  }
               }
               }
               case 6: {
               com.spire.presentation.packages.sprvqz recoveredValue274 = com.spire.presentation.drawing.ColorFormat.spr_u201D_;
               java.lang.String recoveredValue275 = "val";
               java.lang.String recoveredValue276 = "";
               int recoveredValue277 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue274), (java.lang.String)(recoveredValue275), (java.lang.String)(recoveredValue276), (int)(recoveredValue277));
               com.spire.presentation.packages.spricr recoveredValue278 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
               java.util.Iterator recoveredValue279 = ((java.lang.Iterable)(recoveredValue278)).iterator();
               java.util.Iterator recoveredValue280 = recoveredValue279;
               looprecoveredValue281: while (true) {
                  boolean recoveredValue282 = ((java.util.Iterator)(recoveredValue280)).hasNext();
                  if ((recoveredValue282 ? 1 : 0) == 0) {
                     return (com.spire.presentation.packages.sprhfr)(arg0);
                  } else {
                     java.lang.Object recoveredValue283 = ((java.util.Iterator)(recoveredValue280)).next();
                     com.spire.presentation.packages.spradr recoveredValue284 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue283));
                     com.spire.presentation.packages.spradr recoveredValue285 = recoveredValue284;
                     java.lang.String[] recoveredValue286 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                     com.spire.presentation.packages.sprydr recoveredValue287 = ((com.spire.presentation.packages.spradr)(recoveredValue285)).spr_u00AC__u253C_();
                     int recoveredValue288 = ((com.spire.presentation.packages.sprydr)(recoveredValue287)).spr_u2540_();
                     java.lang.String recoveredValue289 = recoveredValue286[recoveredValue288];
                     com.spire.presentation.packages.sprhfr recoveredValue290 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue289), (java.lang.String)(arg2));
                     com.spire.presentation.packages.sprhfr recoveredValue291 = recoveredValue290;
                     int[] recoveredValue292 = com.spire.presentation.packages.spruer.spr_u203C_;
                     com.spire.presentation.packages.sprydr recoveredValue293 = ((com.spire.presentation.packages.spradr)(recoveredValue285)).spr_u00AC__u253C_();
                     int recoveredValue294 = ((com.spire.presentation.packages.sprydr)(recoveredValue293)).ordinal();
                     int recoveredValue295 = recoveredValue292[recoveredValue294];
                     switch ((int)(recoveredValue295)) {
                        case 1: case 2: case 3: case 4: case 5: {
                        continue looprecoveredValue281;
                        }
                        case 6: case 7: {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprhfr recoveredValue296 = (com.spire.presentation.packages.sprhfr)(recoveredValue291);
                           looprecoveredValue297: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue298 = (com.spire.presentation.packages.sprhfr)(recoveredValue296);
                                 recoveredValue296 = recoveredValue298;
                                 continue looprecoveredValue297;
                              } else {
                                 java.lang.String recoveredValue299 = "val";
                                 java.lang.String recoveredValue300 = "";
                                 float recoveredValue301 = ((com.spire.presentation.packages.spradr)(recoveredValue285)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue296)).spr_u250A__u253B_((java.lang.String)(recoveredValue299), (java.lang.String)(recoveredValue300), (float)(recoveredValue301));
                                 continue looprecoveredValue281;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue302 = "val";
                           java.lang.String recoveredValue303 = "";
                           float recoveredValue304 = ((com.spire.presentation.packages.spradr)(recoveredValue285)).spr_u322D__u20DF__u224B_();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue291)).spr_u250A__u253B_((java.lang.String)(recoveredValue302), (java.lang.String)(recoveredValue303), (float)(recoveredValue304));
                           continue looprecoveredValue281;
                        }
                        }
                        default: {
                        java.lang.String recoveredValue305 = "val";
                        java.lang.String recoveredValue306 = "";
                        float recoveredValue307 = ((com.spire.presentation.packages.spradr)(recoveredValue285)).spr_u322D__u20DF__u224B_();
                        float recoveredValue308 = (recoveredValue307 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue291)).spr_u258D__u253A_((java.lang.String)(recoveredValue305), (java.lang.String)(recoveredValue306), (float)(recoveredValue308));
                        continue looprecoveredValue281;
                        }
                     }
                  }
               }
               }
            }
         }
      } else {
         if ((arg3 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprhfr recoveredValue309 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(arg1), (java.lang.String)(arg2));
            com.spire.presentation.packages.sprhfr recoveredValue310 = recoveredValue309;
            java.lang.Object recoveredValue311 = null;
            com.spire.presentation.packages.sprgfr recoveredValue312 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
            int recoveredValue313 = ((com.spire.presentation.packages.sprgfr)(recoveredValue312)).spr_u2540_();
            com.spire.presentation.packages.sprgfr recoveredValue314 = com.spire.presentation.packages.sprgfr.spr_u203C_;
            int recoveredValue315 = ((com.spire.presentation.packages.sprgfr)(recoveredValue314)).spr_u2540_();
            java.lang.String recoveredValue329;
            joinrecoveredValue316: {
      if (recoveredValue313 < recoveredValue315) {
               recoveredValue329 = (java.lang.String)((java.lang.String)(recoveredValue311));
               break joinrecoveredValue316;
            } else {
               com.spire.presentation.packages.sprgfr recoveredValue318 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
               int recoveredValue319 = ((com.spire.presentation.packages.sprgfr)(recoveredValue318)).spr_u2540_();
               com.spire.presentation.packages.sprgfr recoveredValue320 = com.spire.presentation.packages.sprgfr.spr_u00A9_;
               int recoveredValue321 = ((com.spire.presentation.packages.sprgfr)(recoveredValue320)).spr_u2540_();
               if (recoveredValue319 > recoveredValue321) {
                  recoveredValue329 = (java.lang.String)((java.lang.String)(recoveredValue311));
                  break joinrecoveredValue316;
               } else {
                  java.lang.String[] recoveredValue323 = com.spire.presentation.drawing.ColorFormat.spr_u00A9_;
                  com.spire.presentation.packages.sprgfr recoveredValue324 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
                  int recoveredValue325 = ((com.spire.presentation.packages.sprgfr)(recoveredValue324)).spr_u2540_();
                  java.lang.String recoveredValue326 = recoveredValue323[recoveredValue325];
                  java.lang.String recoveredValue327 = recoveredValue326;
                  recoveredValue329 = (java.lang.String)(recoveredValue327);
                  break joinrecoveredValue316;
               }
            }
            }
            if (recoveredValue329 == null) {
               return (com.spire.presentation.packages.sprhfr)(recoveredValue310);
            } else {
               java.lang.String recoveredValue330 = "http://schemas.openxmlformats.org/drawingml/2006/main";
               com.spire.presentation.packages.sprhfr recoveredValue331 = ((com.spire.presentation.packages.sprhfr)(recoveredValue310)).spr_u25A1__u253B_((java.lang.String)(recoveredValue329), (java.lang.String)(recoveredValue330));
               com.spire.presentation.packages.sprhfr recoveredValue332 = recoveredValue331;
               int[] recoveredValue333 = com.spire.presentation.packages.spruer.spr_u201D_;
               com.spire.presentation.packages.sprgfr recoveredValue334 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
               int recoveredValue335 = ((com.spire.presentation.packages.sprgfr)(recoveredValue334)).ordinal();
               int recoveredValue336 = recoveredValue333[recoveredValue335];
               switch ((int)(recoveredValue336)) {
                  case 1: default: {
                  float recoveredValue337 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  double recoveredValue338 = (double)(recoveredValue337);
                  double recoveredValue339 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue338));
                  long recoveredValue340 = (long)(recoveredValue339);
                  long recoveredValue341 = (recoveredValue340 << 16);
                  long recoveredValue342 = (recoveredValue341 & 4294967295L);
                  float recoveredValue343 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
                  double recoveredValue344 = (double)(recoveredValue343);
                  double recoveredValue345 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue344));
                  long recoveredValue346 = (long)(recoveredValue345);
                  long recoveredValue347 = (recoveredValue346 << 8);
                  long recoveredValue348 = (recoveredValue347 & 4294967295L);
                  long recoveredValue349 = (recoveredValue342 + recoveredValue348);
                  float recoveredValue350 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
                  double recoveredValue351 = (double)(recoveredValue350);
                  double recoveredValue352 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue351));
                  long recoveredValue353 = (long)(recoveredValue352);
                  long recoveredValue354 = (recoveredValue353 & 4294967295L);
                  long recoveredValue355 = (recoveredValue349 + recoveredValue354);
                  long recoveredValue356 = recoveredValue355;
                  java.lang.String recoveredValue357 = "val";
                  java.lang.String recoveredValue358 = "";
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u2585__u253A_((java.lang.String)(recoveredValue357), (java.lang.String)(recoveredValue358), (long)(recoveredValue356));
                  com.spire.presentation.packages.spricr recoveredValue359 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue360 = ((java.lang.Iterable)(recoveredValue359)).iterator();
                  java.util.Iterator recoveredValue361 = recoveredValue360;
                  looprecoveredValue362: while (true) {
                     boolean recoveredValue363 = ((java.util.Iterator)(recoveredValue361)).hasNext();
                     if ((recoveredValue363 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue310);
                     } else {
                        java.lang.Object recoveredValue364 = ((java.util.Iterator)(recoveredValue361)).next();
                        com.spire.presentation.packages.spradr recoveredValue365 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue364));
                        com.spire.presentation.packages.spradr recoveredValue366 = recoveredValue365;
                        java.lang.String[] recoveredValue367 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue368 = ((com.spire.presentation.packages.spradr)(recoveredValue366)).spr_u00AC__u253C_();
                        int recoveredValue369 = ((com.spire.presentation.packages.sprydr)(recoveredValue368)).spr_u2540_();
                        java.lang.String recoveredValue370 = recoveredValue367[recoveredValue369];
                        com.spire.presentation.packages.sprhfr recoveredValue371 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue370), (java.lang.String)(arg2));
                        com.spire.presentation.packages.sprhfr recoveredValue372 = recoveredValue371;
                        int[] recoveredValue373 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue374 = ((com.spire.presentation.packages.spradr)(recoveredValue366)).spr_u00AC__u253C_();
                        int recoveredValue375 = ((com.spire.presentation.packages.sprydr)(recoveredValue374)).ordinal();
                        int recoveredValue376 = recoveredValue373[recoveredValue375];
                        switch ((int)(recoveredValue376)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue362;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue377 = (com.spire.presentation.packages.sprhfr)(recoveredValue372);
                              looprecoveredValue378: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue379 = (com.spire.presentation.packages.sprhfr)(recoveredValue377);
                                    recoveredValue377 = recoveredValue379;
                                    continue looprecoveredValue378;
                                 } else {
                                    java.lang.String recoveredValue380 = "val";
                                    java.lang.String recoveredValue381 = "";
                                    float recoveredValue382 = ((com.spire.presentation.packages.spradr)(recoveredValue366)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue377)).spr_u250A__u253B_((java.lang.String)(recoveredValue380), (java.lang.String)(recoveredValue381), (float)(recoveredValue382));
                                    continue looprecoveredValue362;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue383 = "val";
                              java.lang.String recoveredValue384 = "";
                              float recoveredValue385 = ((com.spire.presentation.packages.spradr)(recoveredValue366)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue372)).spr_u250A__u253B_((java.lang.String)(recoveredValue383), (java.lang.String)(recoveredValue384), (float)(recoveredValue385));
                              continue looprecoveredValue362;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue386 = "val";
                           java.lang.String recoveredValue387 = "";
                           float recoveredValue388 = ((com.spire.presentation.packages.spradr)(recoveredValue366)).spr_u322D__u20DF__u224B_();
                           float recoveredValue389 = (recoveredValue388 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue372)).spr_u258D__u253A_((java.lang.String)(recoveredValue386), (java.lang.String)(recoveredValue387), (float)(recoveredValue389));
                           continue looprecoveredValue362;
                           }
                        }
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.drawing.ColorFormat recoveredValue390 = (com.spire.presentation.drawing.ColorFormat)(this);
                  looprecoveredValue391: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.drawing.ColorFormat recoveredValue392 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue390);
                        recoveredValue390 = recoveredValue392;
                        continue looprecoveredValue391;
                     } else {
                        float recoveredValue393 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue390)).spr_u201C_;
                        float recoveredValue394 = recoveredValue393;
                        float recoveredValue395 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue390)).spr_u2031_;
                        float recoveredValue396 = recoveredValue395;
                        float recoveredValue397 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue390)).spr_u203B_;
                        float recoveredValue398 = recoveredValue397;
                        float[] recoveredValue399 = new float[1];
                        recoveredValue399[0] = recoveredValue394;
                        float[] recoveredValue400 = recoveredValue399;
                        float[] recoveredValue401 = new float[1];
                        recoveredValue401[0] = recoveredValue396;
                        float[] recoveredValue402 = recoveredValue401;
                        float[] recoveredValue403 = new float[1];
                        recoveredValue403[0] = recoveredValue398;
                        float[] recoveredValue404 = recoveredValue403;
                        com.spire.presentation.packages.spradr.spr_u250D__u253B_((float[])(recoveredValue400), (float[])(recoveredValue402), (float[])(recoveredValue404));
                        float recoveredValue405 = recoveredValue400[0];
                        float recoveredValue406 = recoveredValue405;
                        float recoveredValue407 = recoveredValue402[0];
                        float recoveredValue408 = recoveredValue407;
                        float recoveredValue409 = recoveredValue403[0];
                        float recoveredValue410 = recoveredValue409;
                        java.lang.String recoveredValue411 = "b";
                        java.lang.String recoveredValue412 = "g";
                        java.lang.String recoveredValue413 = "r";
                        java.lang.String recoveredValue414 = "";
                        float recoveredValue415 = (recoveredValue406 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u258D__u253A_((java.lang.String)(recoveredValue413), (java.lang.String)(recoveredValue414), (float)(recoveredValue415));
                        java.lang.String recoveredValue416 = "";
                        float recoveredValue417 = (recoveredValue408 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u258D__u253A_((java.lang.String)(recoveredValue412), (java.lang.String)(recoveredValue416), (float)(recoveredValue417));
                        java.lang.String recoveredValue418 = "";
                        float recoveredValue419 = (recoveredValue408 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u258D__u253A_((java.lang.String)(recoveredValue411), (java.lang.String)(recoveredValue418), (float)(recoveredValue419));
                        com.spire.presentation.packages.spricr recoveredValue420 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue390)).spr_u2021_;
                        java.util.Iterator recoveredValue421 = ((java.lang.Iterable)(recoveredValue420)).iterator();
                        java.util.Iterator recoveredValue422 = recoveredValue421;
                        looprecoveredValue423: while (true) {
                           boolean recoveredValue424 = ((java.util.Iterator)(recoveredValue422)).hasNext();
                           if ((recoveredValue424 ? 1 : 0) == 0) {
                              return (com.spire.presentation.packages.sprhfr)(recoveredValue310);
                           } else {
                              java.lang.Object recoveredValue425 = ((java.util.Iterator)(recoveredValue422)).next();
                              com.spire.presentation.packages.spradr recoveredValue426 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue425));
                              com.spire.presentation.packages.spradr recoveredValue427 = recoveredValue426;
                              java.lang.String[] recoveredValue428 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                              com.spire.presentation.packages.sprydr recoveredValue429 = ((com.spire.presentation.packages.spradr)(recoveredValue427)).spr_u00AC__u253C_();
                              int recoveredValue430 = ((com.spire.presentation.packages.sprydr)(recoveredValue429)).spr_u2540_();
                              java.lang.String recoveredValue431 = recoveredValue428[recoveredValue430];
                              com.spire.presentation.packages.sprhfr recoveredValue432 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue431), (java.lang.String)(arg2));
                              com.spire.presentation.packages.sprhfr recoveredValue433 = recoveredValue432;
                              int[] recoveredValue434 = com.spire.presentation.packages.spruer.spr_u203C_;
                              com.spire.presentation.packages.sprydr recoveredValue435 = ((com.spire.presentation.packages.spradr)(recoveredValue427)).spr_u00AC__u253C_();
                              int recoveredValue436 = ((com.spire.presentation.packages.sprydr)(recoveredValue435)).ordinal();
                              int recoveredValue437 = recoveredValue434[recoveredValue436];
                              switch ((int)(recoveredValue437)) {
                                 case 1: case 2: case 3: case 4: case 5: {
                                 continue looprecoveredValue423;
                                 }
                                 case 6: case 7: {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue438 = (com.spire.presentation.packages.sprhfr)(recoveredValue433);
                                    looprecoveredValue439: while (true) {
                                       if (0 != 0) {
                                          com.spire.presentation.packages.sprhfr recoveredValue440 = (com.spire.presentation.packages.sprhfr)(recoveredValue438);
                                          recoveredValue438 = recoveredValue440;
                                          continue looprecoveredValue439;
                                       } else {
                                          java.lang.String recoveredValue441 = "val";
                                          java.lang.String recoveredValue442 = "";
                                          float recoveredValue443 = ((com.spire.presentation.packages.spradr)(recoveredValue427)).spr_u322D__u20DF__u224B_();
                                          ((com.spire.presentation.packages.sprhfr)(recoveredValue438)).spr_u250A__u253B_((java.lang.String)(recoveredValue441), (java.lang.String)(recoveredValue442), (float)(recoveredValue443));
                                          continue looprecoveredValue423;
                                       }
                                    }
                                 } else {
                                    java.lang.String recoveredValue444 = "val";
                                    java.lang.String recoveredValue445 = "";
                                    float recoveredValue446 = ((com.spire.presentation.packages.spradr)(recoveredValue427)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue433)).spr_u250A__u253B_((java.lang.String)(recoveredValue444), (java.lang.String)(recoveredValue445), (float)(recoveredValue446));
                                    continue looprecoveredValue423;
                                 }
                                 }
                                 default: {
                                 java.lang.String recoveredValue447 = "val";
                                 java.lang.String recoveredValue448 = "";
                                 float recoveredValue449 = ((com.spire.presentation.packages.spradr)(recoveredValue427)).spr_u322D__u20DF__u224B_();
                                 float recoveredValue450 = (recoveredValue449 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue433)).spr_u258D__u253A_((java.lang.String)(recoveredValue447), (java.lang.String)(recoveredValue448), (float)(recoveredValue450));
                                 continue looprecoveredValue423;
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
                  case 3: {
                  float recoveredValue451 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  float recoveredValue452 = (recoveredValue451 % 360.0F);
                  ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue452;
                  float recoveredValue453 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  int recoveredValue454 = (recoveredValue453 < 0.0F ? -1 : recoveredValue453 == 0.0F ? 0 : 1);
                  joinrecoveredValue455: {
            if (recoveredValue454 >= 0) {
                     
                     break joinrecoveredValue455;
                  } else {
                     float recoveredValue457 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                     float recoveredValue458 = (recoveredValue457 + 360.0F);
                     ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue458;
                     
                     break joinrecoveredValue455;
                  }
                  }
                  java.lang.String recoveredValue460 = "lum";
                  java.lang.String recoveredValue461 = "sat";
                  java.lang.String recoveredValue462 = "hue";
                  java.lang.String recoveredValue463 = "";
                  float recoveredValue464 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u250A__u253B_((java.lang.String)(recoveredValue462), (java.lang.String)(recoveredValue463), (float)(recoveredValue464));
                  java.lang.String recoveredValue465 = "";
                  float recoveredValue466 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
                  float recoveredValue467 = (recoveredValue466 * 100.0F);
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u258D__u253A_((java.lang.String)(recoveredValue461), (java.lang.String)(recoveredValue465), (float)(recoveredValue467));
                  java.lang.String recoveredValue468 = "";
                  float recoveredValue469 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
                  float recoveredValue470 = (recoveredValue469 * 100.0F);
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u258D__u253A_((java.lang.String)(recoveredValue460), (java.lang.String)(recoveredValue468), (float)(recoveredValue470));
                  com.spire.presentation.packages.spricr recoveredValue471 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue472 = ((java.lang.Iterable)(recoveredValue471)).iterator();
                  java.util.Iterator recoveredValue473 = recoveredValue472;
                  looprecoveredValue474: while (true) {
                     boolean recoveredValue475 = ((java.util.Iterator)(recoveredValue473)).hasNext();
                     if ((recoveredValue475 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue310);
                     } else {
                        java.lang.Object recoveredValue476 = ((java.util.Iterator)(recoveredValue473)).next();
                        com.spire.presentation.packages.spradr recoveredValue477 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue476));
                        com.spire.presentation.packages.spradr recoveredValue478 = recoveredValue477;
                        java.lang.String[] recoveredValue479 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue480 = ((com.spire.presentation.packages.spradr)(recoveredValue478)).spr_u00AC__u253C_();
                        int recoveredValue481 = ((com.spire.presentation.packages.sprydr)(recoveredValue480)).spr_u2540_();
                        java.lang.String recoveredValue482 = recoveredValue479[recoveredValue481];
                        com.spire.presentation.packages.sprhfr recoveredValue483 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue482), (java.lang.String)(arg2));
                        com.spire.presentation.packages.sprhfr recoveredValue484 = recoveredValue483;
                        int[] recoveredValue485 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue486 = ((com.spire.presentation.packages.spradr)(recoveredValue478)).spr_u00AC__u253C_();
                        int recoveredValue487 = ((com.spire.presentation.packages.sprydr)(recoveredValue486)).ordinal();
                        int recoveredValue488 = recoveredValue485[recoveredValue487];
                        switch ((int)(recoveredValue488)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue474;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue489 = (com.spire.presentation.packages.sprhfr)(recoveredValue484);
                              looprecoveredValue490: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue491 = (com.spire.presentation.packages.sprhfr)(recoveredValue489);
                                    recoveredValue489 = recoveredValue491;
                                    continue looprecoveredValue490;
                                 } else {
                                    java.lang.String recoveredValue492 = "val";
                                    java.lang.String recoveredValue493 = "";
                                    float recoveredValue494 = ((com.spire.presentation.packages.spradr)(recoveredValue478)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue489)).spr_u250A__u253B_((java.lang.String)(recoveredValue492), (java.lang.String)(recoveredValue493), (float)(recoveredValue494));
                                    continue looprecoveredValue474;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue495 = "val";
                              java.lang.String recoveredValue496 = "";
                              float recoveredValue497 = ((com.spire.presentation.packages.spradr)(recoveredValue478)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue484)).spr_u250A__u253B_((java.lang.String)(recoveredValue495), (java.lang.String)(recoveredValue496), (float)(recoveredValue497));
                              continue looprecoveredValue474;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue498 = "val";
                           java.lang.String recoveredValue499 = "";
                           float recoveredValue500 = ((com.spire.presentation.packages.spradr)(recoveredValue478)).spr_u322D__u20DF__u224B_();
                           float recoveredValue501 = (recoveredValue500 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue484)).spr_u258D__u253A_((java.lang.String)(recoveredValue498), (java.lang.String)(recoveredValue499), (float)(recoveredValue501));
                           continue looprecoveredValue474;
                           }
                        }
                     }
                  }
                  }
                  case 4: {
                  com.spire.presentation.packages.sprvqz recoveredValue502 = com.spire.presentation.drawing.ColorFormat.spr_u2022_;
                  java.lang.String recoveredValue503 = "val";
                  java.lang.String recoveredValue504 = "";
                  com.spire.presentation.SystemColorType recoveredValue505 = ((com.spire.presentation.drawing.ColorFormat)(this)).getSystemColor();
                  int recoveredValue506 = ((com.spire.presentation.SystemColorType)(recoveredValue505)).getValue();
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue502), (java.lang.String)(recoveredValue503), (java.lang.String)(recoveredValue504), (int)(recoveredValue506));
                  int recoveredValue507 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  int recoveredValue508 = (recoveredValue507 & 128);
                  joinrecoveredValue509: {
            if (recoveredValue508 == 0) {
                     
                     break joinrecoveredValue509;
                  } else {
                     java.lang.String recoveredValue511 = "lastClr";
                     java.lang.String recoveredValue512 = "";
                     int recoveredValue513 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                     long recoveredValue514 = (long)(recoveredValue513);
                     long recoveredValue515 = (recoveredValue514 >> 8);
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u2585__u253A_((java.lang.String)(recoveredValue511), (java.lang.String)(recoveredValue512), (long)(recoveredValue515));
                     
                     break joinrecoveredValue509;
                  }
                  }
                  com.spire.presentation.packages.spricr recoveredValue517 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue518 = ((java.lang.Iterable)(recoveredValue517)).iterator();
                  java.util.Iterator recoveredValue519 = recoveredValue518;
                  looprecoveredValue520: while (true) {
                     boolean recoveredValue521 = ((java.util.Iterator)(recoveredValue519)).hasNext();
                     if ((recoveredValue521 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue310);
                     } else {
                        java.lang.Object recoveredValue522 = ((java.util.Iterator)(recoveredValue519)).next();
                        com.spire.presentation.packages.spradr recoveredValue523 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue522));
                        com.spire.presentation.packages.spradr recoveredValue524 = recoveredValue523;
                        java.lang.String[] recoveredValue525 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue526 = ((com.spire.presentation.packages.spradr)(recoveredValue524)).spr_u00AC__u253C_();
                        int recoveredValue527 = ((com.spire.presentation.packages.sprydr)(recoveredValue526)).spr_u2540_();
                        java.lang.String recoveredValue528 = recoveredValue525[recoveredValue527];
                        com.spire.presentation.packages.sprhfr recoveredValue529 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue528), (java.lang.String)(arg2));
                        com.spire.presentation.packages.sprhfr recoveredValue530 = recoveredValue529;
                        int[] recoveredValue531 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue532 = ((com.spire.presentation.packages.spradr)(recoveredValue524)).spr_u00AC__u253C_();
                        int recoveredValue533 = ((com.spire.presentation.packages.sprydr)(recoveredValue532)).ordinal();
                        int recoveredValue534 = recoveredValue531[recoveredValue533];
                        switch ((int)(recoveredValue534)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue520;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue535 = (com.spire.presentation.packages.sprhfr)(recoveredValue530);
                              looprecoveredValue536: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue537 = (com.spire.presentation.packages.sprhfr)(recoveredValue535);
                                    recoveredValue535 = recoveredValue537;
                                    continue looprecoveredValue536;
                                 } else {
                                    java.lang.String recoveredValue538 = "val";
                                    java.lang.String recoveredValue539 = "";
                                    float recoveredValue540 = ((com.spire.presentation.packages.spradr)(recoveredValue524)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue535)).spr_u250A__u253B_((java.lang.String)(recoveredValue538), (java.lang.String)(recoveredValue539), (float)(recoveredValue540));
                                    continue looprecoveredValue520;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue541 = "val";
                              java.lang.String recoveredValue542 = "";
                              float recoveredValue543 = ((com.spire.presentation.packages.spradr)(recoveredValue524)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue530)).spr_u250A__u253B_((java.lang.String)(recoveredValue541), (java.lang.String)(recoveredValue542), (float)(recoveredValue543));
                              continue looprecoveredValue520;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue544 = "val";
                           java.lang.String recoveredValue545 = "";
                           float recoveredValue546 = ((com.spire.presentation.packages.spradr)(recoveredValue524)).spr_u322D__u20DF__u224B_();
                           float recoveredValue547 = (recoveredValue546 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue530)).spr_u258D__u253A_((java.lang.String)(recoveredValue544), (java.lang.String)(recoveredValue545), (float)(recoveredValue547));
                           continue looprecoveredValue520;
                           }
                        }
                     }
                  }
                  }
                  case 5: {
                  com.spire.presentation.packages.sprvqz recoveredValue548 = com.spire.presentation.drawing.ColorFormat.spr_u2026_;
                  java.lang.String recoveredValue549 = "val";
                  java.lang.String recoveredValue550 = "";
                  int recoveredValue551 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue548), (java.lang.String)(recoveredValue549), (java.lang.String)(recoveredValue550), (int)(recoveredValue551));
                  com.spire.presentation.packages.spricr recoveredValue552 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue553 = ((java.lang.Iterable)(recoveredValue552)).iterator();
                  java.util.Iterator recoveredValue554 = recoveredValue553;
                  looprecoveredValue555: while (true) {
                     boolean recoveredValue556 = ((java.util.Iterator)(recoveredValue554)).hasNext();
                     if ((recoveredValue556 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue310);
                     } else {
                        java.lang.Object recoveredValue557 = ((java.util.Iterator)(recoveredValue554)).next();
                        com.spire.presentation.packages.spradr recoveredValue558 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue557));
                        com.spire.presentation.packages.spradr recoveredValue559 = recoveredValue558;
                        java.lang.String[] recoveredValue560 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue561 = ((com.spire.presentation.packages.spradr)(recoveredValue559)).spr_u00AC__u253C_();
                        int recoveredValue562 = ((com.spire.presentation.packages.sprydr)(recoveredValue561)).spr_u2540_();
                        java.lang.String recoveredValue563 = recoveredValue560[recoveredValue562];
                        com.spire.presentation.packages.sprhfr recoveredValue564 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue563), (java.lang.String)(arg2));
                        com.spire.presentation.packages.sprhfr recoveredValue565 = recoveredValue564;
                        int[] recoveredValue566 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue567 = ((com.spire.presentation.packages.spradr)(recoveredValue559)).spr_u00AC__u253C_();
                        int recoveredValue568 = ((com.spire.presentation.packages.sprydr)(recoveredValue567)).ordinal();
                        int recoveredValue569 = recoveredValue566[recoveredValue568];
                        switch ((int)(recoveredValue569)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue555;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue570 = (com.spire.presentation.packages.sprhfr)(recoveredValue565);
                              looprecoveredValue571: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue572 = (com.spire.presentation.packages.sprhfr)(recoveredValue570);
                                    recoveredValue570 = recoveredValue572;
                                    continue looprecoveredValue571;
                                 } else {
                                    java.lang.String recoveredValue573 = "val";
                                    java.lang.String recoveredValue574 = "";
                                    float recoveredValue575 = ((com.spire.presentation.packages.spradr)(recoveredValue559)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue570)).spr_u250A__u253B_((java.lang.String)(recoveredValue573), (java.lang.String)(recoveredValue574), (float)(recoveredValue575));
                                    continue looprecoveredValue555;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue576 = "val";
                              java.lang.String recoveredValue577 = "";
                              float recoveredValue578 = ((com.spire.presentation.packages.spradr)(recoveredValue559)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue565)).spr_u250A__u253B_((java.lang.String)(recoveredValue576), (java.lang.String)(recoveredValue577), (float)(recoveredValue578));
                              continue looprecoveredValue555;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue579 = "val";
                           java.lang.String recoveredValue580 = "";
                           float recoveredValue581 = ((com.spire.presentation.packages.spradr)(recoveredValue559)).spr_u322D__u20DF__u224B_();
                           float recoveredValue582 = (recoveredValue581 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue565)).spr_u258D__u253A_((java.lang.String)(recoveredValue579), (java.lang.String)(recoveredValue580), (float)(recoveredValue582));
                           continue looprecoveredValue555;
                           }
                        }
                     }
                  }
                  }
                  case 6: {
                  com.spire.presentation.packages.sprvqz recoveredValue583 = com.spire.presentation.drawing.ColorFormat.spr_u201D_;
                  java.lang.String recoveredValue584 = "val";
                  java.lang.String recoveredValue585 = "";
                  int recoveredValue586 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue583), (java.lang.String)(recoveredValue584), (java.lang.String)(recoveredValue585), (int)(recoveredValue586));
                  com.spire.presentation.packages.spricr recoveredValue587 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue588 = ((java.lang.Iterable)(recoveredValue587)).iterator();
                  java.util.Iterator recoveredValue589 = recoveredValue588;
                  looprecoveredValue590: while (true) {
                     boolean recoveredValue591 = ((java.util.Iterator)(recoveredValue589)).hasNext();
                     if ((recoveredValue591 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue310);
                     } else {
                        java.lang.Object recoveredValue592 = ((java.util.Iterator)(recoveredValue589)).next();
                        com.spire.presentation.packages.spradr recoveredValue593 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue592));
                        com.spire.presentation.packages.spradr recoveredValue594 = recoveredValue593;
                        java.lang.String[] recoveredValue595 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue596 = ((com.spire.presentation.packages.spradr)(recoveredValue594)).spr_u00AC__u253C_();
                        int recoveredValue597 = ((com.spire.presentation.packages.sprydr)(recoveredValue596)).spr_u2540_();
                        java.lang.String recoveredValue598 = recoveredValue595[recoveredValue597];
                        com.spire.presentation.packages.sprhfr recoveredValue599 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue598), (java.lang.String)(arg2));
                        com.spire.presentation.packages.sprhfr recoveredValue600 = recoveredValue599;
                        int[] recoveredValue601 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue602 = ((com.spire.presentation.packages.spradr)(recoveredValue594)).spr_u00AC__u253C_();
                        int recoveredValue603 = ((com.spire.presentation.packages.sprydr)(recoveredValue602)).ordinal();
                        int recoveredValue604 = recoveredValue601[recoveredValue603];
                        switch ((int)(recoveredValue604)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue590;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue605 = (com.spire.presentation.packages.sprhfr)(recoveredValue600);
                              looprecoveredValue606: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue607 = (com.spire.presentation.packages.sprhfr)(recoveredValue605);
                                    recoveredValue605 = recoveredValue607;
                                    continue looprecoveredValue606;
                                 } else {
                                    java.lang.String recoveredValue608 = "val";
                                    java.lang.String recoveredValue609 = "";
                                    float recoveredValue610 = ((com.spire.presentation.packages.spradr)(recoveredValue594)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue605)).spr_u250A__u253B_((java.lang.String)(recoveredValue608), (java.lang.String)(recoveredValue609), (float)(recoveredValue610));
                                    continue looprecoveredValue590;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue611 = "val";
                              java.lang.String recoveredValue612 = "";
                              float recoveredValue613 = ((com.spire.presentation.packages.spradr)(recoveredValue594)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue600)).spr_u250A__u253B_((java.lang.String)(recoveredValue611), (java.lang.String)(recoveredValue612), (float)(recoveredValue613));
                              continue looprecoveredValue590;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue614 = "val";
                           java.lang.String recoveredValue615 = "";
                           float recoveredValue616 = ((com.spire.presentation.packages.spradr)(recoveredValue594)).spr_u322D__u20DF__u224B_();
                           float recoveredValue617 = (recoveredValue616 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue600)).spr_u258D__u253A_((java.lang.String)(recoveredValue614), (java.lang.String)(recoveredValue615), (float)(recoveredValue617));
                           continue looprecoveredValue590;
                           }
                        }
                     }
                  }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprgfr recoveredValue618 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
            com.spire.presentation.packages.sprgfr recoveredValue619 = com.spire.presentation.packages.sprgfr.spr_u2018_;
            if (!(((java.lang.Object)(recoveredValue618)) != ((java.lang.Object)(recoveredValue619)))) {
               return (com.spire.presentation.packages.sprhfr)(null);
            }
            com.spire.presentation.packages.sprhfr recoveredValue620 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(arg1), (java.lang.String)(arg2));
            com.spire.presentation.packages.sprhfr recoveredValue621 = recoveredValue620;
            java.lang.Object recoveredValue622 = null;
            com.spire.presentation.packages.sprgfr recoveredValue623 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
            int recoveredValue624 = ((com.spire.presentation.packages.sprgfr)(recoveredValue623)).spr_u2540_();
            com.spire.presentation.packages.sprgfr recoveredValue625 = com.spire.presentation.packages.sprgfr.spr_u203C_;
            int recoveredValue626 = ((com.spire.presentation.packages.sprgfr)(recoveredValue625)).spr_u2540_();
            java.lang.String recoveredValue640;
            joinrecoveredValue627: {
      if (recoveredValue624 < recoveredValue626) {
               recoveredValue640 = (java.lang.String)((java.lang.String)(recoveredValue622));
               break joinrecoveredValue627;
            } else {
               com.spire.presentation.packages.sprgfr recoveredValue629 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
               int recoveredValue630 = ((com.spire.presentation.packages.sprgfr)(recoveredValue629)).spr_u2540_();
               com.spire.presentation.packages.sprgfr recoveredValue631 = com.spire.presentation.packages.sprgfr.spr_u00A9_;
               int recoveredValue632 = ((com.spire.presentation.packages.sprgfr)(recoveredValue631)).spr_u2540_();
               if (recoveredValue630 > recoveredValue632) {
                  recoveredValue640 = (java.lang.String)((java.lang.String)(recoveredValue622));
                  break joinrecoveredValue627;
               } else {
                  java.lang.String[] recoveredValue634 = com.spire.presentation.drawing.ColorFormat.spr_u00A9_;
                  com.spire.presentation.packages.sprgfr recoveredValue635 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
                  int recoveredValue636 = ((com.spire.presentation.packages.sprgfr)(recoveredValue635)).spr_u2540_();
                  java.lang.String recoveredValue637 = recoveredValue634[recoveredValue636];
                  java.lang.String recoveredValue638 = recoveredValue637;
                  recoveredValue640 = (java.lang.String)(recoveredValue638);
                  break joinrecoveredValue627;
               }
            }
            }
            if (recoveredValue640 == null) {
               return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
            } else {
               java.lang.String recoveredValue641 = "http://schemas.openxmlformats.org/drawingml/2006/main";
               com.spire.presentation.packages.sprhfr recoveredValue642 = ((com.spire.presentation.packages.sprhfr)(recoveredValue621)).spr_u25A1__u253B_((java.lang.String)(recoveredValue640), (java.lang.String)(recoveredValue641));
               com.spire.presentation.packages.sprhfr recoveredValue643 = recoveredValue642;
               int[] recoveredValue644 = com.spire.presentation.packages.spruer.spr_u201D_;
               com.spire.presentation.packages.sprgfr recoveredValue645 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
               int recoveredValue646 = ((com.spire.presentation.packages.sprgfr)(recoveredValue645)).ordinal();
               int recoveredValue647 = recoveredValue644[recoveredValue646];
               switch ((int)(recoveredValue647)) {
                  case 1: default: {
                  float recoveredValue648 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  double recoveredValue649 = (double)(recoveredValue648);
                  double recoveredValue650 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue649));
                  long recoveredValue651 = (long)(recoveredValue650);
                  long recoveredValue652 = (recoveredValue651 << 16);
                  long recoveredValue653 = (recoveredValue652 & 4294967295L);
                  float recoveredValue654 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
                  double recoveredValue655 = (double)(recoveredValue654);
                  double recoveredValue656 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue655));
                  long recoveredValue657 = (long)(recoveredValue656);
                  long recoveredValue658 = (recoveredValue657 << 8);
                  long recoveredValue659 = (recoveredValue658 & 4294967295L);
                  long recoveredValue660 = (recoveredValue653 + recoveredValue659);
                  float recoveredValue661 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
                  double recoveredValue662 = (double)(recoveredValue661);
                  double recoveredValue663 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue662));
                  long recoveredValue664 = (long)(recoveredValue663);
                  long recoveredValue665 = (recoveredValue664 & 4294967295L);
                  long recoveredValue666 = (recoveredValue660 + recoveredValue665);
                  long recoveredValue667 = recoveredValue666;
                  java.lang.String recoveredValue668 = "val";
                  java.lang.String recoveredValue669 = "";
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u2585__u253A_((java.lang.String)(recoveredValue668), (java.lang.String)(recoveredValue669), (long)(recoveredValue667));
                  com.spire.presentation.packages.spricr recoveredValue670 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue671 = ((java.lang.Iterable)(recoveredValue670)).iterator();
                  java.util.Iterator recoveredValue672 = recoveredValue671;
                  looprecoveredValue673: while (true) {
                     boolean recoveredValue674 = ((java.util.Iterator)(recoveredValue672)).hasNext();
                     if ((recoveredValue674 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                     } else {
                        java.lang.Object recoveredValue675 = ((java.util.Iterator)(recoveredValue672)).next();
                        com.spire.presentation.packages.spradr recoveredValue676 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue675));
                        com.spire.presentation.packages.spradr recoveredValue677 = recoveredValue676;
                        java.lang.String[] recoveredValue678 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue679 = ((com.spire.presentation.packages.spradr)(recoveredValue677)).spr_u00AC__u253C_();
                        int recoveredValue680 = ((com.spire.presentation.packages.sprydr)(recoveredValue679)).spr_u2540_();
                        java.lang.String recoveredValue681 = recoveredValue678[recoveredValue680];
                        com.spire.presentation.packages.sprhfr recoveredValue682 = ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u25A1__u253B_((java.lang.String)(recoveredValue681), (java.lang.String)(arg2));
                        com.spire.presentation.packages.sprhfr recoveredValue683 = recoveredValue682;
                        int[] recoveredValue684 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue685 = ((com.spire.presentation.packages.spradr)(recoveredValue677)).spr_u00AC__u253C_();
                        int recoveredValue686 = ((com.spire.presentation.packages.sprydr)(recoveredValue685)).ordinal();
                        int recoveredValue687 = recoveredValue684[recoveredValue686];
                        switch ((int)(recoveredValue687)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue673;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue688 = (com.spire.presentation.packages.sprhfr)(recoveredValue683);
                              looprecoveredValue689: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue690 = (com.spire.presentation.packages.sprhfr)(recoveredValue688);
                                    recoveredValue688 = recoveredValue690;
                                    continue looprecoveredValue689;
                                 } else {
                                    java.lang.String recoveredValue691 = "val";
                                    java.lang.String recoveredValue692 = "";
                                    float recoveredValue693 = ((com.spire.presentation.packages.spradr)(recoveredValue677)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue688)).spr_u250A__u253B_((java.lang.String)(recoveredValue691), (java.lang.String)(recoveredValue692), (float)(recoveredValue693));
                                    continue looprecoveredValue673;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue694 = "val";
                              java.lang.String recoveredValue695 = "";
                              float recoveredValue696 = ((com.spire.presentation.packages.spradr)(recoveredValue677)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue683)).spr_u250A__u253B_((java.lang.String)(recoveredValue694), (java.lang.String)(recoveredValue695), (float)(recoveredValue696));
                              continue looprecoveredValue673;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue697 = "val";
                           java.lang.String recoveredValue698 = "";
                           float recoveredValue699 = ((com.spire.presentation.packages.spradr)(recoveredValue677)).spr_u322D__u20DF__u224B_();
                           float recoveredValue700 = (recoveredValue699 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue683)).spr_u258D__u253A_((java.lang.String)(recoveredValue697), (java.lang.String)(recoveredValue698), (float)(recoveredValue700));
                           continue looprecoveredValue673;
                           }
                        }
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.drawing.ColorFormat recoveredValue701 = (com.spire.presentation.drawing.ColorFormat)(this);
                  looprecoveredValue702: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.drawing.ColorFormat recoveredValue703 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue701);
                        recoveredValue701 = recoveredValue703;
                        continue looprecoveredValue702;
                     } else {
                        float recoveredValue704 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue701)).spr_u201C_;
                        float recoveredValue705 = recoveredValue704;
                        float recoveredValue706 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue701)).spr_u2031_;
                        float recoveredValue707 = recoveredValue706;
                        float recoveredValue708 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue701)).spr_u203B_;
                        float recoveredValue709 = recoveredValue708;
                        float[] recoveredValue710 = new float[1];
                        recoveredValue710[0] = recoveredValue705;
                        float[] recoveredValue711 = recoveredValue710;
                        float[] recoveredValue712 = new float[1];
                        recoveredValue712[0] = recoveredValue707;
                        float[] recoveredValue713 = recoveredValue712;
                        float[] recoveredValue714 = new float[1];
                        recoveredValue714[0] = recoveredValue709;
                        float[] recoveredValue715 = recoveredValue714;
                        com.spire.presentation.packages.spradr.spr_u250D__u253B_((float[])(recoveredValue711), (float[])(recoveredValue713), (float[])(recoveredValue715));
                        float recoveredValue716 = recoveredValue711[0];
                        float recoveredValue717 = recoveredValue716;
                        float recoveredValue718 = recoveredValue713[0];
                        float recoveredValue719 = recoveredValue718;
                        float recoveredValue720 = recoveredValue714[0];
                        float recoveredValue721 = recoveredValue720;
                        java.lang.String recoveredValue722 = "b";
                        java.lang.String recoveredValue723 = "g";
                        java.lang.String recoveredValue724 = "r";
                        java.lang.String recoveredValue725 = "";
                        float recoveredValue726 = (recoveredValue717 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u258D__u253A_((java.lang.String)(recoveredValue724), (java.lang.String)(recoveredValue725), (float)(recoveredValue726));
                        java.lang.String recoveredValue727 = "";
                        float recoveredValue728 = (recoveredValue719 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u258D__u253A_((java.lang.String)(recoveredValue723), (java.lang.String)(recoveredValue727), (float)(recoveredValue728));
                        java.lang.String recoveredValue729 = "";
                        float recoveredValue730 = (recoveredValue719 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u258D__u253A_((java.lang.String)(recoveredValue722), (java.lang.String)(recoveredValue729), (float)(recoveredValue730));
                        com.spire.presentation.packages.spricr recoveredValue731 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue701)).spr_u2021_;
                        java.util.Iterator recoveredValue732 = ((java.lang.Iterable)(recoveredValue731)).iterator();
                        java.util.Iterator recoveredValue733 = recoveredValue732;
                        looprecoveredValue734: while (true) {
                           boolean recoveredValue735 = ((java.util.Iterator)(recoveredValue733)).hasNext();
                           if ((recoveredValue735 ? 1 : 0) == 0) {
                              return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                           } else {
                              java.lang.Object recoveredValue736 = ((java.util.Iterator)(recoveredValue733)).next();
                              com.spire.presentation.packages.spradr recoveredValue737 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue736));
                              com.spire.presentation.packages.spradr recoveredValue738 = recoveredValue737;
                              java.lang.String[] recoveredValue739 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                              com.spire.presentation.packages.sprydr recoveredValue740 = ((com.spire.presentation.packages.spradr)(recoveredValue738)).spr_u00AC__u253C_();
                              int recoveredValue741 = ((com.spire.presentation.packages.sprydr)(recoveredValue740)).spr_u2540_();
                              java.lang.String recoveredValue742 = recoveredValue739[recoveredValue741];
                              com.spire.presentation.packages.sprhfr recoveredValue743 = ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u25A1__u253B_((java.lang.String)(recoveredValue742), (java.lang.String)(arg2));
                              com.spire.presentation.packages.sprhfr recoveredValue744 = recoveredValue743;
                              int[] recoveredValue745 = com.spire.presentation.packages.spruer.spr_u203C_;
                              com.spire.presentation.packages.sprydr recoveredValue746 = ((com.spire.presentation.packages.spradr)(recoveredValue738)).spr_u00AC__u253C_();
                              int recoveredValue747 = ((com.spire.presentation.packages.sprydr)(recoveredValue746)).ordinal();
                              int recoveredValue748 = recoveredValue745[recoveredValue747];
                              switch ((int)(recoveredValue748)) {
                                 case 1: case 2: case 3: case 4: case 5: {
                                 continue looprecoveredValue734;
                                 }
                                 case 6: case 7: {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue749 = (com.spire.presentation.packages.sprhfr)(recoveredValue744);
                                    looprecoveredValue750: while (true) {
                                       if (0 != 0) {
                                          com.spire.presentation.packages.sprhfr recoveredValue751 = (com.spire.presentation.packages.sprhfr)(recoveredValue749);
                                          recoveredValue749 = recoveredValue751;
                                          continue looprecoveredValue750;
                                       } else {
                                          java.lang.String recoveredValue752 = "val";
                                          java.lang.String recoveredValue753 = "";
                                          float recoveredValue754 = ((com.spire.presentation.packages.spradr)(recoveredValue738)).spr_u322D__u20DF__u224B_();
                                          ((com.spire.presentation.packages.sprhfr)(recoveredValue749)).spr_u250A__u253B_((java.lang.String)(recoveredValue752), (java.lang.String)(recoveredValue753), (float)(recoveredValue754));
                                          continue looprecoveredValue734;
                                       }
                                    }
                                 } else {
                                    java.lang.String recoveredValue755 = "val";
                                    java.lang.String recoveredValue756 = "";
                                    float recoveredValue757 = ((com.spire.presentation.packages.spradr)(recoveredValue738)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue744)).spr_u250A__u253B_((java.lang.String)(recoveredValue755), (java.lang.String)(recoveredValue756), (float)(recoveredValue757));
                                    continue looprecoveredValue734;
                                 }
                                 }
                                 default: {
                                 java.lang.String recoveredValue758 = "val";
                                 java.lang.String recoveredValue759 = "";
                                 float recoveredValue760 = ((com.spire.presentation.packages.spradr)(recoveredValue738)).spr_u322D__u20DF__u224B_();
                                 float recoveredValue761 = (recoveredValue760 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue744)).spr_u258D__u253A_((java.lang.String)(recoveredValue758), (java.lang.String)(recoveredValue759), (float)(recoveredValue761));
                                 continue looprecoveredValue734;
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
                  case 3: {
                  float recoveredValue762 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  float recoveredValue763 = (recoveredValue762 % 360.0F);
                  ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue763;
                  float recoveredValue764 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  int recoveredValue765 = (recoveredValue764 < 0.0F ? -1 : recoveredValue764 == 0.0F ? 0 : 1);
                  joinrecoveredValue766: {
            if (recoveredValue765 >= 0) {
                     
                     break joinrecoveredValue766;
                  } else {
                     float recoveredValue768 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                     float recoveredValue769 = (recoveredValue768 + 360.0F);
                     ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue769;
                     
                     break joinrecoveredValue766;
                  }
                  }
                  java.lang.String recoveredValue771 = "lum";
                  java.lang.String recoveredValue772 = "sat";
                  java.lang.String recoveredValue773 = "hue";
                  java.lang.String recoveredValue774 = "";
                  float recoveredValue775 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u250A__u253B_((java.lang.String)(recoveredValue773), (java.lang.String)(recoveredValue774), (float)(recoveredValue775));
                  java.lang.String recoveredValue776 = "";
                  float recoveredValue777 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
                  float recoveredValue778 = (recoveredValue777 * 100.0F);
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u258D__u253A_((java.lang.String)(recoveredValue772), (java.lang.String)(recoveredValue776), (float)(recoveredValue778));
                  java.lang.String recoveredValue779 = "";
                  float recoveredValue780 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
                  float recoveredValue781 = (recoveredValue780 * 100.0F);
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u258D__u253A_((java.lang.String)(recoveredValue771), (java.lang.String)(recoveredValue779), (float)(recoveredValue781));
                  com.spire.presentation.packages.spricr recoveredValue782 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue783 = ((java.lang.Iterable)(recoveredValue782)).iterator();
                  java.util.Iterator recoveredValue784 = recoveredValue783;
                  looprecoveredValue785: while (true) {
                     boolean recoveredValue786 = ((java.util.Iterator)(recoveredValue784)).hasNext();
                     if ((recoveredValue786 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                     } else {
                        java.lang.Object recoveredValue787 = ((java.util.Iterator)(recoveredValue784)).next();
                        com.spire.presentation.packages.spradr recoveredValue788 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue787));
                        com.spire.presentation.packages.spradr recoveredValue789 = recoveredValue788;
                        java.lang.String[] recoveredValue790 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue791 = ((com.spire.presentation.packages.spradr)(recoveredValue789)).spr_u00AC__u253C_();
                        int recoveredValue792 = ((com.spire.presentation.packages.sprydr)(recoveredValue791)).spr_u2540_();
                        java.lang.String recoveredValue793 = recoveredValue790[recoveredValue792];
                        com.spire.presentation.packages.sprhfr recoveredValue794 = ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u25A1__u253B_((java.lang.String)(recoveredValue793), (java.lang.String)(arg2));
                        com.spire.presentation.packages.sprhfr recoveredValue795 = recoveredValue794;
                        int[] recoveredValue796 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue797 = ((com.spire.presentation.packages.spradr)(recoveredValue789)).spr_u00AC__u253C_();
                        int recoveredValue798 = ((com.spire.presentation.packages.sprydr)(recoveredValue797)).ordinal();
                        int recoveredValue799 = recoveredValue796[recoveredValue798];
                        switch ((int)(recoveredValue799)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue785;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue800 = (com.spire.presentation.packages.sprhfr)(recoveredValue795);
                              looprecoveredValue801: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue802 = (com.spire.presentation.packages.sprhfr)(recoveredValue800);
                                    recoveredValue800 = recoveredValue802;
                                    continue looprecoveredValue801;
                                 } else {
                                    java.lang.String recoveredValue803 = "val";
                                    java.lang.String recoveredValue804 = "";
                                    float recoveredValue805 = ((com.spire.presentation.packages.spradr)(recoveredValue789)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue800)).spr_u250A__u253B_((java.lang.String)(recoveredValue803), (java.lang.String)(recoveredValue804), (float)(recoveredValue805));
                                    continue looprecoveredValue785;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue806 = "val";
                              java.lang.String recoveredValue807 = "";
                              float recoveredValue808 = ((com.spire.presentation.packages.spradr)(recoveredValue789)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue795)).spr_u250A__u253B_((java.lang.String)(recoveredValue806), (java.lang.String)(recoveredValue807), (float)(recoveredValue808));
                              continue looprecoveredValue785;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue809 = "val";
                           java.lang.String recoveredValue810 = "";
                           float recoveredValue811 = ((com.spire.presentation.packages.spradr)(recoveredValue789)).spr_u322D__u20DF__u224B_();
                           float recoveredValue812 = (recoveredValue811 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue795)).spr_u258D__u253A_((java.lang.String)(recoveredValue809), (java.lang.String)(recoveredValue810), (float)(recoveredValue812));
                           continue looprecoveredValue785;
                           }
                        }
                     }
                  }
                  }
                  case 4: {
                  com.spire.presentation.packages.sprvqz recoveredValue813 = com.spire.presentation.drawing.ColorFormat.spr_u2022_;
                  java.lang.String recoveredValue814 = "val";
                  java.lang.String recoveredValue815 = "";
                  com.spire.presentation.SystemColorType recoveredValue816 = ((com.spire.presentation.drawing.ColorFormat)(this)).getSystemColor();
                  int recoveredValue817 = ((com.spire.presentation.SystemColorType)(recoveredValue816)).getValue();
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue813), (java.lang.String)(recoveredValue814), (java.lang.String)(recoveredValue815), (int)(recoveredValue817));
                  int recoveredValue818 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  int recoveredValue819 = (recoveredValue818 & 128);
                  joinrecoveredValue820: {
            if (recoveredValue819 == 0) {
                     
                     break joinrecoveredValue820;
                  } else {
                     java.lang.String recoveredValue822 = "lastClr";
                     java.lang.String recoveredValue823 = "";
                     int recoveredValue824 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                     long recoveredValue825 = (long)(recoveredValue824);
                     long recoveredValue826 = (recoveredValue825 >> 8);
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u2585__u253A_((java.lang.String)(recoveredValue822), (java.lang.String)(recoveredValue823), (long)(recoveredValue826));
                     
                     break joinrecoveredValue820;
                  }
                  }
                  com.spire.presentation.packages.spricr recoveredValue828 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue829 = ((java.lang.Iterable)(recoveredValue828)).iterator();
                  java.util.Iterator recoveredValue830 = recoveredValue829;
                  looprecoveredValue831: while (true) {
                     boolean recoveredValue832 = ((java.util.Iterator)(recoveredValue830)).hasNext();
                     if ((recoveredValue832 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                     } else {
                        java.lang.Object recoveredValue833 = ((java.util.Iterator)(recoveredValue830)).next();
                        com.spire.presentation.packages.spradr recoveredValue834 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue833));
                        com.spire.presentation.packages.spradr recoveredValue835 = recoveredValue834;
                        java.lang.String[] recoveredValue836 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue837 = ((com.spire.presentation.packages.spradr)(recoveredValue835)).spr_u00AC__u253C_();
                        int recoveredValue838 = ((com.spire.presentation.packages.sprydr)(recoveredValue837)).spr_u2540_();
                        java.lang.String recoveredValue839 = recoveredValue836[recoveredValue838];
                        com.spire.presentation.packages.sprhfr recoveredValue840 = ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u25A1__u253B_((java.lang.String)(recoveredValue839), (java.lang.String)(arg2));
                        com.spire.presentation.packages.sprhfr recoveredValue841 = recoveredValue840;
                        int[] recoveredValue842 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue843 = ((com.spire.presentation.packages.spradr)(recoveredValue835)).spr_u00AC__u253C_();
                        int recoveredValue844 = ((com.spire.presentation.packages.sprydr)(recoveredValue843)).ordinal();
                        int recoveredValue845 = recoveredValue842[recoveredValue844];
                        switch ((int)(recoveredValue845)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue831;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue846 = (com.spire.presentation.packages.sprhfr)(recoveredValue841);
                              looprecoveredValue847: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue848 = (com.spire.presentation.packages.sprhfr)(recoveredValue846);
                                    recoveredValue846 = recoveredValue848;
                                    continue looprecoveredValue847;
                                 } else {
                                    java.lang.String recoveredValue849 = "val";
                                    java.lang.String recoveredValue850 = "";
                                    float recoveredValue851 = ((com.spire.presentation.packages.spradr)(recoveredValue835)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue846)).spr_u250A__u253B_((java.lang.String)(recoveredValue849), (java.lang.String)(recoveredValue850), (float)(recoveredValue851));
                                    continue looprecoveredValue831;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue852 = "val";
                              java.lang.String recoveredValue853 = "";
                              float recoveredValue854 = ((com.spire.presentation.packages.spradr)(recoveredValue835)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue841)).spr_u250A__u253B_((java.lang.String)(recoveredValue852), (java.lang.String)(recoveredValue853), (float)(recoveredValue854));
                              continue looprecoveredValue831;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue855 = "val";
                           java.lang.String recoveredValue856 = "";
                           float recoveredValue857 = ((com.spire.presentation.packages.spradr)(recoveredValue835)).spr_u322D__u20DF__u224B_();
                           float recoveredValue858 = (recoveredValue857 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue841)).spr_u258D__u253A_((java.lang.String)(recoveredValue855), (java.lang.String)(recoveredValue856), (float)(recoveredValue858));
                           continue looprecoveredValue831;
                           }
                        }
                     }
                  }
                  }
                  case 5: {
                  com.spire.presentation.packages.sprvqz recoveredValue859 = com.spire.presentation.drawing.ColorFormat.spr_u2026_;
                  java.lang.String recoveredValue860 = "val";
                  java.lang.String recoveredValue861 = "";
                  int recoveredValue862 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue859), (java.lang.String)(recoveredValue860), (java.lang.String)(recoveredValue861), (int)(recoveredValue862));
                  com.spire.presentation.packages.spricr recoveredValue863 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue864 = ((java.lang.Iterable)(recoveredValue863)).iterator();
                  java.util.Iterator recoveredValue865 = recoveredValue864;
                  looprecoveredValue866: while (true) {
                     boolean recoveredValue867 = ((java.util.Iterator)(recoveredValue865)).hasNext();
                     if ((recoveredValue867 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                     } else {
                        java.lang.Object recoveredValue868 = ((java.util.Iterator)(recoveredValue865)).next();
                        com.spire.presentation.packages.spradr recoveredValue869 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue868));
                        com.spire.presentation.packages.spradr recoveredValue870 = recoveredValue869;
                        java.lang.String[] recoveredValue871 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue872 = ((com.spire.presentation.packages.spradr)(recoveredValue870)).spr_u00AC__u253C_();
                        int recoveredValue873 = ((com.spire.presentation.packages.sprydr)(recoveredValue872)).spr_u2540_();
                        java.lang.String recoveredValue874 = recoveredValue871[recoveredValue873];
                        com.spire.presentation.packages.sprhfr recoveredValue875 = ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u25A1__u253B_((java.lang.String)(recoveredValue874), (java.lang.String)(arg2));
                        com.spire.presentation.packages.sprhfr recoveredValue876 = recoveredValue875;
                        int[] recoveredValue877 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue878 = ((com.spire.presentation.packages.spradr)(recoveredValue870)).spr_u00AC__u253C_();
                        int recoveredValue879 = ((com.spire.presentation.packages.sprydr)(recoveredValue878)).ordinal();
                        int recoveredValue880 = recoveredValue877[recoveredValue879];
                        switch ((int)(recoveredValue880)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue866;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue881 = (com.spire.presentation.packages.sprhfr)(recoveredValue876);
                              looprecoveredValue882: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue883 = (com.spire.presentation.packages.sprhfr)(recoveredValue881);
                                    recoveredValue881 = recoveredValue883;
                                    continue looprecoveredValue882;
                                 } else {
                                    java.lang.String recoveredValue884 = "val";
                                    java.lang.String recoveredValue885 = "";
                                    float recoveredValue886 = ((com.spire.presentation.packages.spradr)(recoveredValue870)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue881)).spr_u250A__u253B_((java.lang.String)(recoveredValue884), (java.lang.String)(recoveredValue885), (float)(recoveredValue886));
                                    continue looprecoveredValue866;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue887 = "val";
                              java.lang.String recoveredValue888 = "";
                              float recoveredValue889 = ((com.spire.presentation.packages.spradr)(recoveredValue870)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue876)).spr_u250A__u253B_((java.lang.String)(recoveredValue887), (java.lang.String)(recoveredValue888), (float)(recoveredValue889));
                              continue looprecoveredValue866;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue890 = "val";
                           java.lang.String recoveredValue891 = "";
                           float recoveredValue892 = ((com.spire.presentation.packages.spradr)(recoveredValue870)).spr_u322D__u20DF__u224B_();
                           float recoveredValue893 = (recoveredValue892 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue876)).spr_u258D__u253A_((java.lang.String)(recoveredValue890), (java.lang.String)(recoveredValue891), (float)(recoveredValue893));
                           continue looprecoveredValue866;
                           }
                        }
                     }
                  }
                  }
                  case 6: {
                  com.spire.presentation.packages.sprvqz recoveredValue894 = com.spire.presentation.drawing.ColorFormat.spr_u201D_;
                  java.lang.String recoveredValue895 = "val";
                  java.lang.String recoveredValue896 = "";
                  int recoveredValue897 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue894), (java.lang.String)(recoveredValue895), (java.lang.String)(recoveredValue896), (int)(recoveredValue897));
                  com.spire.presentation.packages.spricr recoveredValue898 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue899 = ((java.lang.Iterable)(recoveredValue898)).iterator();
                  java.util.Iterator recoveredValue900 = recoveredValue899;
                  looprecoveredValue901: while (true) {
                     boolean recoveredValue902 = ((java.util.Iterator)(recoveredValue900)).hasNext();
                     if ((recoveredValue902 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                     } else {
                        java.lang.Object recoveredValue903 = ((java.util.Iterator)(recoveredValue900)).next();
                        com.spire.presentation.packages.spradr recoveredValue904 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue903));
                        com.spire.presentation.packages.spradr recoveredValue905 = recoveredValue904;
                        java.lang.String[] recoveredValue906 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue907 = ((com.spire.presentation.packages.spradr)(recoveredValue905)).spr_u00AC__u253C_();
                        int recoveredValue908 = ((com.spire.presentation.packages.sprydr)(recoveredValue907)).spr_u2540_();
                        java.lang.String recoveredValue909 = recoveredValue906[recoveredValue908];
                        com.spire.presentation.packages.sprhfr recoveredValue910 = ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u25A1__u253B_((java.lang.String)(recoveredValue909), (java.lang.String)(arg2));
                        com.spire.presentation.packages.sprhfr recoveredValue911 = recoveredValue910;
                        int[] recoveredValue912 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue913 = ((com.spire.presentation.packages.spradr)(recoveredValue905)).spr_u00AC__u253C_();
                        int recoveredValue914 = ((com.spire.presentation.packages.sprydr)(recoveredValue913)).ordinal();
                        int recoveredValue915 = recoveredValue912[recoveredValue914];
                        switch ((int)(recoveredValue915)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue901;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue916 = (com.spire.presentation.packages.sprhfr)(recoveredValue911);
                              looprecoveredValue917: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue918 = (com.spire.presentation.packages.sprhfr)(recoveredValue916);
                                    recoveredValue916 = recoveredValue918;
                                    continue looprecoveredValue917;
                                 } else {
                                    java.lang.String recoveredValue919 = "val";
                                    java.lang.String recoveredValue920 = "";
                                    float recoveredValue921 = ((com.spire.presentation.packages.spradr)(recoveredValue905)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue916)).spr_u250A__u253B_((java.lang.String)(recoveredValue919), (java.lang.String)(recoveredValue920), (float)(recoveredValue921));
                                    continue looprecoveredValue901;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue922 = "val";
                              java.lang.String recoveredValue923 = "";
                              float recoveredValue924 = ((com.spire.presentation.packages.spradr)(recoveredValue905)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue911)).spr_u250A__u253B_((java.lang.String)(recoveredValue922), (java.lang.String)(recoveredValue923), (float)(recoveredValue924));
                              continue looprecoveredValue901;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue925 = "val";
                           java.lang.String recoveredValue926 = "";
                           float recoveredValue927 = ((com.spire.presentation.packages.spradr)(recoveredValue905)).spr_u322D__u20DF__u224B_();
                           float recoveredValue928 = (recoveredValue927 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue911)).spr_u258D__u253A_((java.lang.String)(recoveredValue925), (java.lang.String)(recoveredValue926), (float)(recoveredValue928));
                           continue looprecoveredValue901;
                           }
                        }
                     }
                  }
                  }
               }
            }
         }
      }
   }


   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public com.spire.presentation.packages.sprhfr spr_u2447__u2557_(com.spire.presentation.packages.sprhfr arg0, java.lang.String arg1, boolean arg2) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      com.spire.presentation.packages.sprkyq recoveredValue0 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2326__u253B_();
      com.spire.presentation.packages.sprkyq recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      java.lang.String recoveredValue3 = recoveredValue2;
      if (arg1 == null) {
         java.lang.Object recoveredValue4 = null;
         com.spire.presentation.packages.sprgfr recoveredValue5 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
         int recoveredValue6 = ((com.spire.presentation.packages.sprgfr)(recoveredValue5)).spr_u2540_();
         com.spire.presentation.packages.sprgfr recoveredValue7 = com.spire.presentation.packages.sprgfr.spr_u203C_;
         int recoveredValue8 = ((com.spire.presentation.packages.sprgfr)(recoveredValue7)).spr_u2540_();
         java.lang.String recoveredValue22;
         joinrecoveredValue9: {
   if (recoveredValue6 < recoveredValue8) {
            recoveredValue22 = (java.lang.String)((java.lang.String)(recoveredValue4));
            break joinrecoveredValue9;
         } else {
            com.spire.presentation.packages.sprgfr recoveredValue11 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
            int recoveredValue12 = ((com.spire.presentation.packages.sprgfr)(recoveredValue11)).spr_u2540_();
            com.spire.presentation.packages.sprgfr recoveredValue13 = com.spire.presentation.packages.sprgfr.spr_u00A9_;
            int recoveredValue14 = ((com.spire.presentation.packages.sprgfr)(recoveredValue13)).spr_u2540_();
            if (recoveredValue12 > recoveredValue14) {
               recoveredValue22 = (java.lang.String)((java.lang.String)(recoveredValue4));
               break joinrecoveredValue9;
            } else {
               java.lang.String[] recoveredValue16 = com.spire.presentation.drawing.ColorFormat.spr_u00A9_;
               com.spire.presentation.packages.sprgfr recoveredValue17 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
               int recoveredValue18 = ((com.spire.presentation.packages.sprgfr)(recoveredValue17)).spr_u2540_();
               java.lang.String recoveredValue19 = recoveredValue16[recoveredValue18];
               java.lang.String recoveredValue20 = recoveredValue19;
               recoveredValue22 = (java.lang.String)(recoveredValue20);
               break joinrecoveredValue9;
            }
         }
         }
         if (recoveredValue22 == null) {
            return (com.spire.presentation.packages.sprhfr)(arg0);
         } else {
            com.spire.presentation.packages.sprhfr recoveredValue23 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue22), (java.lang.String)(recoveredValue3));
            com.spire.presentation.packages.sprhfr recoveredValue24 = recoveredValue23;
            int[] recoveredValue25 = com.spire.presentation.packages.spruer.spr_u201D_;
            com.spire.presentation.packages.sprgfr recoveredValue26 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
            int recoveredValue27 = ((com.spire.presentation.packages.sprgfr)(recoveredValue26)).ordinal();
            int recoveredValue28 = recoveredValue25[recoveredValue27];
            switch ((int)(recoveredValue28)) {
               case 1: default: {
               float recoveredValue29 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
               double recoveredValue30 = (double)(recoveredValue29);
               double recoveredValue31 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue30));
               long recoveredValue32 = (long)(recoveredValue31);
               long recoveredValue33 = (recoveredValue32 << 16);
               long recoveredValue34 = (recoveredValue33 & 4294967295L);
               float recoveredValue35 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
               double recoveredValue36 = (double)(recoveredValue35);
               double recoveredValue37 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue36));
               long recoveredValue38 = (long)(recoveredValue37);
               long recoveredValue39 = (recoveredValue38 << 8);
               long recoveredValue40 = (recoveredValue39 & 4294967295L);
               long recoveredValue41 = (recoveredValue34 + recoveredValue40);
               float recoveredValue42 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
               double recoveredValue43 = (double)(recoveredValue42);
               double recoveredValue44 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue43));
               long recoveredValue45 = (long)(recoveredValue44);
               long recoveredValue46 = (recoveredValue45 & 4294967295L);
               long recoveredValue47 = (recoveredValue41 + recoveredValue46);
               long recoveredValue48 = recoveredValue47;
               java.lang.String recoveredValue49 = "val";
               java.lang.String recoveredValue50 = "";
               ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u2585__u253A_((java.lang.String)(recoveredValue49), (java.lang.String)(recoveredValue50), (long)(recoveredValue48));
               com.spire.presentation.packages.spricr recoveredValue51 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
               java.util.Iterator recoveredValue52 = ((java.lang.Iterable)(recoveredValue51)).iterator();
               java.util.Iterator recoveredValue53 = recoveredValue52;
               looprecoveredValue54: while (true) {
                  boolean recoveredValue55 = ((java.util.Iterator)(recoveredValue53)).hasNext();
                  if ((recoveredValue55 ? 1 : 0) == 0) {
                     return (com.spire.presentation.packages.sprhfr)(arg0);
                  } else {
                     java.lang.Object recoveredValue56 = ((java.util.Iterator)(recoveredValue53)).next();
                     com.spire.presentation.packages.spradr recoveredValue57 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue56));
                     com.spire.presentation.packages.spradr recoveredValue58 = recoveredValue57;
                     java.lang.String[] recoveredValue59 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                     com.spire.presentation.packages.sprydr recoveredValue60 = ((com.spire.presentation.packages.spradr)(recoveredValue58)).spr_u00AC__u253C_();
                     int recoveredValue61 = ((com.spire.presentation.packages.sprydr)(recoveredValue60)).spr_u2540_();
                     java.lang.String recoveredValue62 = recoveredValue59[recoveredValue61];
                     com.spire.presentation.packages.sprhfr recoveredValue63 = ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u25A1__u253B_((java.lang.String)(recoveredValue62), (java.lang.String)(recoveredValue3));
                     com.spire.presentation.packages.sprhfr recoveredValue64 = recoveredValue63;
                     int[] recoveredValue65 = com.spire.presentation.packages.spruer.spr_u203C_;
                     com.spire.presentation.packages.sprydr recoveredValue66 = ((com.spire.presentation.packages.spradr)(recoveredValue58)).spr_u00AC__u253C_();
                     int recoveredValue67 = ((com.spire.presentation.packages.sprydr)(recoveredValue66)).ordinal();
                     int recoveredValue68 = recoveredValue65[recoveredValue67];
                     switch ((int)(recoveredValue68)) {
                        case 1: case 2: case 3: case 4: case 5: {
                        continue looprecoveredValue54;
                        }
                        case 6: case 7: {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprhfr recoveredValue69 = (com.spire.presentation.packages.sprhfr)(recoveredValue64);
                           looprecoveredValue70: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue71 = (com.spire.presentation.packages.sprhfr)(recoveredValue69);
                                 recoveredValue69 = recoveredValue71;
                                 continue looprecoveredValue70;
                              } else {
                                 java.lang.String recoveredValue72 = "val";
                                 java.lang.String recoveredValue73 = "";
                                 float recoveredValue74 = ((com.spire.presentation.packages.spradr)(recoveredValue58)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue69)).spr_u250A__u253B_((java.lang.String)(recoveredValue72), (java.lang.String)(recoveredValue73), (float)(recoveredValue74));
                                 continue looprecoveredValue54;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue75 = "val";
                           java.lang.String recoveredValue76 = "";
                           float recoveredValue77 = ((com.spire.presentation.packages.spradr)(recoveredValue58)).spr_u322D__u20DF__u224B_();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue64)).spr_u250A__u253B_((java.lang.String)(recoveredValue75), (java.lang.String)(recoveredValue76), (float)(recoveredValue77));
                           continue looprecoveredValue54;
                        }
                        }
                        default: {
                        java.lang.String recoveredValue78 = "val";
                        java.lang.String recoveredValue79 = "";
                        float recoveredValue80 = ((com.spire.presentation.packages.spradr)(recoveredValue58)).spr_u322D__u20DF__u224B_();
                        float recoveredValue81 = (recoveredValue80 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue64)).spr_u258D__u253A_((java.lang.String)(recoveredValue78), (java.lang.String)(recoveredValue79), (float)(recoveredValue81));
                        continue looprecoveredValue54;
                        }
                     }
                  }
               }
               }
               case 2: {
               com.spire.presentation.drawing.ColorFormat recoveredValue82 = (com.spire.presentation.drawing.ColorFormat)(this);
               looprecoveredValue83: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.drawing.ColorFormat recoveredValue84 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue82);
                     recoveredValue82 = recoveredValue84;
                     continue looprecoveredValue83;
                  } else {
                     float recoveredValue85 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue82)).spr_u201C_;
                     float recoveredValue86 = recoveredValue85;
                     float recoveredValue87 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue82)).spr_u2031_;
                     float recoveredValue88 = recoveredValue87;
                     float recoveredValue89 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue82)).spr_u203B_;
                     float recoveredValue90 = recoveredValue89;
                     float[] recoveredValue91 = new float[1];
                     recoveredValue91[0] = recoveredValue86;
                     float[] recoveredValue92 = recoveredValue91;
                     float[] recoveredValue93 = new float[1];
                     recoveredValue93[0] = recoveredValue88;
                     float[] recoveredValue94 = recoveredValue93;
                     float[] recoveredValue95 = new float[1];
                     recoveredValue95[0] = recoveredValue90;
                     float[] recoveredValue96 = recoveredValue95;
                     com.spire.presentation.packages.spradr.spr_u250D__u253B_((float[])(recoveredValue92), (float[])(recoveredValue94), (float[])(recoveredValue96));
                     float recoveredValue97 = recoveredValue92[0];
                     float recoveredValue98 = recoveredValue97;
                     float recoveredValue99 = recoveredValue94[0];
                     float recoveredValue100 = recoveredValue99;
                     float recoveredValue101 = recoveredValue95[0];
                     float recoveredValue102 = recoveredValue101;
                     java.lang.String recoveredValue103 = "b";
                     java.lang.String recoveredValue104 = "g";
                     java.lang.String recoveredValue105 = "r";
                     java.lang.String recoveredValue106 = "";
                     float recoveredValue107 = (recoveredValue98 * 100.0F);
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u258D__u253A_((java.lang.String)(recoveredValue105), (java.lang.String)(recoveredValue106), (float)(recoveredValue107));
                     java.lang.String recoveredValue108 = "";
                     float recoveredValue109 = (recoveredValue100 * 100.0F);
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u258D__u253A_((java.lang.String)(recoveredValue104), (java.lang.String)(recoveredValue108), (float)(recoveredValue109));
                     java.lang.String recoveredValue110 = "";
                     float recoveredValue111 = (recoveredValue100 * 100.0F);
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u258D__u253A_((java.lang.String)(recoveredValue103), (java.lang.String)(recoveredValue110), (float)(recoveredValue111));
                     com.spire.presentation.packages.spricr recoveredValue112 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue82)).spr_u2021_;
                     java.util.Iterator recoveredValue113 = ((java.lang.Iterable)(recoveredValue112)).iterator();
                     java.util.Iterator recoveredValue114 = recoveredValue113;
                     looprecoveredValue115: while (true) {
                        boolean recoveredValue116 = ((java.util.Iterator)(recoveredValue114)).hasNext();
                        if ((recoveredValue116 ? 1 : 0) == 0) {
                           return (com.spire.presentation.packages.sprhfr)(arg0);
                        } else {
                           java.lang.Object recoveredValue117 = ((java.util.Iterator)(recoveredValue114)).next();
                           com.spire.presentation.packages.spradr recoveredValue118 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue117));
                           com.spire.presentation.packages.spradr recoveredValue119 = recoveredValue118;
                           java.lang.String[] recoveredValue120 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                           com.spire.presentation.packages.sprydr recoveredValue121 = ((com.spire.presentation.packages.spradr)(recoveredValue119)).spr_u00AC__u253C_();
                           int recoveredValue122 = ((com.spire.presentation.packages.sprydr)(recoveredValue121)).spr_u2540_();
                           java.lang.String recoveredValue123 = recoveredValue120[recoveredValue122];
                           com.spire.presentation.packages.sprhfr recoveredValue124 = ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u25A1__u253B_((java.lang.String)(recoveredValue123), (java.lang.String)(recoveredValue3));
                           com.spire.presentation.packages.sprhfr recoveredValue125 = recoveredValue124;
                           int[] recoveredValue126 = com.spire.presentation.packages.spruer.spr_u203C_;
                           com.spire.presentation.packages.sprydr recoveredValue127 = ((com.spire.presentation.packages.spradr)(recoveredValue119)).spr_u00AC__u253C_();
                           int recoveredValue128 = ((com.spire.presentation.packages.sprydr)(recoveredValue127)).ordinal();
                           int recoveredValue129 = recoveredValue126[recoveredValue128];
                           switch ((int)(recoveredValue129)) {
                              case 1: case 2: case 3: case 4: case 5: {
                              continue looprecoveredValue115;
                              }
                              case 6: case 7: {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue130 = (com.spire.presentation.packages.sprhfr)(recoveredValue125);
                                 looprecoveredValue131: while (true) {
                                    if (0 != 0) {
                                       com.spire.presentation.packages.sprhfr recoveredValue132 = (com.spire.presentation.packages.sprhfr)(recoveredValue130);
                                       recoveredValue130 = recoveredValue132;
                                       continue looprecoveredValue131;
                                    } else {
                                       java.lang.String recoveredValue133 = "val";
                                       java.lang.String recoveredValue134 = "";
                                       float recoveredValue135 = ((com.spire.presentation.packages.spradr)(recoveredValue119)).spr_u322D__u20DF__u224B_();
                                       ((com.spire.presentation.packages.sprhfr)(recoveredValue130)).spr_u250A__u253B_((java.lang.String)(recoveredValue133), (java.lang.String)(recoveredValue134), (float)(recoveredValue135));
                                       continue looprecoveredValue115;
                                    }
                                 }
                              } else {
                                 java.lang.String recoveredValue136 = "val";
                                 java.lang.String recoveredValue137 = "";
                                 float recoveredValue138 = ((com.spire.presentation.packages.spradr)(recoveredValue119)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue125)).spr_u250A__u253B_((java.lang.String)(recoveredValue136), (java.lang.String)(recoveredValue137), (float)(recoveredValue138));
                                 continue looprecoveredValue115;
                              }
                              }
                              default: {
                              java.lang.String recoveredValue139 = "val";
                              java.lang.String recoveredValue140 = "";
                              float recoveredValue141 = ((com.spire.presentation.packages.spradr)(recoveredValue119)).spr_u322D__u20DF__u224B_();
                              float recoveredValue142 = (recoveredValue141 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue125)).spr_u258D__u253A_((java.lang.String)(recoveredValue139), (java.lang.String)(recoveredValue140), (float)(recoveredValue142));
                              continue looprecoveredValue115;
                              }
                           }
                        }
                     }
                  }
               }
               }
               case 3: {
               float recoveredValue143 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
               float recoveredValue144 = (recoveredValue143 % 360.0F);
               ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue144;
               float recoveredValue145 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
               int recoveredValue146 = (recoveredValue145 < 0.0F ? -1 : recoveredValue145 == 0.0F ? 0 : 1);
               joinrecoveredValue147: {
         if (recoveredValue146 >= 0) {
                  
                  break joinrecoveredValue147;
               } else {
                  float recoveredValue149 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  float recoveredValue150 = (recoveredValue149 + 360.0F);
                  ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue150;
                  
                  break joinrecoveredValue147;
               }
               }
               java.lang.String recoveredValue152 = "lum";
               java.lang.String recoveredValue153 = "sat";
               java.lang.String recoveredValue154 = "hue";
               java.lang.String recoveredValue155 = "";
               float recoveredValue156 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
               ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u250A__u253B_((java.lang.String)(recoveredValue154), (java.lang.String)(recoveredValue155), (float)(recoveredValue156));
               java.lang.String recoveredValue157 = "";
               float recoveredValue158 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
               float recoveredValue159 = (recoveredValue158 * 100.0F);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u258D__u253A_((java.lang.String)(recoveredValue153), (java.lang.String)(recoveredValue157), (float)(recoveredValue159));
               java.lang.String recoveredValue160 = "";
               float recoveredValue161 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
               float recoveredValue162 = (recoveredValue161 * 100.0F);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u258D__u253A_((java.lang.String)(recoveredValue152), (java.lang.String)(recoveredValue160), (float)(recoveredValue162));
               com.spire.presentation.packages.spricr recoveredValue163 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
               java.util.Iterator recoveredValue164 = ((java.lang.Iterable)(recoveredValue163)).iterator();
               java.util.Iterator recoveredValue165 = recoveredValue164;
               looprecoveredValue166: while (true) {
                  boolean recoveredValue167 = ((java.util.Iterator)(recoveredValue165)).hasNext();
                  if ((recoveredValue167 ? 1 : 0) == 0) {
                     return (com.spire.presentation.packages.sprhfr)(arg0);
                  } else {
                     java.lang.Object recoveredValue168 = ((java.util.Iterator)(recoveredValue165)).next();
                     com.spire.presentation.packages.spradr recoveredValue169 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue168));
                     com.spire.presentation.packages.spradr recoveredValue170 = recoveredValue169;
                     java.lang.String[] recoveredValue171 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                     com.spire.presentation.packages.sprydr recoveredValue172 = ((com.spire.presentation.packages.spradr)(recoveredValue170)).spr_u00AC__u253C_();
                     int recoveredValue173 = ((com.spire.presentation.packages.sprydr)(recoveredValue172)).spr_u2540_();
                     java.lang.String recoveredValue174 = recoveredValue171[recoveredValue173];
                     com.spire.presentation.packages.sprhfr recoveredValue175 = ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u25A1__u253B_((java.lang.String)(recoveredValue174), (java.lang.String)(recoveredValue3));
                     com.spire.presentation.packages.sprhfr recoveredValue176 = recoveredValue175;
                     int[] recoveredValue177 = com.spire.presentation.packages.spruer.spr_u203C_;
                     com.spire.presentation.packages.sprydr recoveredValue178 = ((com.spire.presentation.packages.spradr)(recoveredValue170)).spr_u00AC__u253C_();
                     int recoveredValue179 = ((com.spire.presentation.packages.sprydr)(recoveredValue178)).ordinal();
                     int recoveredValue180 = recoveredValue177[recoveredValue179];
                     switch ((int)(recoveredValue180)) {
                        case 1: case 2: case 3: case 4: case 5: {
                        continue looprecoveredValue166;
                        }
                        case 6: case 7: {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprhfr recoveredValue181 = (com.spire.presentation.packages.sprhfr)(recoveredValue176);
                           looprecoveredValue182: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue183 = (com.spire.presentation.packages.sprhfr)(recoveredValue181);
                                 recoveredValue181 = recoveredValue183;
                                 continue looprecoveredValue182;
                              } else {
                                 java.lang.String recoveredValue184 = "val";
                                 java.lang.String recoveredValue185 = "";
                                 float recoveredValue186 = ((com.spire.presentation.packages.spradr)(recoveredValue170)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue181)).spr_u250A__u253B_((java.lang.String)(recoveredValue184), (java.lang.String)(recoveredValue185), (float)(recoveredValue186));
                                 continue looprecoveredValue166;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue187 = "val";
                           java.lang.String recoveredValue188 = "";
                           float recoveredValue189 = ((com.spire.presentation.packages.spradr)(recoveredValue170)).spr_u322D__u20DF__u224B_();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue176)).spr_u250A__u253B_((java.lang.String)(recoveredValue187), (java.lang.String)(recoveredValue188), (float)(recoveredValue189));
                           continue looprecoveredValue166;
                        }
                        }
                        default: {
                        java.lang.String recoveredValue190 = "val";
                        java.lang.String recoveredValue191 = "";
                        float recoveredValue192 = ((com.spire.presentation.packages.spradr)(recoveredValue170)).spr_u322D__u20DF__u224B_();
                        float recoveredValue193 = (recoveredValue192 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue176)).spr_u258D__u253A_((java.lang.String)(recoveredValue190), (java.lang.String)(recoveredValue191), (float)(recoveredValue193));
                        continue looprecoveredValue166;
                        }
                     }
                  }
               }
               }
               case 4: {
               com.spire.presentation.packages.sprvqz recoveredValue194 = com.spire.presentation.drawing.ColorFormat.spr_u2022_;
               java.lang.String recoveredValue195 = "val";
               java.lang.String recoveredValue196 = "";
               com.spire.presentation.SystemColorType recoveredValue197 = ((com.spire.presentation.drawing.ColorFormat)(this)).getSystemColor();
               int recoveredValue198 = ((com.spire.presentation.SystemColorType)(recoveredValue197)).getValue();
               ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue194), (java.lang.String)(recoveredValue195), (java.lang.String)(recoveredValue196), (int)(recoveredValue198));
               int recoveredValue199 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
               int recoveredValue200 = (recoveredValue199 & 128);
               joinrecoveredValue201: {
         if (recoveredValue200 == 0) {
                  
                  break joinrecoveredValue201;
               } else {
                  java.lang.String recoveredValue203 = "lastClr";
                  java.lang.String recoveredValue204 = "";
                  int recoveredValue205 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  long recoveredValue206 = (long)(recoveredValue205);
                  long recoveredValue207 = (recoveredValue206 >> 8);
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u2585__u253A_((java.lang.String)(recoveredValue203), (java.lang.String)(recoveredValue204), (long)(recoveredValue207));
                  
                  break joinrecoveredValue201;
               }
               }
               com.spire.presentation.packages.spricr recoveredValue209 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
               java.util.Iterator recoveredValue210 = ((java.lang.Iterable)(recoveredValue209)).iterator();
               java.util.Iterator recoveredValue211 = recoveredValue210;
               looprecoveredValue212: while (true) {
                  boolean recoveredValue213 = ((java.util.Iterator)(recoveredValue211)).hasNext();
                  if ((recoveredValue213 ? 1 : 0) == 0) {
                     return (com.spire.presentation.packages.sprhfr)(arg0);
                  } else {
                     java.lang.Object recoveredValue214 = ((java.util.Iterator)(recoveredValue211)).next();
                     com.spire.presentation.packages.spradr recoveredValue215 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue214));
                     com.spire.presentation.packages.spradr recoveredValue216 = recoveredValue215;
                     java.lang.String[] recoveredValue217 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                     com.spire.presentation.packages.sprydr recoveredValue218 = ((com.spire.presentation.packages.spradr)(recoveredValue216)).spr_u00AC__u253C_();
                     int recoveredValue219 = ((com.spire.presentation.packages.sprydr)(recoveredValue218)).spr_u2540_();
                     java.lang.String recoveredValue220 = recoveredValue217[recoveredValue219];
                     com.spire.presentation.packages.sprhfr recoveredValue221 = ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u25A1__u253B_((java.lang.String)(recoveredValue220), (java.lang.String)(recoveredValue3));
                     com.spire.presentation.packages.sprhfr recoveredValue222 = recoveredValue221;
                     int[] recoveredValue223 = com.spire.presentation.packages.spruer.spr_u203C_;
                     com.spire.presentation.packages.sprydr recoveredValue224 = ((com.spire.presentation.packages.spradr)(recoveredValue216)).spr_u00AC__u253C_();
                     int recoveredValue225 = ((com.spire.presentation.packages.sprydr)(recoveredValue224)).ordinal();
                     int recoveredValue226 = recoveredValue223[recoveredValue225];
                     switch ((int)(recoveredValue226)) {
                        case 1: case 2: case 3: case 4: case 5: {
                        continue looprecoveredValue212;
                        }
                        case 6: case 7: {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprhfr recoveredValue227 = (com.spire.presentation.packages.sprhfr)(recoveredValue222);
                           looprecoveredValue228: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue229 = (com.spire.presentation.packages.sprhfr)(recoveredValue227);
                                 recoveredValue227 = recoveredValue229;
                                 continue looprecoveredValue228;
                              } else {
                                 java.lang.String recoveredValue230 = "val";
                                 java.lang.String recoveredValue231 = "";
                                 float recoveredValue232 = ((com.spire.presentation.packages.spradr)(recoveredValue216)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue227)).spr_u250A__u253B_((java.lang.String)(recoveredValue230), (java.lang.String)(recoveredValue231), (float)(recoveredValue232));
                                 continue looprecoveredValue212;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue233 = "val";
                           java.lang.String recoveredValue234 = "";
                           float recoveredValue235 = ((com.spire.presentation.packages.spradr)(recoveredValue216)).spr_u322D__u20DF__u224B_();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue222)).spr_u250A__u253B_((java.lang.String)(recoveredValue233), (java.lang.String)(recoveredValue234), (float)(recoveredValue235));
                           continue looprecoveredValue212;
                        }
                        }
                        default: {
                        java.lang.String recoveredValue236 = "val";
                        java.lang.String recoveredValue237 = "";
                        float recoveredValue238 = ((com.spire.presentation.packages.spradr)(recoveredValue216)).spr_u322D__u20DF__u224B_();
                        float recoveredValue239 = (recoveredValue238 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue222)).spr_u258D__u253A_((java.lang.String)(recoveredValue236), (java.lang.String)(recoveredValue237), (float)(recoveredValue239));
                        continue looprecoveredValue212;
                        }
                     }
                  }
               }
               }
               case 5: {
               com.spire.presentation.packages.sprvqz recoveredValue240 = com.spire.presentation.drawing.ColorFormat.spr_u2026_;
               java.lang.String recoveredValue241 = "val";
               java.lang.String recoveredValue242 = "";
               int recoveredValue243 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue240), (java.lang.String)(recoveredValue241), (java.lang.String)(recoveredValue242), (int)(recoveredValue243));
               com.spire.presentation.packages.spricr recoveredValue244 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
               java.util.Iterator recoveredValue245 = ((java.lang.Iterable)(recoveredValue244)).iterator();
               java.util.Iterator recoveredValue246 = recoveredValue245;
               looprecoveredValue247: while (true) {
                  boolean recoveredValue248 = ((java.util.Iterator)(recoveredValue246)).hasNext();
                  if ((recoveredValue248 ? 1 : 0) == 0) {
                     return (com.spire.presentation.packages.sprhfr)(arg0);
                  } else {
                     java.lang.Object recoveredValue249 = ((java.util.Iterator)(recoveredValue246)).next();
                     com.spire.presentation.packages.spradr recoveredValue250 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue249));
                     com.spire.presentation.packages.spradr recoveredValue251 = recoveredValue250;
                     java.lang.String[] recoveredValue252 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                     com.spire.presentation.packages.sprydr recoveredValue253 = ((com.spire.presentation.packages.spradr)(recoveredValue251)).spr_u00AC__u253C_();
                     int recoveredValue254 = ((com.spire.presentation.packages.sprydr)(recoveredValue253)).spr_u2540_();
                     java.lang.String recoveredValue255 = recoveredValue252[recoveredValue254];
                     com.spire.presentation.packages.sprhfr recoveredValue256 = ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u25A1__u253B_((java.lang.String)(recoveredValue255), (java.lang.String)(recoveredValue3));
                     com.spire.presentation.packages.sprhfr recoveredValue257 = recoveredValue256;
                     int[] recoveredValue258 = com.spire.presentation.packages.spruer.spr_u203C_;
                     com.spire.presentation.packages.sprydr recoveredValue259 = ((com.spire.presentation.packages.spradr)(recoveredValue251)).spr_u00AC__u253C_();
                     int recoveredValue260 = ((com.spire.presentation.packages.sprydr)(recoveredValue259)).ordinal();
                     int recoveredValue261 = recoveredValue258[recoveredValue260];
                     switch ((int)(recoveredValue261)) {
                        case 1: case 2: case 3: case 4: case 5: {
                        continue looprecoveredValue247;
                        }
                        case 6: case 7: {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprhfr recoveredValue262 = (com.spire.presentation.packages.sprhfr)(recoveredValue257);
                           looprecoveredValue263: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue264 = (com.spire.presentation.packages.sprhfr)(recoveredValue262);
                                 recoveredValue262 = recoveredValue264;
                                 continue looprecoveredValue263;
                              } else {
                                 java.lang.String recoveredValue265 = "val";
                                 java.lang.String recoveredValue266 = "";
                                 float recoveredValue267 = ((com.spire.presentation.packages.spradr)(recoveredValue251)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue262)).spr_u250A__u253B_((java.lang.String)(recoveredValue265), (java.lang.String)(recoveredValue266), (float)(recoveredValue267));
                                 continue looprecoveredValue247;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue268 = "val";
                           java.lang.String recoveredValue269 = "";
                           float recoveredValue270 = ((com.spire.presentation.packages.spradr)(recoveredValue251)).spr_u322D__u20DF__u224B_();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue257)).spr_u250A__u253B_((java.lang.String)(recoveredValue268), (java.lang.String)(recoveredValue269), (float)(recoveredValue270));
                           continue looprecoveredValue247;
                        }
                        }
                        default: {
                        java.lang.String recoveredValue271 = "val";
                        java.lang.String recoveredValue272 = "";
                        float recoveredValue273 = ((com.spire.presentation.packages.spradr)(recoveredValue251)).spr_u322D__u20DF__u224B_();
                        float recoveredValue274 = (recoveredValue273 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue257)).spr_u258D__u253A_((java.lang.String)(recoveredValue271), (java.lang.String)(recoveredValue272), (float)(recoveredValue274));
                        continue looprecoveredValue247;
                        }
                     }
                  }
               }
               }
               case 6: {
               com.spire.presentation.packages.sprvqz recoveredValue275 = com.spire.presentation.drawing.ColorFormat.spr_u201D_;
               java.lang.String recoveredValue276 = "val";
               java.lang.String recoveredValue277 = "";
               int recoveredValue278 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue275), (java.lang.String)(recoveredValue276), (java.lang.String)(recoveredValue277), (int)(recoveredValue278));
               com.spire.presentation.packages.spricr recoveredValue279 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
               java.util.Iterator recoveredValue280 = ((java.lang.Iterable)(recoveredValue279)).iterator();
               java.util.Iterator recoveredValue281 = recoveredValue280;
               looprecoveredValue282: while (true) {
                  boolean recoveredValue283 = ((java.util.Iterator)(recoveredValue281)).hasNext();
                  if ((recoveredValue283 ? 1 : 0) == 0) {
                     return (com.spire.presentation.packages.sprhfr)(arg0);
                  } else {
                     java.lang.Object recoveredValue284 = ((java.util.Iterator)(recoveredValue281)).next();
                     com.spire.presentation.packages.spradr recoveredValue285 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue284));
                     com.spire.presentation.packages.spradr recoveredValue286 = recoveredValue285;
                     java.lang.String[] recoveredValue287 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                     com.spire.presentation.packages.sprydr recoveredValue288 = ((com.spire.presentation.packages.spradr)(recoveredValue286)).spr_u00AC__u253C_();
                     int recoveredValue289 = ((com.spire.presentation.packages.sprydr)(recoveredValue288)).spr_u2540_();
                     java.lang.String recoveredValue290 = recoveredValue287[recoveredValue289];
                     com.spire.presentation.packages.sprhfr recoveredValue291 = ((com.spire.presentation.packages.sprhfr)(recoveredValue24)).spr_u25A1__u253B_((java.lang.String)(recoveredValue290), (java.lang.String)(recoveredValue3));
                     com.spire.presentation.packages.sprhfr recoveredValue292 = recoveredValue291;
                     int[] recoveredValue293 = com.spire.presentation.packages.spruer.spr_u203C_;
                     com.spire.presentation.packages.sprydr recoveredValue294 = ((com.spire.presentation.packages.spradr)(recoveredValue286)).spr_u00AC__u253C_();
                     int recoveredValue295 = ((com.spire.presentation.packages.sprydr)(recoveredValue294)).ordinal();
                     int recoveredValue296 = recoveredValue293[recoveredValue295];
                     switch ((int)(recoveredValue296)) {
                        case 1: case 2: case 3: case 4: case 5: {
                        continue looprecoveredValue282;
                        }
                        case 6: case 7: {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprhfr recoveredValue297 = (com.spire.presentation.packages.sprhfr)(recoveredValue292);
                           looprecoveredValue298: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprhfr recoveredValue299 = (com.spire.presentation.packages.sprhfr)(recoveredValue297);
                                 recoveredValue297 = recoveredValue299;
                                 continue looprecoveredValue298;
                              } else {
                                 java.lang.String recoveredValue300 = "val";
                                 java.lang.String recoveredValue301 = "";
                                 float recoveredValue302 = ((com.spire.presentation.packages.spradr)(recoveredValue286)).spr_u322D__u20DF__u224B_();
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue297)).spr_u250A__u253B_((java.lang.String)(recoveredValue300), (java.lang.String)(recoveredValue301), (float)(recoveredValue302));
                                 continue looprecoveredValue282;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue303 = "val";
                           java.lang.String recoveredValue304 = "";
                           float recoveredValue305 = ((com.spire.presentation.packages.spradr)(recoveredValue286)).spr_u322D__u20DF__u224B_();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue292)).spr_u250A__u253B_((java.lang.String)(recoveredValue303), (java.lang.String)(recoveredValue304), (float)(recoveredValue305));
                           continue looprecoveredValue282;
                        }
                        }
                        default: {
                        java.lang.String recoveredValue306 = "val";
                        java.lang.String recoveredValue307 = "";
                        float recoveredValue308 = ((com.spire.presentation.packages.spradr)(recoveredValue286)).spr_u322D__u20DF__u224B_();
                        float recoveredValue309 = (recoveredValue308 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue292)).spr_u258D__u253A_((java.lang.String)(recoveredValue306), (java.lang.String)(recoveredValue307), (float)(recoveredValue309));
                        continue looprecoveredValue282;
                        }
                     }
                  }
               }
               }
            }
         }
      } else {
         if ((arg2 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprhfr recoveredValue310 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u21AE__u253B_((java.lang.String)(arg1), (java.lang.String)(arg1), (java.lang.String)(recoveredValue3));
            com.spire.presentation.packages.sprhfr recoveredValue311 = recoveredValue310;
            java.lang.Object recoveredValue312 = null;
            com.spire.presentation.packages.sprgfr recoveredValue313 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
            int recoveredValue314 = ((com.spire.presentation.packages.sprgfr)(recoveredValue313)).spr_u2540_();
            com.spire.presentation.packages.sprgfr recoveredValue315 = com.spire.presentation.packages.sprgfr.spr_u203C_;
            int recoveredValue316 = ((com.spire.presentation.packages.sprgfr)(recoveredValue315)).spr_u2540_();
            java.lang.String recoveredValue330;
            joinrecoveredValue317: {
      if (recoveredValue314 < recoveredValue316) {
               recoveredValue330 = (java.lang.String)((java.lang.String)(recoveredValue312));
               break joinrecoveredValue317;
            } else {
               com.spire.presentation.packages.sprgfr recoveredValue319 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
               int recoveredValue320 = ((com.spire.presentation.packages.sprgfr)(recoveredValue319)).spr_u2540_();
               com.spire.presentation.packages.sprgfr recoveredValue321 = com.spire.presentation.packages.sprgfr.spr_u00A9_;
               int recoveredValue322 = ((com.spire.presentation.packages.sprgfr)(recoveredValue321)).spr_u2540_();
               if (recoveredValue320 > recoveredValue322) {
                  recoveredValue330 = (java.lang.String)((java.lang.String)(recoveredValue312));
                  break joinrecoveredValue317;
               } else {
                  java.lang.String[] recoveredValue324 = com.spire.presentation.drawing.ColorFormat.spr_u00A9_;
                  com.spire.presentation.packages.sprgfr recoveredValue325 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
                  int recoveredValue326 = ((com.spire.presentation.packages.sprgfr)(recoveredValue325)).spr_u2540_();
                  java.lang.String recoveredValue327 = recoveredValue324[recoveredValue326];
                  java.lang.String recoveredValue328 = recoveredValue327;
                  recoveredValue330 = (java.lang.String)(recoveredValue328);
                  break joinrecoveredValue317;
               }
            }
            }
            if (recoveredValue330 == null) {
               return (com.spire.presentation.packages.sprhfr)(recoveredValue311);
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue331 = ((com.spire.presentation.packages.sprhfr)(recoveredValue311)).spr_u25A1__u253B_((java.lang.String)(recoveredValue330), (java.lang.String)(recoveredValue3));
               com.spire.presentation.packages.sprhfr recoveredValue332 = recoveredValue331;
               int[] recoveredValue333 = com.spire.presentation.packages.spruer.spr_u201D_;
               com.spire.presentation.packages.sprgfr recoveredValue334 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
               int recoveredValue335 = ((com.spire.presentation.packages.sprgfr)(recoveredValue334)).ordinal();
               int recoveredValue336 = recoveredValue333[recoveredValue335];
               switch ((int)(recoveredValue336)) {
                  case 1: default: {
                  float recoveredValue337 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  double recoveredValue338 = (double)(recoveredValue337);
                  double recoveredValue339 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue338));
                  long recoveredValue340 = (long)(recoveredValue339);
                  long recoveredValue341 = (recoveredValue340 << 16);
                  long recoveredValue342 = (recoveredValue341 & 4294967295L);
                  float recoveredValue343 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
                  double recoveredValue344 = (double)(recoveredValue343);
                  double recoveredValue345 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue344));
                  long recoveredValue346 = (long)(recoveredValue345);
                  long recoveredValue347 = (recoveredValue346 << 8);
                  long recoveredValue348 = (recoveredValue347 & 4294967295L);
                  long recoveredValue349 = (recoveredValue342 + recoveredValue348);
                  float recoveredValue350 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
                  double recoveredValue351 = (double)(recoveredValue350);
                  double recoveredValue352 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue351));
                  long recoveredValue353 = (long)(recoveredValue352);
                  long recoveredValue354 = (recoveredValue353 & 4294967295L);
                  long recoveredValue355 = (recoveredValue349 + recoveredValue354);
                  long recoveredValue356 = recoveredValue355;
                  java.lang.String recoveredValue357 = "val";
                  java.lang.String recoveredValue358 = "";
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u2585__u253A_((java.lang.String)(recoveredValue357), (java.lang.String)(recoveredValue358), (long)(recoveredValue356));
                  com.spire.presentation.packages.spricr recoveredValue359 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue360 = ((java.lang.Iterable)(recoveredValue359)).iterator();
                  java.util.Iterator recoveredValue361 = recoveredValue360;
                  looprecoveredValue362: while (true) {
                     boolean recoveredValue363 = ((java.util.Iterator)(recoveredValue361)).hasNext();
                     if ((recoveredValue363 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue311);
                     } else {
                        java.lang.Object recoveredValue364 = ((java.util.Iterator)(recoveredValue361)).next();
                        com.spire.presentation.packages.spradr recoveredValue365 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue364));
                        com.spire.presentation.packages.spradr recoveredValue366 = recoveredValue365;
                        java.lang.String[] recoveredValue367 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue368 = ((com.spire.presentation.packages.spradr)(recoveredValue366)).spr_u00AC__u253C_();
                        int recoveredValue369 = ((com.spire.presentation.packages.sprydr)(recoveredValue368)).spr_u2540_();
                        java.lang.String recoveredValue370 = recoveredValue367[recoveredValue369];
                        com.spire.presentation.packages.sprhfr recoveredValue371 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue370), (java.lang.String)(recoveredValue3));
                        com.spire.presentation.packages.sprhfr recoveredValue372 = recoveredValue371;
                        int[] recoveredValue373 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue374 = ((com.spire.presentation.packages.spradr)(recoveredValue366)).spr_u00AC__u253C_();
                        int recoveredValue375 = ((com.spire.presentation.packages.sprydr)(recoveredValue374)).ordinal();
                        int recoveredValue376 = recoveredValue373[recoveredValue375];
                        switch ((int)(recoveredValue376)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue362;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue377 = (com.spire.presentation.packages.sprhfr)(recoveredValue372);
                              looprecoveredValue378: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue379 = (com.spire.presentation.packages.sprhfr)(recoveredValue377);
                                    recoveredValue377 = recoveredValue379;
                                    continue looprecoveredValue378;
                                 } else {
                                    java.lang.String recoveredValue380 = "val";
                                    java.lang.String recoveredValue381 = "";
                                    float recoveredValue382 = ((com.spire.presentation.packages.spradr)(recoveredValue366)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue377)).spr_u250A__u253B_((java.lang.String)(recoveredValue380), (java.lang.String)(recoveredValue381), (float)(recoveredValue382));
                                    continue looprecoveredValue362;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue383 = "val";
                              java.lang.String recoveredValue384 = "";
                              float recoveredValue385 = ((com.spire.presentation.packages.spradr)(recoveredValue366)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue372)).spr_u250A__u253B_((java.lang.String)(recoveredValue383), (java.lang.String)(recoveredValue384), (float)(recoveredValue385));
                              continue looprecoveredValue362;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue386 = "val";
                           java.lang.String recoveredValue387 = "";
                           float recoveredValue388 = ((com.spire.presentation.packages.spradr)(recoveredValue366)).spr_u322D__u20DF__u224B_();
                           float recoveredValue389 = (recoveredValue388 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue372)).spr_u258D__u253A_((java.lang.String)(recoveredValue386), (java.lang.String)(recoveredValue387), (float)(recoveredValue389));
                           continue looprecoveredValue362;
                           }
                        }
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.drawing.ColorFormat recoveredValue390 = (com.spire.presentation.drawing.ColorFormat)(this);
                  looprecoveredValue391: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.drawing.ColorFormat recoveredValue392 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue390);
                        recoveredValue390 = recoveredValue392;
                        continue looprecoveredValue391;
                     } else {
                        float recoveredValue393 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue390)).spr_u201C_;
                        float recoveredValue394 = recoveredValue393;
                        float recoveredValue395 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue390)).spr_u2031_;
                        float recoveredValue396 = recoveredValue395;
                        float recoveredValue397 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue390)).spr_u203B_;
                        float recoveredValue398 = recoveredValue397;
                        float[] recoveredValue399 = new float[1];
                        recoveredValue399[0] = recoveredValue394;
                        float[] recoveredValue400 = recoveredValue399;
                        float[] recoveredValue401 = new float[1];
                        recoveredValue401[0] = recoveredValue396;
                        float[] recoveredValue402 = recoveredValue401;
                        float[] recoveredValue403 = new float[1];
                        recoveredValue403[0] = recoveredValue398;
                        float[] recoveredValue404 = recoveredValue403;
                        com.spire.presentation.packages.spradr.spr_u250D__u253B_((float[])(recoveredValue400), (float[])(recoveredValue402), (float[])(recoveredValue404));
                        float recoveredValue405 = recoveredValue400[0];
                        float recoveredValue406 = recoveredValue405;
                        float recoveredValue407 = recoveredValue402[0];
                        float recoveredValue408 = recoveredValue407;
                        float recoveredValue409 = recoveredValue403[0];
                        float recoveredValue410 = recoveredValue409;
                        java.lang.String recoveredValue411 = "b";
                        java.lang.String recoveredValue412 = "g";
                        java.lang.String recoveredValue413 = "r";
                        java.lang.String recoveredValue414 = "";
                        float recoveredValue415 = (recoveredValue406 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u258D__u253A_((java.lang.String)(recoveredValue413), (java.lang.String)(recoveredValue414), (float)(recoveredValue415));
                        java.lang.String recoveredValue416 = "";
                        float recoveredValue417 = (recoveredValue408 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u258D__u253A_((java.lang.String)(recoveredValue412), (java.lang.String)(recoveredValue416), (float)(recoveredValue417));
                        java.lang.String recoveredValue418 = "";
                        float recoveredValue419 = (recoveredValue408 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u258D__u253A_((java.lang.String)(recoveredValue411), (java.lang.String)(recoveredValue418), (float)(recoveredValue419));
                        com.spire.presentation.packages.spricr recoveredValue420 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue390)).spr_u2021_;
                        java.util.Iterator recoveredValue421 = ((java.lang.Iterable)(recoveredValue420)).iterator();
                        java.util.Iterator recoveredValue422 = recoveredValue421;
                        looprecoveredValue423: while (true) {
                           boolean recoveredValue424 = ((java.util.Iterator)(recoveredValue422)).hasNext();
                           if ((recoveredValue424 ? 1 : 0) == 0) {
                              return (com.spire.presentation.packages.sprhfr)(recoveredValue311);
                           } else {
                              java.lang.Object recoveredValue425 = ((java.util.Iterator)(recoveredValue422)).next();
                              com.spire.presentation.packages.spradr recoveredValue426 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue425));
                              com.spire.presentation.packages.spradr recoveredValue427 = recoveredValue426;
                              java.lang.String[] recoveredValue428 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                              com.spire.presentation.packages.sprydr recoveredValue429 = ((com.spire.presentation.packages.spradr)(recoveredValue427)).spr_u00AC__u253C_();
                              int recoveredValue430 = ((com.spire.presentation.packages.sprydr)(recoveredValue429)).spr_u2540_();
                              java.lang.String recoveredValue431 = recoveredValue428[recoveredValue430];
                              com.spire.presentation.packages.sprhfr recoveredValue432 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue431), (java.lang.String)(recoveredValue3));
                              com.spire.presentation.packages.sprhfr recoveredValue433 = recoveredValue432;
                              int[] recoveredValue434 = com.spire.presentation.packages.spruer.spr_u203C_;
                              com.spire.presentation.packages.sprydr recoveredValue435 = ((com.spire.presentation.packages.spradr)(recoveredValue427)).spr_u00AC__u253C_();
                              int recoveredValue436 = ((com.spire.presentation.packages.sprydr)(recoveredValue435)).ordinal();
                              int recoveredValue437 = recoveredValue434[recoveredValue436];
                              switch ((int)(recoveredValue437)) {
                                 case 1: case 2: case 3: case 4: case 5: {
                                 continue looprecoveredValue423;
                                 }
                                 case 6: case 7: {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue438 = (com.spire.presentation.packages.sprhfr)(recoveredValue433);
                                    looprecoveredValue439: while (true) {
                                       if (0 != 0) {
                                          com.spire.presentation.packages.sprhfr recoveredValue440 = (com.spire.presentation.packages.sprhfr)(recoveredValue438);
                                          recoveredValue438 = recoveredValue440;
                                          continue looprecoveredValue439;
                                       } else {
                                          java.lang.String recoveredValue441 = "val";
                                          java.lang.String recoveredValue442 = "";
                                          float recoveredValue443 = ((com.spire.presentation.packages.spradr)(recoveredValue427)).spr_u322D__u20DF__u224B_();
                                          ((com.spire.presentation.packages.sprhfr)(recoveredValue438)).spr_u250A__u253B_((java.lang.String)(recoveredValue441), (java.lang.String)(recoveredValue442), (float)(recoveredValue443));
                                          continue looprecoveredValue423;
                                       }
                                    }
                                 } else {
                                    java.lang.String recoveredValue444 = "val";
                                    java.lang.String recoveredValue445 = "";
                                    float recoveredValue446 = ((com.spire.presentation.packages.spradr)(recoveredValue427)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue433)).spr_u250A__u253B_((java.lang.String)(recoveredValue444), (java.lang.String)(recoveredValue445), (float)(recoveredValue446));
                                    continue looprecoveredValue423;
                                 }
                                 }
                                 default: {
                                 java.lang.String recoveredValue447 = "val";
                                 java.lang.String recoveredValue448 = "";
                                 float recoveredValue449 = ((com.spire.presentation.packages.spradr)(recoveredValue427)).spr_u322D__u20DF__u224B_();
                                 float recoveredValue450 = (recoveredValue449 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue433)).spr_u258D__u253A_((java.lang.String)(recoveredValue447), (java.lang.String)(recoveredValue448), (float)(recoveredValue450));
                                 continue looprecoveredValue423;
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
                  case 3: {
                  float recoveredValue451 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  float recoveredValue452 = (recoveredValue451 % 360.0F);
                  ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue452;
                  float recoveredValue453 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  int recoveredValue454 = (recoveredValue453 < 0.0F ? -1 : recoveredValue453 == 0.0F ? 0 : 1);
                  joinrecoveredValue455: {
            if (recoveredValue454 >= 0) {
                     
                     break joinrecoveredValue455;
                  } else {
                     float recoveredValue457 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                     float recoveredValue458 = (recoveredValue457 + 360.0F);
                     ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue458;
                     
                     break joinrecoveredValue455;
                  }
                  }
                  java.lang.String recoveredValue460 = "lum";
                  java.lang.String recoveredValue461 = "sat";
                  java.lang.String recoveredValue462 = "hue";
                  java.lang.String recoveredValue463 = "";
                  float recoveredValue464 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u250A__u253B_((java.lang.String)(recoveredValue462), (java.lang.String)(recoveredValue463), (float)(recoveredValue464));
                  java.lang.String recoveredValue465 = "";
                  float recoveredValue466 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
                  float recoveredValue467 = (recoveredValue466 * 100.0F);
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u258D__u253A_((java.lang.String)(recoveredValue461), (java.lang.String)(recoveredValue465), (float)(recoveredValue467));
                  java.lang.String recoveredValue468 = "";
                  float recoveredValue469 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
                  float recoveredValue470 = (recoveredValue469 * 100.0F);
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u258D__u253A_((java.lang.String)(recoveredValue460), (java.lang.String)(recoveredValue468), (float)(recoveredValue470));
                  com.spire.presentation.packages.spricr recoveredValue471 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue472 = ((java.lang.Iterable)(recoveredValue471)).iterator();
                  java.util.Iterator recoveredValue473 = recoveredValue472;
                  looprecoveredValue474: while (true) {
                     boolean recoveredValue475 = ((java.util.Iterator)(recoveredValue473)).hasNext();
                     if ((recoveredValue475 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue311);
                     } else {
                        java.lang.Object recoveredValue476 = ((java.util.Iterator)(recoveredValue473)).next();
                        com.spire.presentation.packages.spradr recoveredValue477 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue476));
                        com.spire.presentation.packages.spradr recoveredValue478 = recoveredValue477;
                        java.lang.String[] recoveredValue479 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue480 = ((com.spire.presentation.packages.spradr)(recoveredValue478)).spr_u00AC__u253C_();
                        int recoveredValue481 = ((com.spire.presentation.packages.sprydr)(recoveredValue480)).spr_u2540_();
                        java.lang.String recoveredValue482 = recoveredValue479[recoveredValue481];
                        com.spire.presentation.packages.sprhfr recoveredValue483 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue482), (java.lang.String)(recoveredValue3));
                        com.spire.presentation.packages.sprhfr recoveredValue484 = recoveredValue483;
                        int[] recoveredValue485 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue486 = ((com.spire.presentation.packages.spradr)(recoveredValue478)).spr_u00AC__u253C_();
                        int recoveredValue487 = ((com.spire.presentation.packages.sprydr)(recoveredValue486)).ordinal();
                        int recoveredValue488 = recoveredValue485[recoveredValue487];
                        switch ((int)(recoveredValue488)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue474;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue489 = (com.spire.presentation.packages.sprhfr)(recoveredValue484);
                              looprecoveredValue490: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue491 = (com.spire.presentation.packages.sprhfr)(recoveredValue489);
                                    recoveredValue489 = recoveredValue491;
                                    continue looprecoveredValue490;
                                 } else {
                                    java.lang.String recoveredValue492 = "val";
                                    java.lang.String recoveredValue493 = "";
                                    float recoveredValue494 = ((com.spire.presentation.packages.spradr)(recoveredValue478)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue489)).spr_u250A__u253B_((java.lang.String)(recoveredValue492), (java.lang.String)(recoveredValue493), (float)(recoveredValue494));
                                    continue looprecoveredValue474;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue495 = "val";
                              java.lang.String recoveredValue496 = "";
                              float recoveredValue497 = ((com.spire.presentation.packages.spradr)(recoveredValue478)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue484)).spr_u250A__u253B_((java.lang.String)(recoveredValue495), (java.lang.String)(recoveredValue496), (float)(recoveredValue497));
                              continue looprecoveredValue474;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue498 = "val";
                           java.lang.String recoveredValue499 = "";
                           float recoveredValue500 = ((com.spire.presentation.packages.spradr)(recoveredValue478)).spr_u322D__u20DF__u224B_();
                           float recoveredValue501 = (recoveredValue500 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue484)).spr_u258D__u253A_((java.lang.String)(recoveredValue498), (java.lang.String)(recoveredValue499), (float)(recoveredValue501));
                           continue looprecoveredValue474;
                           }
                        }
                     }
                  }
                  }
                  case 4: {
                  com.spire.presentation.packages.sprvqz recoveredValue502 = com.spire.presentation.drawing.ColorFormat.spr_u2022_;
                  java.lang.String recoveredValue503 = "val";
                  java.lang.String recoveredValue504 = "";
                  com.spire.presentation.SystemColorType recoveredValue505 = ((com.spire.presentation.drawing.ColorFormat)(this)).getSystemColor();
                  int recoveredValue506 = ((com.spire.presentation.SystemColorType)(recoveredValue505)).getValue();
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue502), (java.lang.String)(recoveredValue503), (java.lang.String)(recoveredValue504), (int)(recoveredValue506));
                  int recoveredValue507 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  int recoveredValue508 = (recoveredValue507 & 128);
                  joinrecoveredValue509: {
            if (recoveredValue508 == 0) {
                     
                     break joinrecoveredValue509;
                  } else {
                     java.lang.String recoveredValue511 = "lastClr";
                     java.lang.String recoveredValue512 = "";
                     int recoveredValue513 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                     long recoveredValue514 = (long)(recoveredValue513);
                     long recoveredValue515 = (recoveredValue514 >> 8);
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u2585__u253A_((java.lang.String)(recoveredValue511), (java.lang.String)(recoveredValue512), (long)(recoveredValue515));
                     
                     break joinrecoveredValue509;
                  }
                  }
                  com.spire.presentation.packages.spricr recoveredValue517 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue518 = ((java.lang.Iterable)(recoveredValue517)).iterator();
                  java.util.Iterator recoveredValue519 = recoveredValue518;
                  looprecoveredValue520: while (true) {
                     boolean recoveredValue521 = ((java.util.Iterator)(recoveredValue519)).hasNext();
                     if ((recoveredValue521 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue311);
                     } else {
                        java.lang.Object recoveredValue522 = ((java.util.Iterator)(recoveredValue519)).next();
                        com.spire.presentation.packages.spradr recoveredValue523 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue522));
                        com.spire.presentation.packages.spradr recoveredValue524 = recoveredValue523;
                        java.lang.String[] recoveredValue525 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue526 = ((com.spire.presentation.packages.spradr)(recoveredValue524)).spr_u00AC__u253C_();
                        int recoveredValue527 = ((com.spire.presentation.packages.sprydr)(recoveredValue526)).spr_u2540_();
                        java.lang.String recoveredValue528 = recoveredValue525[recoveredValue527];
                        com.spire.presentation.packages.sprhfr recoveredValue529 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue528), (java.lang.String)(recoveredValue3));
                        com.spire.presentation.packages.sprhfr recoveredValue530 = recoveredValue529;
                        int[] recoveredValue531 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue532 = ((com.spire.presentation.packages.spradr)(recoveredValue524)).spr_u00AC__u253C_();
                        int recoveredValue533 = ((com.spire.presentation.packages.sprydr)(recoveredValue532)).ordinal();
                        int recoveredValue534 = recoveredValue531[recoveredValue533];
                        switch ((int)(recoveredValue534)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue520;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue535 = (com.spire.presentation.packages.sprhfr)(recoveredValue530);
                              looprecoveredValue536: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue537 = (com.spire.presentation.packages.sprhfr)(recoveredValue535);
                                    recoveredValue535 = recoveredValue537;
                                    continue looprecoveredValue536;
                                 } else {
                                    java.lang.String recoveredValue538 = "val";
                                    java.lang.String recoveredValue539 = "";
                                    float recoveredValue540 = ((com.spire.presentation.packages.spradr)(recoveredValue524)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue535)).spr_u250A__u253B_((java.lang.String)(recoveredValue538), (java.lang.String)(recoveredValue539), (float)(recoveredValue540));
                                    continue looprecoveredValue520;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue541 = "val";
                              java.lang.String recoveredValue542 = "";
                              float recoveredValue543 = ((com.spire.presentation.packages.spradr)(recoveredValue524)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue530)).spr_u250A__u253B_((java.lang.String)(recoveredValue541), (java.lang.String)(recoveredValue542), (float)(recoveredValue543));
                              continue looprecoveredValue520;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue544 = "val";
                           java.lang.String recoveredValue545 = "";
                           float recoveredValue546 = ((com.spire.presentation.packages.spradr)(recoveredValue524)).spr_u322D__u20DF__u224B_();
                           float recoveredValue547 = (recoveredValue546 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue530)).spr_u258D__u253A_((java.lang.String)(recoveredValue544), (java.lang.String)(recoveredValue545), (float)(recoveredValue547));
                           continue looprecoveredValue520;
                           }
                        }
                     }
                  }
                  }
                  case 5: {
                  com.spire.presentation.packages.sprvqz recoveredValue548 = com.spire.presentation.drawing.ColorFormat.spr_u2026_;
                  java.lang.String recoveredValue549 = "val";
                  java.lang.String recoveredValue550 = "";
                  int recoveredValue551 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue548), (java.lang.String)(recoveredValue549), (java.lang.String)(recoveredValue550), (int)(recoveredValue551));
                  com.spire.presentation.packages.spricr recoveredValue552 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue553 = ((java.lang.Iterable)(recoveredValue552)).iterator();
                  java.util.Iterator recoveredValue554 = recoveredValue553;
                  looprecoveredValue555: while (true) {
                     boolean recoveredValue556 = ((java.util.Iterator)(recoveredValue554)).hasNext();
                     if ((recoveredValue556 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue311);
                     } else {
                        java.lang.Object recoveredValue557 = ((java.util.Iterator)(recoveredValue554)).next();
                        com.spire.presentation.packages.spradr recoveredValue558 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue557));
                        com.spire.presentation.packages.spradr recoveredValue559 = recoveredValue558;
                        java.lang.String[] recoveredValue560 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue561 = ((com.spire.presentation.packages.spradr)(recoveredValue559)).spr_u00AC__u253C_();
                        int recoveredValue562 = ((com.spire.presentation.packages.sprydr)(recoveredValue561)).spr_u2540_();
                        java.lang.String recoveredValue563 = recoveredValue560[recoveredValue562];
                        com.spire.presentation.packages.sprhfr recoveredValue564 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue563), (java.lang.String)(recoveredValue3));
                        com.spire.presentation.packages.sprhfr recoveredValue565 = recoveredValue564;
                        int[] recoveredValue566 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue567 = ((com.spire.presentation.packages.spradr)(recoveredValue559)).spr_u00AC__u253C_();
                        int recoveredValue568 = ((com.spire.presentation.packages.sprydr)(recoveredValue567)).ordinal();
                        int recoveredValue569 = recoveredValue566[recoveredValue568];
                        switch ((int)(recoveredValue569)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue555;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue570 = (com.spire.presentation.packages.sprhfr)(recoveredValue565);
                              looprecoveredValue571: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue572 = (com.spire.presentation.packages.sprhfr)(recoveredValue570);
                                    recoveredValue570 = recoveredValue572;
                                    continue looprecoveredValue571;
                                 } else {
                                    java.lang.String recoveredValue573 = "val";
                                    java.lang.String recoveredValue574 = "";
                                    float recoveredValue575 = ((com.spire.presentation.packages.spradr)(recoveredValue559)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue570)).spr_u250A__u253B_((java.lang.String)(recoveredValue573), (java.lang.String)(recoveredValue574), (float)(recoveredValue575));
                                    continue looprecoveredValue555;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue576 = "val";
                              java.lang.String recoveredValue577 = "";
                              float recoveredValue578 = ((com.spire.presentation.packages.spradr)(recoveredValue559)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue565)).spr_u250A__u253B_((java.lang.String)(recoveredValue576), (java.lang.String)(recoveredValue577), (float)(recoveredValue578));
                              continue looprecoveredValue555;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue579 = "val";
                           java.lang.String recoveredValue580 = "";
                           float recoveredValue581 = ((com.spire.presentation.packages.spradr)(recoveredValue559)).spr_u322D__u20DF__u224B_();
                           float recoveredValue582 = (recoveredValue581 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue565)).spr_u258D__u253A_((java.lang.String)(recoveredValue579), (java.lang.String)(recoveredValue580), (float)(recoveredValue582));
                           continue looprecoveredValue555;
                           }
                        }
                     }
                  }
                  }
                  case 6: {
                  com.spire.presentation.packages.sprvqz recoveredValue583 = com.spire.presentation.drawing.ColorFormat.spr_u201D_;
                  java.lang.String recoveredValue584 = "val";
                  java.lang.String recoveredValue585 = "";
                  int recoveredValue586 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue583), (java.lang.String)(recoveredValue584), (java.lang.String)(recoveredValue585), (int)(recoveredValue586));
                  com.spire.presentation.packages.spricr recoveredValue587 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue588 = ((java.lang.Iterable)(recoveredValue587)).iterator();
                  java.util.Iterator recoveredValue589 = recoveredValue588;
                  looprecoveredValue590: while (true) {
                     boolean recoveredValue591 = ((java.util.Iterator)(recoveredValue589)).hasNext();
                     if ((recoveredValue591 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue311);
                     } else {
                        java.lang.Object recoveredValue592 = ((java.util.Iterator)(recoveredValue589)).next();
                        com.spire.presentation.packages.spradr recoveredValue593 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue592));
                        com.spire.presentation.packages.spradr recoveredValue594 = recoveredValue593;
                        java.lang.String[] recoveredValue595 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue596 = ((com.spire.presentation.packages.spradr)(recoveredValue594)).spr_u00AC__u253C_();
                        int recoveredValue597 = ((com.spire.presentation.packages.sprydr)(recoveredValue596)).spr_u2540_();
                        java.lang.String recoveredValue598 = recoveredValue595[recoveredValue597];
                        com.spire.presentation.packages.sprhfr recoveredValue599 = ((com.spire.presentation.packages.sprhfr)(recoveredValue332)).spr_u25A1__u253B_((java.lang.String)(recoveredValue598), (java.lang.String)(recoveredValue3));
                        com.spire.presentation.packages.sprhfr recoveredValue600 = recoveredValue599;
                        int[] recoveredValue601 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue602 = ((com.spire.presentation.packages.spradr)(recoveredValue594)).spr_u00AC__u253C_();
                        int recoveredValue603 = ((com.spire.presentation.packages.sprydr)(recoveredValue602)).ordinal();
                        int recoveredValue604 = recoveredValue601[recoveredValue603];
                        switch ((int)(recoveredValue604)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue590;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue605 = (com.spire.presentation.packages.sprhfr)(recoveredValue600);
                              looprecoveredValue606: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue607 = (com.spire.presentation.packages.sprhfr)(recoveredValue605);
                                    recoveredValue605 = recoveredValue607;
                                    continue looprecoveredValue606;
                                 } else {
                                    java.lang.String recoveredValue608 = "val";
                                    java.lang.String recoveredValue609 = "";
                                    float recoveredValue610 = ((com.spire.presentation.packages.spradr)(recoveredValue594)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue605)).spr_u250A__u253B_((java.lang.String)(recoveredValue608), (java.lang.String)(recoveredValue609), (float)(recoveredValue610));
                                    continue looprecoveredValue590;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue611 = "val";
                              java.lang.String recoveredValue612 = "";
                              float recoveredValue613 = ((com.spire.presentation.packages.spradr)(recoveredValue594)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue600)).spr_u250A__u253B_((java.lang.String)(recoveredValue611), (java.lang.String)(recoveredValue612), (float)(recoveredValue613));
                              continue looprecoveredValue590;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue614 = "val";
                           java.lang.String recoveredValue615 = "";
                           float recoveredValue616 = ((com.spire.presentation.packages.spradr)(recoveredValue594)).spr_u322D__u20DF__u224B_();
                           float recoveredValue617 = (recoveredValue616 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue600)).spr_u258D__u253A_((java.lang.String)(recoveredValue614), (java.lang.String)(recoveredValue615), (float)(recoveredValue617));
                           continue looprecoveredValue590;
                           }
                        }
                     }
                  }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprgfr recoveredValue618 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
            com.spire.presentation.packages.sprgfr recoveredValue619 = com.spire.presentation.packages.sprgfr.spr_u2018_;
            if (!(((java.lang.Object)(recoveredValue618)) != ((java.lang.Object)(recoveredValue619)))) {
               ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u00AC__u253B_((java.lang.String)(arg1), (java.lang.String)(recoveredValue3));
               return (com.spire.presentation.packages.sprhfr)(null);
            }
            com.spire.presentation.packages.sprhfr recoveredValue620 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u21AE__u253B_((java.lang.String)(arg1), (java.lang.String)(arg1), (java.lang.String)(recoveredValue3));
            com.spire.presentation.packages.sprhfr recoveredValue621 = recoveredValue620;
            java.lang.Object recoveredValue622 = null;
            com.spire.presentation.packages.sprgfr recoveredValue623 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
            int recoveredValue624 = ((com.spire.presentation.packages.sprgfr)(recoveredValue623)).spr_u2540_();
            com.spire.presentation.packages.sprgfr recoveredValue625 = com.spire.presentation.packages.sprgfr.spr_u203C_;
            int recoveredValue626 = ((com.spire.presentation.packages.sprgfr)(recoveredValue625)).spr_u2540_();
            java.lang.String recoveredValue640;
            joinrecoveredValue627: {
      if (recoveredValue624 < recoveredValue626) {
               recoveredValue640 = (java.lang.String)((java.lang.String)(recoveredValue622));
               break joinrecoveredValue627;
            } else {
               com.spire.presentation.packages.sprgfr recoveredValue629 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
               int recoveredValue630 = ((com.spire.presentation.packages.sprgfr)(recoveredValue629)).spr_u2540_();
               com.spire.presentation.packages.sprgfr recoveredValue631 = com.spire.presentation.packages.sprgfr.spr_u00A9_;
               int recoveredValue632 = ((com.spire.presentation.packages.sprgfr)(recoveredValue631)).spr_u2540_();
               if (recoveredValue630 > recoveredValue632) {
                  recoveredValue640 = (java.lang.String)((java.lang.String)(recoveredValue622));
                  break joinrecoveredValue627;
               } else {
                  java.lang.String[] recoveredValue634 = com.spire.presentation.drawing.ColorFormat.spr_u00A9_;
                  com.spire.presentation.packages.sprgfr recoveredValue635 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
                  int recoveredValue636 = ((com.spire.presentation.packages.sprgfr)(recoveredValue635)).spr_u2540_();
                  java.lang.String recoveredValue637 = recoveredValue634[recoveredValue636];
                  java.lang.String recoveredValue638 = recoveredValue637;
                  recoveredValue640 = (java.lang.String)(recoveredValue638);
                  break joinrecoveredValue627;
               }
            }
            }
            if (recoveredValue640 == null) {
               return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue641 = ((com.spire.presentation.packages.sprhfr)(recoveredValue621)).spr_u25A1__u253B_((java.lang.String)(recoveredValue640), (java.lang.String)(recoveredValue3));
               com.spire.presentation.packages.sprhfr recoveredValue642 = recoveredValue641;
               int[] recoveredValue643 = com.spire.presentation.packages.spruer.spr_u201D_;
               com.spire.presentation.packages.sprgfr recoveredValue644 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2522__u2547_();
               int recoveredValue645 = ((com.spire.presentation.packages.sprgfr)(recoveredValue644)).ordinal();
               int recoveredValue646 = recoveredValue643[recoveredValue645];
               switch ((int)(recoveredValue646)) {
                  case 1: default: {
                  float recoveredValue647 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  double recoveredValue648 = (double)(recoveredValue647);
                  double recoveredValue649 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue648));
                  long recoveredValue650 = (long)(recoveredValue649);
                  long recoveredValue651 = (recoveredValue650 << 16);
                  long recoveredValue652 = (recoveredValue651 & 4294967295L);
                  float recoveredValue653 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
                  double recoveredValue654 = (double)(recoveredValue653);
                  double recoveredValue655 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue654));
                  long recoveredValue656 = (long)(recoveredValue655);
                  long recoveredValue657 = (recoveredValue656 << 8);
                  long recoveredValue658 = (recoveredValue657 & 4294967295L);
                  long recoveredValue659 = (recoveredValue652 + recoveredValue658);
                  float recoveredValue660 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
                  double recoveredValue661 = (double)(recoveredValue660);
                  double recoveredValue662 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue661));
                  long recoveredValue663 = (long)(recoveredValue662);
                  long recoveredValue664 = (recoveredValue663 & 4294967295L);
                  long recoveredValue665 = (recoveredValue659 + recoveredValue664);
                  long recoveredValue666 = recoveredValue665;
                  java.lang.String recoveredValue667 = "val";
                  java.lang.String recoveredValue668 = "";
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u2585__u253A_((java.lang.String)(recoveredValue667), (java.lang.String)(recoveredValue668), (long)(recoveredValue666));
                  com.spire.presentation.packages.spricr recoveredValue669 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue670 = ((java.lang.Iterable)(recoveredValue669)).iterator();
                  java.util.Iterator recoveredValue671 = recoveredValue670;
                  looprecoveredValue672: while (true) {
                     boolean recoveredValue673 = ((java.util.Iterator)(recoveredValue671)).hasNext();
                     if ((recoveredValue673 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                     } else {
                        java.lang.Object recoveredValue674 = ((java.util.Iterator)(recoveredValue671)).next();
                        com.spire.presentation.packages.spradr recoveredValue675 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue674));
                        com.spire.presentation.packages.spradr recoveredValue676 = recoveredValue675;
                        java.lang.String[] recoveredValue677 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue678 = ((com.spire.presentation.packages.spradr)(recoveredValue676)).spr_u00AC__u253C_();
                        int recoveredValue679 = ((com.spire.presentation.packages.sprydr)(recoveredValue678)).spr_u2540_();
                        java.lang.String recoveredValue680 = recoveredValue677[recoveredValue679];
                        com.spire.presentation.packages.sprhfr recoveredValue681 = ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u25A1__u253B_((java.lang.String)(recoveredValue680), (java.lang.String)(recoveredValue3));
                        com.spire.presentation.packages.sprhfr recoveredValue682 = recoveredValue681;
                        int[] recoveredValue683 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue684 = ((com.spire.presentation.packages.spradr)(recoveredValue676)).spr_u00AC__u253C_();
                        int recoveredValue685 = ((com.spire.presentation.packages.sprydr)(recoveredValue684)).ordinal();
                        int recoveredValue686 = recoveredValue683[recoveredValue685];
                        switch ((int)(recoveredValue686)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue672;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue687 = (com.spire.presentation.packages.sprhfr)(recoveredValue682);
                              looprecoveredValue688: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue689 = (com.spire.presentation.packages.sprhfr)(recoveredValue687);
                                    recoveredValue687 = recoveredValue689;
                                    continue looprecoveredValue688;
                                 } else {
                                    java.lang.String recoveredValue690 = "val";
                                    java.lang.String recoveredValue691 = "";
                                    float recoveredValue692 = ((com.spire.presentation.packages.spradr)(recoveredValue676)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue687)).spr_u250A__u253B_((java.lang.String)(recoveredValue690), (java.lang.String)(recoveredValue691), (float)(recoveredValue692));
                                    continue looprecoveredValue672;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue693 = "val";
                              java.lang.String recoveredValue694 = "";
                              float recoveredValue695 = ((com.spire.presentation.packages.spradr)(recoveredValue676)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue682)).spr_u250A__u253B_((java.lang.String)(recoveredValue693), (java.lang.String)(recoveredValue694), (float)(recoveredValue695));
                              continue looprecoveredValue672;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue696 = "val";
                           java.lang.String recoveredValue697 = "";
                           float recoveredValue698 = ((com.spire.presentation.packages.spradr)(recoveredValue676)).spr_u322D__u20DF__u224B_();
                           float recoveredValue699 = (recoveredValue698 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue682)).spr_u258D__u253A_((java.lang.String)(recoveredValue696), (java.lang.String)(recoveredValue697), (float)(recoveredValue699));
                           continue looprecoveredValue672;
                           }
                        }
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.drawing.ColorFormat recoveredValue700 = (com.spire.presentation.drawing.ColorFormat)(this);
                  looprecoveredValue701: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.drawing.ColorFormat recoveredValue702 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue700);
                        recoveredValue700 = recoveredValue702;
                        continue looprecoveredValue701;
                     } else {
                        float recoveredValue703 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue700)).spr_u201C_;
                        float recoveredValue704 = recoveredValue703;
                        float recoveredValue705 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue700)).spr_u2031_;
                        float recoveredValue706 = recoveredValue705;
                        float recoveredValue707 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue700)).spr_u203B_;
                        float recoveredValue708 = recoveredValue707;
                        float[] recoveredValue709 = new float[1];
                        recoveredValue709[0] = recoveredValue704;
                        float[] recoveredValue710 = recoveredValue709;
                        float[] recoveredValue711 = new float[1];
                        recoveredValue711[0] = recoveredValue706;
                        float[] recoveredValue712 = recoveredValue711;
                        float[] recoveredValue713 = new float[1];
                        recoveredValue713[0] = recoveredValue708;
                        float[] recoveredValue714 = recoveredValue713;
                        com.spire.presentation.packages.spradr.spr_u250D__u253B_((float[])(recoveredValue710), (float[])(recoveredValue712), (float[])(recoveredValue714));
                        float recoveredValue715 = recoveredValue710[0];
                        float recoveredValue716 = recoveredValue715;
                        float recoveredValue717 = recoveredValue712[0];
                        float recoveredValue718 = recoveredValue717;
                        float recoveredValue719 = recoveredValue713[0];
                        float recoveredValue720 = recoveredValue719;
                        java.lang.String recoveredValue721 = "b";
                        java.lang.String recoveredValue722 = "g";
                        java.lang.String recoveredValue723 = "r";
                        java.lang.String recoveredValue724 = "";
                        float recoveredValue725 = (recoveredValue716 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u258D__u253A_((java.lang.String)(recoveredValue723), (java.lang.String)(recoveredValue724), (float)(recoveredValue725));
                        java.lang.String recoveredValue726 = "";
                        float recoveredValue727 = (recoveredValue718 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u258D__u253A_((java.lang.String)(recoveredValue722), (java.lang.String)(recoveredValue726), (float)(recoveredValue727));
                        java.lang.String recoveredValue728 = "";
                        float recoveredValue729 = (recoveredValue718 * 100.0F);
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u258D__u253A_((java.lang.String)(recoveredValue721), (java.lang.String)(recoveredValue728), (float)(recoveredValue729));
                        com.spire.presentation.packages.spricr recoveredValue730 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue700)).spr_u2021_;
                        java.util.Iterator recoveredValue731 = ((java.lang.Iterable)(recoveredValue730)).iterator();
                        java.util.Iterator recoveredValue732 = recoveredValue731;
                        looprecoveredValue733: while (true) {
                           boolean recoveredValue734 = ((java.util.Iterator)(recoveredValue732)).hasNext();
                           if ((recoveredValue734 ? 1 : 0) == 0) {
                              return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                           } else {
                              java.lang.Object recoveredValue735 = ((java.util.Iterator)(recoveredValue732)).next();
                              com.spire.presentation.packages.spradr recoveredValue736 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue735));
                              com.spire.presentation.packages.spradr recoveredValue737 = recoveredValue736;
                              java.lang.String[] recoveredValue738 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                              com.spire.presentation.packages.sprydr recoveredValue739 = ((com.spire.presentation.packages.spradr)(recoveredValue737)).spr_u00AC__u253C_();
                              int recoveredValue740 = ((com.spire.presentation.packages.sprydr)(recoveredValue739)).spr_u2540_();
                              java.lang.String recoveredValue741 = recoveredValue738[recoveredValue740];
                              com.spire.presentation.packages.sprhfr recoveredValue742 = ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u25A1__u253B_((java.lang.String)(recoveredValue741), (java.lang.String)(recoveredValue3));
                              com.spire.presentation.packages.sprhfr recoveredValue743 = recoveredValue742;
                              int[] recoveredValue744 = com.spire.presentation.packages.spruer.spr_u203C_;
                              com.spire.presentation.packages.sprydr recoveredValue745 = ((com.spire.presentation.packages.spradr)(recoveredValue737)).spr_u00AC__u253C_();
                              int recoveredValue746 = ((com.spire.presentation.packages.sprydr)(recoveredValue745)).ordinal();
                              int recoveredValue747 = recoveredValue744[recoveredValue746];
                              switch ((int)(recoveredValue747)) {
                                 case 1: case 2: case 3: case 4: case 5: {
                                 continue looprecoveredValue733;
                                 }
                                 case 6: case 7: {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue748 = (com.spire.presentation.packages.sprhfr)(recoveredValue743);
                                    looprecoveredValue749: while (true) {
                                       if (0 != 0) {
                                          com.spire.presentation.packages.sprhfr recoveredValue750 = (com.spire.presentation.packages.sprhfr)(recoveredValue748);
                                          recoveredValue748 = recoveredValue750;
                                          continue looprecoveredValue749;
                                       } else {
                                          java.lang.String recoveredValue751 = "val";
                                          java.lang.String recoveredValue752 = "";
                                          float recoveredValue753 = ((com.spire.presentation.packages.spradr)(recoveredValue737)).spr_u322D__u20DF__u224B_();
                                          ((com.spire.presentation.packages.sprhfr)(recoveredValue748)).spr_u250A__u253B_((java.lang.String)(recoveredValue751), (java.lang.String)(recoveredValue752), (float)(recoveredValue753));
                                          continue looprecoveredValue733;
                                       }
                                    }
                                 } else {
                                    java.lang.String recoveredValue754 = "val";
                                    java.lang.String recoveredValue755 = "";
                                    float recoveredValue756 = ((com.spire.presentation.packages.spradr)(recoveredValue737)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue743)).spr_u250A__u253B_((java.lang.String)(recoveredValue754), (java.lang.String)(recoveredValue755), (float)(recoveredValue756));
                                    continue looprecoveredValue733;
                                 }
                                 }
                                 default: {
                                 java.lang.String recoveredValue757 = "val";
                                 java.lang.String recoveredValue758 = "";
                                 float recoveredValue759 = ((com.spire.presentation.packages.spradr)(recoveredValue737)).spr_u322D__u20DF__u224B_();
                                 float recoveredValue760 = (recoveredValue759 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue743)).spr_u258D__u253A_((java.lang.String)(recoveredValue757), (java.lang.String)(recoveredValue758), (float)(recoveredValue760));
                                 continue looprecoveredValue733;
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
                  case 3: {
                  float recoveredValue761 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  float recoveredValue762 = (recoveredValue761 % 360.0F);
                  ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue762;
                  float recoveredValue763 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  int recoveredValue764 = (recoveredValue763 < 0.0F ? -1 : recoveredValue763 == 0.0F ? 0 : 1);
                  joinrecoveredValue765: {
            if (recoveredValue764 >= 0) {
                     
                     break joinrecoveredValue765;
                  } else {
                     float recoveredValue767 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                     float recoveredValue768 = (recoveredValue767 + 360.0F);
                     ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_ = recoveredValue768;
                     
                     break joinrecoveredValue765;
                  }
                  }
                  java.lang.String recoveredValue770 = "lum";
                  java.lang.String recoveredValue771 = "sat";
                  java.lang.String recoveredValue772 = "hue";
                  java.lang.String recoveredValue773 = "";
                  float recoveredValue774 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u201C_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u250A__u253B_((java.lang.String)(recoveredValue772), (java.lang.String)(recoveredValue773), (float)(recoveredValue774));
                  java.lang.String recoveredValue775 = "";
                  float recoveredValue776 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2031_;
                  float recoveredValue777 = (recoveredValue776 * 100.0F);
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u258D__u253A_((java.lang.String)(recoveredValue771), (java.lang.String)(recoveredValue775), (float)(recoveredValue777));
                  java.lang.String recoveredValue778 = "";
                  float recoveredValue779 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u203B_;
                  float recoveredValue780 = (recoveredValue779 * 100.0F);
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u258D__u253A_((java.lang.String)(recoveredValue770), (java.lang.String)(recoveredValue778), (float)(recoveredValue780));
                  com.spire.presentation.packages.spricr recoveredValue781 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue782 = ((java.lang.Iterable)(recoveredValue781)).iterator();
                  java.util.Iterator recoveredValue783 = recoveredValue782;
                  looprecoveredValue784: while (true) {
                     boolean recoveredValue785 = ((java.util.Iterator)(recoveredValue783)).hasNext();
                     if ((recoveredValue785 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                     } else {
                        java.lang.Object recoveredValue786 = ((java.util.Iterator)(recoveredValue783)).next();
                        com.spire.presentation.packages.spradr recoveredValue787 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue786));
                        com.spire.presentation.packages.spradr recoveredValue788 = recoveredValue787;
                        java.lang.String[] recoveredValue789 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue790 = ((com.spire.presentation.packages.spradr)(recoveredValue788)).spr_u00AC__u253C_();
                        int recoveredValue791 = ((com.spire.presentation.packages.sprydr)(recoveredValue790)).spr_u2540_();
                        java.lang.String recoveredValue792 = recoveredValue789[recoveredValue791];
                        com.spire.presentation.packages.sprhfr recoveredValue793 = ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u25A1__u253B_((java.lang.String)(recoveredValue792), (java.lang.String)(recoveredValue3));
                        com.spire.presentation.packages.sprhfr recoveredValue794 = recoveredValue793;
                        int[] recoveredValue795 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue796 = ((com.spire.presentation.packages.spradr)(recoveredValue788)).spr_u00AC__u253C_();
                        int recoveredValue797 = ((com.spire.presentation.packages.sprydr)(recoveredValue796)).ordinal();
                        int recoveredValue798 = recoveredValue795[recoveredValue797];
                        switch ((int)(recoveredValue798)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue784;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue799 = (com.spire.presentation.packages.sprhfr)(recoveredValue794);
                              looprecoveredValue800: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue801 = (com.spire.presentation.packages.sprhfr)(recoveredValue799);
                                    recoveredValue799 = recoveredValue801;
                                    continue looprecoveredValue800;
                                 } else {
                                    java.lang.String recoveredValue802 = "val";
                                    java.lang.String recoveredValue803 = "";
                                    float recoveredValue804 = ((com.spire.presentation.packages.spradr)(recoveredValue788)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue799)).spr_u250A__u253B_((java.lang.String)(recoveredValue802), (java.lang.String)(recoveredValue803), (float)(recoveredValue804));
                                    continue looprecoveredValue784;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue805 = "val";
                              java.lang.String recoveredValue806 = "";
                              float recoveredValue807 = ((com.spire.presentation.packages.spradr)(recoveredValue788)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue794)).spr_u250A__u253B_((java.lang.String)(recoveredValue805), (java.lang.String)(recoveredValue806), (float)(recoveredValue807));
                              continue looprecoveredValue784;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue808 = "val";
                           java.lang.String recoveredValue809 = "";
                           float recoveredValue810 = ((com.spire.presentation.packages.spradr)(recoveredValue788)).spr_u322D__u20DF__u224B_();
                           float recoveredValue811 = (recoveredValue810 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue794)).spr_u258D__u253A_((java.lang.String)(recoveredValue808), (java.lang.String)(recoveredValue809), (float)(recoveredValue811));
                           continue looprecoveredValue784;
                           }
                        }
                     }
                  }
                  }
                  case 4: {
                  com.spire.presentation.packages.sprvqz recoveredValue812 = com.spire.presentation.drawing.ColorFormat.spr_u2022_;
                  java.lang.String recoveredValue813 = "val";
                  java.lang.String recoveredValue814 = "";
                  com.spire.presentation.SystemColorType recoveredValue815 = ((com.spire.presentation.drawing.ColorFormat)(this)).getSystemColor();
                  int recoveredValue816 = ((com.spire.presentation.SystemColorType)(recoveredValue815)).getValue();
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue812), (java.lang.String)(recoveredValue813), (java.lang.String)(recoveredValue814), (int)(recoveredValue816));
                  int recoveredValue817 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  int recoveredValue818 = (recoveredValue817 & 128);
                  joinrecoveredValue819: {
            if (recoveredValue818 == 0) {
                     
                     break joinrecoveredValue819;
                  } else {
                     java.lang.String recoveredValue821 = "lastClr";
                     java.lang.String recoveredValue822 = "";
                     int recoveredValue823 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                     long recoveredValue824 = (long)(recoveredValue823);
                     long recoveredValue825 = (recoveredValue824 >> 8);
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u2585__u253A_((java.lang.String)(recoveredValue821), (java.lang.String)(recoveredValue822), (long)(recoveredValue825));
                     
                     break joinrecoveredValue819;
                  }
                  }
                  com.spire.presentation.packages.spricr recoveredValue827 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue828 = ((java.lang.Iterable)(recoveredValue827)).iterator();
                  java.util.Iterator recoveredValue829 = recoveredValue828;
                  looprecoveredValue830: while (true) {
                     boolean recoveredValue831 = ((java.util.Iterator)(recoveredValue829)).hasNext();
                     if ((recoveredValue831 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                     } else {
                        java.lang.Object recoveredValue832 = ((java.util.Iterator)(recoveredValue829)).next();
                        com.spire.presentation.packages.spradr recoveredValue833 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue832));
                        com.spire.presentation.packages.spradr recoveredValue834 = recoveredValue833;
                        java.lang.String[] recoveredValue835 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue836 = ((com.spire.presentation.packages.spradr)(recoveredValue834)).spr_u00AC__u253C_();
                        int recoveredValue837 = ((com.spire.presentation.packages.sprydr)(recoveredValue836)).spr_u2540_();
                        java.lang.String recoveredValue838 = recoveredValue835[recoveredValue837];
                        com.spire.presentation.packages.sprhfr recoveredValue839 = ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u25A1__u253B_((java.lang.String)(recoveredValue838), (java.lang.String)(recoveredValue3));
                        com.spire.presentation.packages.sprhfr recoveredValue840 = recoveredValue839;
                        int[] recoveredValue841 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue842 = ((com.spire.presentation.packages.spradr)(recoveredValue834)).spr_u00AC__u253C_();
                        int recoveredValue843 = ((com.spire.presentation.packages.sprydr)(recoveredValue842)).ordinal();
                        int recoveredValue844 = recoveredValue841[recoveredValue843];
                        switch ((int)(recoveredValue844)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue830;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue845 = (com.spire.presentation.packages.sprhfr)(recoveredValue840);
                              looprecoveredValue846: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue847 = (com.spire.presentation.packages.sprhfr)(recoveredValue845);
                                    recoveredValue845 = recoveredValue847;
                                    continue looprecoveredValue846;
                                 } else {
                                    java.lang.String recoveredValue848 = "val";
                                    java.lang.String recoveredValue849 = "";
                                    float recoveredValue850 = ((com.spire.presentation.packages.spradr)(recoveredValue834)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue845)).spr_u250A__u253B_((java.lang.String)(recoveredValue848), (java.lang.String)(recoveredValue849), (float)(recoveredValue850));
                                    continue looprecoveredValue830;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue851 = "val";
                              java.lang.String recoveredValue852 = "";
                              float recoveredValue853 = ((com.spire.presentation.packages.spradr)(recoveredValue834)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue840)).spr_u250A__u253B_((java.lang.String)(recoveredValue851), (java.lang.String)(recoveredValue852), (float)(recoveredValue853));
                              continue looprecoveredValue830;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue854 = "val";
                           java.lang.String recoveredValue855 = "";
                           float recoveredValue856 = ((com.spire.presentation.packages.spradr)(recoveredValue834)).spr_u322D__u20DF__u224B_();
                           float recoveredValue857 = (recoveredValue856 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue840)).spr_u258D__u253A_((java.lang.String)(recoveredValue854), (java.lang.String)(recoveredValue855), (float)(recoveredValue857));
                           continue looprecoveredValue830;
                           }
                        }
                     }
                  }
                  }
                  case 5: {
                  com.spire.presentation.packages.sprvqz recoveredValue858 = com.spire.presentation.drawing.ColorFormat.spr_u2026_;
                  java.lang.String recoveredValue859 = "val";
                  java.lang.String recoveredValue860 = "";
                  int recoveredValue861 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue858), (java.lang.String)(recoveredValue859), (java.lang.String)(recoveredValue860), (int)(recoveredValue861));
                  com.spire.presentation.packages.spricr recoveredValue862 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue863 = ((java.lang.Iterable)(recoveredValue862)).iterator();
                  java.util.Iterator recoveredValue864 = recoveredValue863;
                  looprecoveredValue865: while (true) {
                     boolean recoveredValue866 = ((java.util.Iterator)(recoveredValue864)).hasNext();
                     if ((recoveredValue866 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                     } else {
                        java.lang.Object recoveredValue867 = ((java.util.Iterator)(recoveredValue864)).next();
                        com.spire.presentation.packages.spradr recoveredValue868 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue867));
                        com.spire.presentation.packages.spradr recoveredValue869 = recoveredValue868;
                        java.lang.String[] recoveredValue870 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue871 = ((com.spire.presentation.packages.spradr)(recoveredValue869)).spr_u00AC__u253C_();
                        int recoveredValue872 = ((com.spire.presentation.packages.sprydr)(recoveredValue871)).spr_u2540_();
                        java.lang.String recoveredValue873 = recoveredValue870[recoveredValue872];
                        com.spire.presentation.packages.sprhfr recoveredValue874 = ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u25A1__u253B_((java.lang.String)(recoveredValue873), (java.lang.String)(recoveredValue3));
                        com.spire.presentation.packages.sprhfr recoveredValue875 = recoveredValue874;
                        int[] recoveredValue876 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue877 = ((com.spire.presentation.packages.spradr)(recoveredValue869)).spr_u00AC__u253C_();
                        int recoveredValue878 = ((com.spire.presentation.packages.sprydr)(recoveredValue877)).ordinal();
                        int recoveredValue879 = recoveredValue876[recoveredValue878];
                        switch ((int)(recoveredValue879)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue865;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue880 = (com.spire.presentation.packages.sprhfr)(recoveredValue875);
                              looprecoveredValue881: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue882 = (com.spire.presentation.packages.sprhfr)(recoveredValue880);
                                    recoveredValue880 = recoveredValue882;
                                    continue looprecoveredValue881;
                                 } else {
                                    java.lang.String recoveredValue883 = "val";
                                    java.lang.String recoveredValue884 = "";
                                    float recoveredValue885 = ((com.spire.presentation.packages.spradr)(recoveredValue869)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue880)).spr_u250A__u253B_((java.lang.String)(recoveredValue883), (java.lang.String)(recoveredValue884), (float)(recoveredValue885));
                                    continue looprecoveredValue865;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue886 = "val";
                              java.lang.String recoveredValue887 = "";
                              float recoveredValue888 = ((com.spire.presentation.packages.spradr)(recoveredValue869)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue875)).spr_u250A__u253B_((java.lang.String)(recoveredValue886), (java.lang.String)(recoveredValue887), (float)(recoveredValue888));
                              continue looprecoveredValue865;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue889 = "val";
                           java.lang.String recoveredValue890 = "";
                           float recoveredValue891 = ((com.spire.presentation.packages.spradr)(recoveredValue869)).spr_u322D__u20DF__u224B_();
                           float recoveredValue892 = (recoveredValue891 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue875)).spr_u258D__u253A_((java.lang.String)(recoveredValue889), (java.lang.String)(recoveredValue890), (float)(recoveredValue892));
                           continue looprecoveredValue865;
                           }
                        }
                     }
                  }
                  }
                  case 6: {
                  com.spire.presentation.packages.sprvqz recoveredValue893 = com.spire.presentation.drawing.ColorFormat.spr_u201D_;
                  java.lang.String recoveredValue894 = "val";
                  java.lang.String recoveredValue895 = "";
                  int recoveredValue896 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue893), (java.lang.String)(recoveredValue894), (java.lang.String)(recoveredValue895), (int)(recoveredValue896));
                  com.spire.presentation.packages.spricr recoveredValue897 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u2021_;
                  java.util.Iterator recoveredValue898 = ((java.lang.Iterable)(recoveredValue897)).iterator();
                  java.util.Iterator recoveredValue899 = recoveredValue898;
                  looprecoveredValue900: while (true) {
                     boolean recoveredValue901 = ((java.util.Iterator)(recoveredValue899)).hasNext();
                     if ((recoveredValue901 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprhfr)(recoveredValue621);
                     } else {
                        java.lang.Object recoveredValue902 = ((java.util.Iterator)(recoveredValue899)).next();
                        com.spire.presentation.packages.spradr recoveredValue903 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue902));
                        com.spire.presentation.packages.spradr recoveredValue904 = recoveredValue903;
                        java.lang.String[] recoveredValue905 = com.spire.presentation.drawing.ColorFormat.spr_u00A7_;
                        com.spire.presentation.packages.sprydr recoveredValue906 = ((com.spire.presentation.packages.spradr)(recoveredValue904)).spr_u00AC__u253C_();
                        int recoveredValue907 = ((com.spire.presentation.packages.sprydr)(recoveredValue906)).spr_u2540_();
                        java.lang.String recoveredValue908 = recoveredValue905[recoveredValue907];
                        com.spire.presentation.packages.sprhfr recoveredValue909 = ((com.spire.presentation.packages.sprhfr)(recoveredValue642)).spr_u25A1__u253B_((java.lang.String)(recoveredValue908), (java.lang.String)(recoveredValue3));
                        com.spire.presentation.packages.sprhfr recoveredValue910 = recoveredValue909;
                        int[] recoveredValue911 = com.spire.presentation.packages.spruer.spr_u203C_;
                        com.spire.presentation.packages.sprydr recoveredValue912 = ((com.spire.presentation.packages.spradr)(recoveredValue904)).spr_u00AC__u253C_();
                        int recoveredValue913 = ((com.spire.presentation.packages.sprydr)(recoveredValue912)).ordinal();
                        int recoveredValue914 = recoveredValue911[recoveredValue913];
                        switch ((int)(recoveredValue914)) {
                           case 1: case 2: case 3: case 4: case 5: {
                           continue looprecoveredValue900;
                           }
                           case 6: case 7: {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprhfr recoveredValue915 = (com.spire.presentation.packages.sprhfr)(recoveredValue910);
                              looprecoveredValue916: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprhfr recoveredValue917 = (com.spire.presentation.packages.sprhfr)(recoveredValue915);
                                    recoveredValue915 = recoveredValue917;
                                    continue looprecoveredValue916;
                                 } else {
                                    java.lang.String recoveredValue918 = "val";
                                    java.lang.String recoveredValue919 = "";
                                    float recoveredValue920 = ((com.spire.presentation.packages.spradr)(recoveredValue904)).spr_u322D__u20DF__u224B_();
                                    ((com.spire.presentation.packages.sprhfr)(recoveredValue915)).spr_u250A__u253B_((java.lang.String)(recoveredValue918), (java.lang.String)(recoveredValue919), (float)(recoveredValue920));
                                    continue looprecoveredValue900;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue921 = "val";
                              java.lang.String recoveredValue922 = "";
                              float recoveredValue923 = ((com.spire.presentation.packages.spradr)(recoveredValue904)).spr_u322D__u20DF__u224B_();
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue910)).spr_u250A__u253B_((java.lang.String)(recoveredValue921), (java.lang.String)(recoveredValue922), (float)(recoveredValue923));
                              continue looprecoveredValue900;
                           }
                           }
                           default: {
                           java.lang.String recoveredValue924 = "val";
                           java.lang.String recoveredValue925 = "";
                           float recoveredValue926 = ((com.spire.presentation.packages.spradr)(recoveredValue904)).spr_u322D__u20DF__u224B_();
                           float recoveredValue927 = (recoveredValue926 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue910)).spr_u258D__u253A_((java.lang.String)(recoveredValue924), (java.lang.String)(recoveredValue925), (float)(recoveredValue927));
                           continue looprecoveredValue900;
                           }
                        }
                     }
                  }
                  }
               }
            }
         }
      }
   }


   public static ColorFormat spr_u2515__u2557_/* $VF was: spr┕╗ */(sprhfr sprhfr, ISlideComponent islidecomponent) throws Exception {
      ColorFormat colorformat = new ColorFormat(islidecomponent);
      colorformat.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfr, false);
      return colorformat;
   }

      public static boolean spr_u251A__u2547_(com.spire.presentation.packages.sprmqja arg0, com.spire.presentation.packages.sprmqja arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprmqja)(arg0)).spr_u2589__u233C__uFEFF__u2014_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprmqja)(arg1)).spr_u2589__u233C__uFEFF__u2014_();
      if (recoveredValue0 != recoveredValue1) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.sprmqja)(arg0)).spr_u201D__u233E__uFEFF__u2014_();
         int recoveredValue3 = ((com.spire.presentation.packages.sprmqja)(arg1)).spr_u201D__u233E__uFEFF__u2014_();
         if (recoveredValue2 != recoveredValue3) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue4 = ((com.spire.presentation.packages.sprmqja)(arg0)).spr_u2156__u233C__uFEFF__u2014_();
            int recoveredValue5 = ((com.spire.presentation.packages.sprmqja)(arg1)).spr_u2156__u233C__uFEFF__u2014_();
            if (recoveredValue4 != recoveredValue5) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue6 = ((com.spire.presentation.packages.sprmqja)(arg0)).spr_u2018__u233E__uFEFF__u2014_();
               int recoveredValue7 = ((com.spire.presentation.packages.sprmqja)(arg1)).spr_u2018__u233E__uFEFF__u2014_();
               if (!(recoveredValue6 != recoveredValue7)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         }
      }
   }


   public float spr_u2242__u2557_/* $VF was: spr≂╗ */() throws Exception {
      return this.spr_u00AE_ == sprgfr.spr_u2019_ ? this.spr_u203B_ : this.spr_u2556__u2547_/* $VF was: spr╖╇ */().spr_u2031_;
   }

   public void spr_u2503__u2557_/* $VF was: spr┃╗ */(int i, int j) throws Exception {
      this.spr_u2447__u2547_/* $VF was: spr⑇╇ */(i, j, 1);
   }

   public float getSaturation() throws Exception {
      if (this.spr_u00AE_ == sprgfr.spr_u201C_) {
         return this.spr_u2031_;
      }

      sprodr a;
      sprodr sprodrx = a = this.spr_u2556__u2547_/* $VF was: spr╖╇ */();
      return spr_u2046__u2557_/* $VF was: spr⁆╗ */(sprodrx.spr_u203C_, sprodrx.spr_u2026_, a.spr_u2031_);
   }

   public void spr_u2500__u2557_/* $VF was: spr─╗ */(float f) {
      this.spr_u203B_ = f;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u233B__u2547_/* $VF was: spr⌻╇ */(float f) {
      this.spr_u201C_ = f;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public static void spr_u252E__u2547_/* $VF was: spr┮╇ */(float f, float f1, float f2, float[] afloat, float[] afloat1, float[] afloat2) {
      float f3 = f;
      float f4 = f;
      if (f1 < f3) {
         f3 = f1;
      }

      if (f1 > f4) {
         f4 = f1;
      }

      if (f2 < f3) {
         f3 = f2;
      }

      if (f2 > f4) {
         f4 = f2;
      }

      float[] afloat3;
      if (f3 == f4) {
         afloat3 = afloat;
         afloat[0] = 0.0F;
      } else if (f4 == f) {
         if (f1 < f2) {
            afloat3 = afloat;
            afloat[0] = 60.0F * (f1 - f2) / (f4 - f3) + 360.0F;
         } else {
            afloat3 = afloat;
            afloat[0] = 60.0F * (f1 - f2) / (f4 - f3);
         }
      } else if (f4 == f1) {
         afloat[0] = 60.0F * (f2 - f) / (f4 - f3) + 120.0F;
         afloat3 = afloat;
      } else {
         afloat[0] = 60.0F * (f - f1) / (f4 - f3) + 240.0F;
         afloat3 = afloat;
      }

      afloat3[0] %= 360.0F;
      if (afloat[0] < 0.0F) {
         afloat[0] += 360.0F;
      }

      afloat2[0] = spr_u3027__u253A_/* $VF was: spr〧┺ */((f3 + f4) / 2.0F, 0.0F, 1.0F);
      if (f4 == f3 || afloat2[0] == 0.0F) {
         afloat1[0] = 0.0F;
      } else if (afloat2[0] > 0.5F) {
         afloat1[0] = (f4 - f3) / (1.0F - afloat2[0]) / 2.0F;
      } else {
         afloat1[0] = (f4 - f3) / afloat2[0] / 2.0F;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprodr spr_u2121__u2547_/* $VF was: spr℡╇ */(ActiveSlide activeslide, sprodr sprodr) throws Exception {
      switch (spruer.spr_u201D_[this.spr_u00AE_.ordinal()]) {
         case 1:
            return new sprodr(this.spr_u201C_ / 255.0F, this.spr_u2031_ / 255.0F, this.spr_u203B_ / 255.0F);
         case 2:
            return new sprodr(this.spr_u201C_, this.spr_u2031_, this.spr_u203B_);
         case 3:

            return spr_u258F__u2547_/* $VF was: spr▏╇ */(this.spr_u201C_, this.spr_u2031_, this.spr_u203B_);
         case 4:
            return new sprodr(spr_u2020_[this.spr_u2018_ & 127]);
         case 5:
            return new sprodr(spr_u2019_[this.spr_u2018_]);
         case 6:
            if (this.getSchemeColor() == SchemeColor.STYLE_COLOR) {
               return new sprodr(sprodr);
            } else {
               if (activeslide != null) {
                  return activeslide.spr_u2592__u2153_/* $VF was: spr▒⅓ */(this.getSchemeColor()).spr_u2554__u2547_/* $VF was: spr╔╇ */();
               }

               return null;
            }
         default:
            return null;
      }
   }

   public void setR(byte i) throws Exception {
      if (this.spr_u00AE_ != sprgfr.spr_u203C_) {
         this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
      }

      this.spr_u201C_ = spr_u3027__u253A_/* $VF was: spr〧┺ */(i & 0xFF, 0.0F, 255.0F);
   }

   public void setLuminance(float f) {
      ColorFormat colorformat1;
      label18: {
         label17:
         if (this.spr_u00AE_ != sprgfr.spr_u201C_) {
            try {
               this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u201C_);
            } catch (Exception exception) {
               exception.printStackTrace();
               break label17;
            }

            colorformat1 = this;
            break label18;
         }

         colorformat1 = this;
      }

      colorformat1.spr_u203B_ = spr_u3027__u253A_/* $VF was: spr〧┺ */(f, 0.0F, 1.0F);
   }

   public KnownColors getKnownColor() {
      return this.spr_u00AE_ != sprgfr.spr_u00A9_ ? KnownColors.NONE : KnownColors.getKnownColorsFromValue(this.spr_u2018_);
   }

   public sprodr spr_u2556__u2547_/* $VF was: spr╖╇ */() {
      return this.spr_u2532__u2547_/* $VF was: spr┲╇ */(null);
   }

   public float getLuminance() throws Exception {
      if (this.spr_u00AE_ == sprgfr.spr_u201C_) {
         return this.spr_u203B_;
      }

      sprodr a;
      sprodr sprodrx = a = this.spr_u2556__u2547_/* $VF was: spr╖╇ */();
      return spr_u322D__u20DF__u2547_/* $VF was: spr㈭⃟╇ */(sprodrx.spr_u203C_, sprodrx.spr_u2026_, a.spr_u2031_);
   }

   public void spr_u257F__u2547_/* $VF was: spr╿╇ */(float f) {
      this.spr_u2031_ = f;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u2554__u253A_/* $VF was: spr╔┺ */(ISlideComponent islidecomponent) {
      this.spr_u2122_ = islidecomponent;
   }

   public float getBrightness() {
      int a;
      for (int k = a = 0; k < this.spr_u2021_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++a) {
         if (this.spr_u2021_.spr_u2534_/* $VF was: spr┴ */(a).spr_u00AC__u253C_/* $VF was: spr¬┼ */() == sprydr.spr_u00AE_) {
            return this.spr_u2021_.spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */();
         }
      }

      for (int j = a = 0; j < this.spr_u2021_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++a) {
         if (this.spr_u2021_.spr_u2534_/* $VF was: spr┴ */(a).spr_u00AC__u253C_/* $VF was: spr¬┼ */() == sprydr.spr_uFE3C_) {
            return this.spr_u2021_.spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() - 1.0F;
         }
      }

      return 0.0F;
   }

   public void spr_u2506__u2557_/* $VF was: spr┆╗ */(float f) throws Exception {
      if (this.spr_u00AE_ != sprgfr.spr_u2019_) {
         this.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u2019_);
      }

      this.spr_u203B_ = spr_u3027__u253A_/* $VF was: spr〧┺ */(f, 0.0F, 1.0F);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr sprgfr) throws Exception {
      if (this.spr_u00AE_ != sprgfr) {
         ColorFormat colorformat1;
         switch (spruer.spr_u201D_[sprgfr.ordinal()]) {
            case 1:

               colorformat1 = this;
               sprodr sprodr;
               this.spr_u201C_ = (float)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((sprodr = this.spr_u2554__u2547_/* $VF was: spr╔╇ */()).spr_u203C_ * 255.0F);
               this.spr_u2031_ = (float)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprodr.spr_u2026_ * 255.0F);
               this.spr_u203B_ = (float)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprodr.spr_u2031_ * 255.0F);
               break;
            case 2: {
               colorformat1 = this;
               sprodr sprodrx;
               this.spr_u201C_ = (sprodrx = this.spr_u2554__u2547_/* $VF was: spr╔╇ */()).spr_u203C_;
               this.spr_u2031_ = sprodrx.spr_u2026_;
               this.spr_u203B_ = sprodrx.spr_u2031_;
               break;
            }
            case 3: {
               colorformat1 = this;
            sprodr sprodr2 = this.spr_u2554__u2547_/* $VF was: spr╔╇ */();
            float[] afloat3 = new float[1];
               boolean flag = true;
               afloat3[0] = this.spr_u201C_;
               float[] afloat = afloat3;
               afloat3 = new float[1];
               flag = true;
               afloat3[0] = this.spr_u2031_;
               float[] afloat1 = afloat3;
               afloat3 = new float[1];
               flag = true;
               afloat3[0] = this.spr_u203B_;
               float[] a = afloat3;
               spr_u252E__u2547_/* $VF was: spr┮╇ */(sprodr2.spr_u203C_, sprodr2.spr_u2026_, sprodr2.spr_u2031_, afloat, afloat1, a);
               this.spr_u201C_ = afloat[0];
               this.spr_u2031_ = afloat1[0];
               this.spr_u203B_ = a[0];
               break;
            }
            case 4:
            case 5:
            case 6:
               this.spr_u2018_ = 0;
            default:
               colorformat1 = this;
         }

         colorformat1.spr_u00AE_ = sprgfr;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprodr spr_u2532__u2547_/* $VF was: spr┲╇ */(ActiveSlide activeslide) {
      switch (spruer.spr_u201D_[this.spr_u00AE_.ordinal()]) {
         case 1:
            return new sprodr(this.spr_u201C_ / 255.0F, this.spr_u2031_ / 255.0F, this.spr_u203B_ / 255.0F);
         case 2:
            return new sprodr(this.spr_u201C_, this.spr_u2031_, this.spr_u203B_);
         case 3:

            return spr_u258F__u2547_/* $VF was: spr▏╇ */(this.spr_u201C_, this.spr_u2031_, this.spr_u203B_);
         case 4:
            return new sprodr(spr_u2020_[this.spr_u2018_ & 127]);
         case 5:
            return new sprodr(spr_u2019_[this.spr_u2018_]);
         case 6:
            if (this.spr_u2122_ != null) {
               ActiveSlide activeslide1 = null;

               try {
                  if ((activeslide1 = this.spr_u2122_.getSlide()) == null) {
                     activeslide1 = activeslide;
                  }
               } catch (Exception exception) {
                  exception.printStackTrace();
               }

               if (activeslide1 != null && activeslide1.getTheme() != null) {
                  return activeslide1.spr_u2592__u2153_/* $VF was: spr▒⅓ */(this.getSchemeColor()).spr_u2554__u2547_/* $VF was: spr╔╇ */();
               }
            }

            return new sprodr(0.0F, 0.0F, 0.0F);
         default:
            return new sprodr(Float.NaN, Float.NaN, Float.NaN);
      }
   }

   public ISlideComponent spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u2122_;
   }

   public sprhfr spr_u201D__u2557_/* $VF was: spr”╗ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      return this.spr_u21C7__u2557_/* $VF was: spr⇇╗ */(sprhfr, s, s1, false);
   }

   public byte getR() throws Exception {
      return this.spr_u00AE_ == sprgfr.spr_u203C_ ? (byte)this.spr_u201C_ : this.spr_u222D__u2557_/* $VF was: spr∭╗ */().spr_u2557__uFE3C_/* $VF was: spr╗︼ */();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfr sprhfr, boolean i) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u00A9_, s)) == null) {
         this.spr_u00AE_ = sprgfr.spr_u2018_;
      } else {
         sprhfr sprhfrxx;
         label64: {
            switch (spr_u2046_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               case 0:
               default:
                  this.spr_u00AE_ = sprgfr.spr_u203C_;
                  long ax;
                  this.spr_u201C_ = (byte)(((ax = sprhfrx.spr_u2579__u253B_/* $VF was: spr╹┻ */("val", "", 0L)) & 4294967295L) >> 16) & 0xFF;
                  this.spr_u2031_ = (byte)((ax & 4294967295L) >> 8 & 255L) & 0xFF;
                  this.spr_u203B_ = (byte)(ax & 4294967295L & 255L) & 0xFF;
                  sprhfrxx = sprhfrx;
                  break label64;
               case 1:

                  this.spr_u00AE_ = sprgfr.spr_u2019_;
                  this.spr_u201C_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("r", "", 0.0F) / 100.0F;
                  this.spr_u2031_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("g", "", 0.0F) / 100.0F;
                  this.spr_u203B_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("b", "", 0.0F) / 100.0F;
                  float[] afloat3 = new float[1];
                  boolean flag = true;
                  afloat3[0] = this.spr_u201C_;
                  float[] afloat2 = afloat3;
                  afloat3 = new float[1];
                  flag = true;
                  afloat3[0] = this.spr_u2031_;
                  float[] afloat = afloat3;
                  afloat3 = new float[1];
                  flag = true;
                  afloat3[0] = this.spr_u203B_;
                  float[] axx = afloat3;
                  spradr.spr_u21C7__u253B_/* $VF was: spr⇇┻ */(afloat2, afloat, axx);
                  this.spr_u201C_ = afloat2[0];
                  this.spr_u2031_ = afloat[0];
                  this.spr_u203B_ = axx[0];
                  sprhfrxx = sprhfrx;
                  break label64;
               case 2:
                  this.spr_u00AE_ = sprgfr.spr_u201C_;
                  this.spr_u201C_ = sprhfrx.spr_u25A4__u253A_/* $VF was: spr▤┺ */("hue", "", 0.0F);
                  this.spr_u201C_ %= 360.0F;
                  if (this.spr_u201C_ < 0.0F) {
                     this.spr_u201C_ += 360.0F;
                  }

                  this.spr_u2031_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("sat", "", 0.0F) / 100.0F;
                  this.spr_u203B_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("lum", "", 0.0F) / 100.0F;
                  sprhfrxx = sprhfrx;
                  break label64;
               case 3:
                  this.spr_u00AE_ = sprgfr.spr_u2026_;
                  this.spr_u2018_ = sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2022_, "val", "", 0);
                  int axx2;
                  if ((axx2 = (int)(sprhfrx.spr_u2579__u253B_/* $VF was: spr╹┻ */("lastClr", "", -1L) & 4294967295L)) >= 0) {
                     sprhfrxx = sprhfrx;
                     this.spr_u2018_ |= axx2 << 8 | 128;
                     break label64;
                  }
                  break;
               case 4:
                  this.spr_u00AE_ = sprgfr.spr_u00A9_;
                  this.spr_u2018_ = sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2026_, "val", "", 0);
                  sprhfrxx = sprhfrx;
                  break label64;
               case 5:
                  this.spr_u00AE_ = sprgfr.spr_u2020_;
                  this.spr_u2018_ = sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "val", "", 0);
            }

            sprhfrxx = sprhfrx;
         }

         sprhfr[] asprhfr = sprhfrxx.spr_u2504__u253B_/* $VF was: spr┄┻ */(spr_u00A7_, s);
         int i1 = 0;
         this.spr_u2021_.spr_u222D_/* $VF was: spr∭ */();

         for (int ax = 0; i1 < asprhfr.length; i1 = ax) {
            Object object = spr_u00B6_.spr_u251A_/* $VF was: spr┚ */(asprhfr[ax].spr_u25A7__u253B_/* $VF was: spr▧┻ */());
            sprydr sprydr = null;
            if (object != null) {
               sprydr = sprydr.spr_u2584__u2539_/* $VF was: spr▄┹ */(Integer.parseInt(object.toString()));
            }

            float f;
            ColorFormat colorformat1;
            switch (spruer.spr_u203C_[sprydr.ordinal()]) {
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:

                  f = 0.0F;
                  colorformat1 = this;
                  break;
               case 6:
               case 7:
                  f = asprhfr[ax].spr_u25A4__u253A_/* $VF was: spr▤┺ */("val", "", 0.0F);
                  colorformat1 = this;
                  break;
               default:
                  f = asprhfr[ax].spr_u2511__u253B_/* $VF was: spr┑┻ */("val", "", 100.0F) / 100.0F;
                  colorformat1 = this;
            }

            ax++;
            colorformat1.spr_u2021_.spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr, f);
         }

         if (i) {
            sprhfr.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprhfrx);
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean equals(Object object) {
      ColorFormat a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, ColorFormat.class)) == null) {
         return super.equals(object);
      }

      if (this.spr_u00AE_ != a.spr_u00AE_) {
         return false;
      }

      switch (spruer.spr_u201D_[this.spr_u00AE_.ordinal()]) {
         case 1:
         case 2:
         case 3:

            if (this.spr_u201C_ != a.spr_u201C_ || this.spr_u2031_ != a.spr_u2031_ || this.spr_u203B_ != a.spr_u203B_) {
               return false;
            }
            break;
         case 4:
         case 5:
         case 6:
            if (this.spr_u2018_ != a.spr_u2018_) {
               return false;
            }
         case 7:
      }

      spricr spricr = this.spr_u2122__u2557_/* $VF was: spr™╗ */();
      spricr spricrx = a.spr_u2122__u2557_/* $VF was: spr™╗ */();
      if (spricr.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != spricrx.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
         return false;
      }

      int ax;
      for (int j = ax = 0; j < this.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++ax) {
         if (spricr.spr_u2534_/* $VF was: spr┴ */(ax).spr_u00AC__u253C_/* $VF was: spr¬┼ */() != spricrx.spr_u2534_/* $VF was: spr┴ */(ax).spr_u00AC__u253C_/* $VF was: spr¬┼ */()
            || spricr.spr_u2534_/* $VF was: spr┴ */(ax).spr_u215A__u253B_/* $VF was: spr⅚┻ */()
               && spricr.spr_u2534_/* $VF was: spr┴ */(ax).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() != spricrx.spr_u2534_/* $VF was: spr┴ */(ax).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */()) {
            return false;
         }
      }

      return true;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u00AE_ = sprgfr.spr_u2018_;
      this.spr_u201C_ = this.spr_u2031_ = this.spr_u203B_ = 0.0F;
      this.spr_u2021_.spr_u222D_/* $VF was: spr∭ */();
   }

   public void setTransparency(float f) {
      int a;
      for (int j = a = 0; j < this.spr_u2021_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++a) {
         if (this.spr_u2021_.spr_u2534_/* $VF was: spr┴ */(a).spr_u00AC__u253C_/* $VF was: spr¬┼ */() == sprydr.spr_u2022_) {
            this.spr_u2021_.spr_u233B__u00A9_/* $VF was: spr⌻© */(a);
         }
      }

      this.spr_u2021_.spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2022_, 1.0F - spr_u3027__u253A_/* $VF was: spr〧┺ */(f, 0.0F, 1.0F));
   }

   public ColorFormat(ISlideComponent islidecomponent, KnownColors knowncolors) throws Exception {
      this(islidecomponent);
      this.setKnownColor(knowncolors);
   }

   public java.lang.Object getParent() {
      com.spire.presentation.ISlideComponent recoveredValue0 = ((com.spire.presentation.drawing.ColorFormat)(this)).spr_u222F__u2026_();
      return (java.lang.Object)(recoveredValue0);
   }

}
