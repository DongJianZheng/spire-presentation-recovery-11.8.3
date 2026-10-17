package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.image.BandedSampleModel;
import java.awt.image.ComponentSampleModel;
import java.awt.image.ColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.SampleModel;
import java.util.Calendar;
import java.util.Collection;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.metadata.IIOMetadataNode;

public class sprqmca extends sprjjca {
   private final IndexColorModel spr_u00A7_;
   public final sprkcea spr_u2046_;
   public final sprfiea spr_u2122_;
   public final boolean spr_u2021_;
   public final String spr_u2022_;
   private final int[] spr_u00AE_;
   public final String spr_u00A9_;
   private final ImageTypeSpecifier spr_u2019_;
   public final Double spr_u00B6_;
   private final Collection<sprohea> spr_u201C_;
   public final sprtlea spr_u2018_;
   private final Calendar spr_u2020_;
   private final int[] spr_u2026_;
   public final sprugea spr_u203C_;
   private final int[] spr_u201D_;
   public final boolean spr_u2031_;

   @Override
   public IIOMetadataNode getStandardTransparencyNode() {
      IIOMetadataNode iiometadatanode = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("GSrO`QrSvOpX"));
      ColorModel colormodel = this.spr_u2019_.getColorModel();
      IIOMetadataNode iiometadatanode1 = new IIOMetadataNode(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eO/K>"));
      iiometadatanode.appendChild(iiometadatanode1);
      iiometadatanode1.setAttribute(
         "value",
         colormodel.hasAlpha()
            ? (
               colormodel.isAlphaPremultiplied()
                  ? sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("QaD~T\u007fUzQ\u007fHvE")
                  : sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("M0M/Q:N*O+J/O6F;")
            )
            : "none"
      );
      IndexColorModel indexcolormodel;
      if (colormodel instanceof IndexColorModel && (indexcolormodel = (IndexColorModel)colormodel).getTransparentPixel() != -1) {
         IIOMetadataNode iiometadatanode2 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("GSrO`QrSvOgh}EvY"));
         iiometadatanode.appendChild(iiometadatanode2);
         iiometadatanode2.setAttribute("value", Integer.toString(indexcolormodel.getTransparentPixel()));
      }

      return iiometadatanode;
   }

   public static String spr_u2031__u2158_/* $VF was: spr‱⅘ */(boolean i) {
      return i ? sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("GsFd") : sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019b\u0013p\u001a");
   }

   @Override
   public IIOMetadataNode getStandardCompressionNode() {
      if (this.spr_u00A9_ == null) {
         return null;
      }

      IIOMetadataNode iiometadatanode = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("b|LcSvR`H|O"));
      IIOMetadataNode iiometadatanode1 = new IIOMetadataNode(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cL2S-F,P6L1w&S:m>N:"));
      iiometadatanode1.setAttribute("value", this.spr_u00A9_);
      iiometadatanode.appendChild(iiometadatanode1);
      IIOMetadataNode iiometadatanode2 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("_N`R\u007fD`R"));
      iiometadatanode2.setAttribute("value", spr_u2031__u2158_/* $VF was: spr‱⅘ */(this.spr_u2031_));
      iiometadatanode.appendChild(iiometadatanode2);
      return iiometadatanode;
   }

   @Override
   public IIOMetadataNode getStandardDimensionNode() {
      IIOMetadataNode iiometadatanode = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("ezLvO`H|O"));
      if (this.spr_u00B6_ != null) {
         IIOMetadataNode iiometadatanode1 = new IIOMetadataNode(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("s6[:O\u001eP/F<W\rB+J0"));
         iiometadatanode1.setAttribute("value", String.valueOf(this.spr_u00B6_));
         iiometadatanode.appendChild(iiometadatanode1);
      }

      IIOMetadataNode iiometadatanode2 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZLrFvnaHvOg@gH|O"));
      iiometadatanode2.setAttribute("value", this.spr_u2046_.toString());
      iiometadatanode.appendChild(iiometadatanode2);
      return iiometadatanode.hasChildNodes() ? iiometadatanode : null;
   }

   @Override
   public IIOMetadataNode getStandardDataNode() {
      IIOMetadataNode iiometadatanode = new IIOMetadataNode(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("g>W>"));
      IIOMetadataNode iiometadatanode1 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u007f@}@ab|OuHtTa@gH|O"));
      iiometadatanode.appendChild(iiometadatanode1);
      iiometadatanode1.setAttribute(
         "value",
         this.spr_u2018_ != null
            ? this.spr_u2018_.toString()
            : (
               this.spr_u2019_.getSampleModel() instanceof BandedSampleModel
                  ? sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("s3B1F\u0016M+F-O:B)F;")
                  : sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("CHkD\u007fh}UvS\u007fDrWvE")
            )
      );
      String s = this.spr_u203C_ == null && this.spr_u2019_.getColorModel() instanceof IndexColorModel
         ? sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016M;F'")
         : spr_u2523__u2157_/* $VF was: spr┣⅗ */(this.spr_u2019_.getSampleModel());
      if (s != null) {
         IIOMetadataNode iiometadatanode2 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("@@~Q\u007fDUNaLrU"));
         iiometadatanode2.setAttribute("value", s);
         iiometadatanode.appendChild(iiometadatanode2);
      }

      int[] aint = this.spr_u00AE_ != null ? this.spr_u00AE_ : this.spr_u2019_.getSampleModel().getSampleSize();
      IIOMetadataNode iiometadatanode3;
      (iiometadatanode3 = new IIOMetadataNode(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dJ+P\u000fF-p>N/O:")))
         .setAttribute("value", spr_u250D__u2158_/* $VF was: spr┍⅘ */(aint.length, aint));
      iiometadatanode.appendChild(iiometadatanode3);
      String s1;
      if (this.spr_u201D_ != null && !(s1 = spr_u250D__u2158_/* $VF was: spr┍⅘ */(this.spr_u2019_.getNumBands(), this.spr_u201D_)).equals(iiometadatanode3.getAttribute("value"))) {
         IIOMetadataNode iiometadatanode4 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("@HtOzGzBrOgczU`qvS@@~Q\u007fD"));
         iiometadatanode4.setAttribute("value", s1);
         iiometadatanode.appendChild(iiometadatanode4);
      }

      if (this.spr_u2026_ != null) {
         IIOMetadataNode iiometadatanode5 = new IIOMetadataNode(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fB2S3F\u0012p\u001d"));
         iiometadatanode5.setAttribute("value", spr_u250D__u2158_/* $VF was: spr┍⅘ */(this.spr_u2019_.getNumBands(), this.spr_u2026_));
         iiometadatanode.appendChild(iiometadatanode5);
      }

      return iiometadatanode;
   }

   @Override
   public IIOMetadataNode getStandardTextNode() {
      if (this.spr_u201C_.isEmpty()) {
         return null;
      }

      IIOMetadataNode iiometadatanode = new IIOMetadataNode("Text");

      for (sprohea sprohea : this.spr_u201C_) {
         IIOMetadataNode iiometadatanode1 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("uvYgd}UaX"));
         iiometadatanode.appendChild(iiometadatanode1);
         if (sprohea.spr_u2018_ != null) {
            iiometadatanode1.setAttribute("keyword", sprohea.spr_u2018_);
         }

         iiometadatanode1.setAttribute("value", sprohea.spr_u201D_);
         if (sprohea.spr_u2020_ != null) {
            iiometadatanode1.setAttribute("language", sprohea.spr_u2020_);
         }

         if (sprohea.spr_u2031_ != null) {
            iiometadatanode1.setAttribute("encoding", sprohea.spr_u2031_);
         }

         if (sprohea.spr_u203C_ != null) {
            iiometadatanode1.setAttribute(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("<L2S-F,P6L1"), sprohea.spr_u203C_);
         }
      }

      return iiometadatanode;
   }

   public static sprsfea spr_u2556__u2157_/* $VF was: spr╖⅗ */(ImageTypeSpecifier imagetypespecifier) {
      return new sprsfea(imagetypespecifier);
   }

   @Override
   public IIOMetadataNode getStandardChromaNode() {
      IIOMetadataNode iiometadatanode = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("PIaN~@"));
      ColorModel colormodel = this.spr_u203C_ != null ? null : this.spr_u2019_.getColorModel();
      sprugea sprugea = this.spr_u203C_ != null ? this.spr_u203C_ : spr_u258E__u2157_/* $VF was: spr▎⅗ */(colormodel.getColorSpace());
      int i = this.spr_u203C_ != null ? this.spr_u203C_.spr_u2013_ : colormodel.getNumComponents();
      IIOMetadataNode iiometadatanode1 = new IIOMetadataNode(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("`0O0Q\fS>@:w&S:"));
      iiometadatanode.appendChild(iiometadatanode1);
      iiometadatanode1.setAttribute("name", sprugea.toString());
      IIOMetadataNode iiometadatanode2 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("ofLPIrO}D\u007fR"));
      iiometadatanode2.setAttribute("value", String.valueOf(i));
      iiometadatanode.appendChild(iiometadatanode2);
      IIOMetadataNode iiometadatanode3 = new IIOMetadataNode(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dO>@4j,y:Q0"));
      iiometadatanode3.setAttribute("value", spr_u2031__u2158_/* $VF was: spr‱⅘ */(this.spr_u2021_));
      iiometadatanode.appendChild(iiometadatanode3);
      if (colormodel instanceof IndexColorModel || this.spr_u00A7_ != null) {
         IndexColorModel indexcolormodel = this.spr_u00A7_ != null ? this.spr_u00A7_ : (IndexColorModel)colormodel;
         IIOMetadataNode iiometadatanode4 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("qrMvUgD"));
         iiometadatanode.appendChild(iiometadatanode4);
         int j = 0;

         for (int k = j; k < indexcolormodel.getMapSize(); k = ++j) {
            IIOMetadataNode iiometadatanode5 = new IIOMetadataNode(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("s>O:W+F\u001aM+Q&"));
            iiometadatanode4.appendChild(iiometadatanode5);
            iiometadatanode5.setAttribute("index", Integer.toString(j));
            iiometadatanode5.setAttribute("red", Integer.toString(indexcolormodel.getRed(j)));
            iiometadatanode5.setAttribute("green", Integer.toString(indexcolormodel.getGreen(j)));
            iiometadatanode5.setAttribute("blue", Integer.toString(indexcolormodel.getBlue(j)));
            if (indexcolormodel.getTransparency() == 3) {
               iiometadatanode5.setAttribute("alpha", Integer.toString(indexcolormodel.getAlpha(j)));
            }
         }

         if (indexcolormodel.getTransparentPixel() != -1) {
            IIOMetadataNode iiometadatanode6 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("crBxFaNfOwh}EvY"));
            iiometadatanode.appendChild(iiometadatanode6);
            iiometadatanode6.setAttribute("value", Integer.toString(indexcolormodel.getTransparentPixel()));
         }
      }

      return iiometadatanode;
   }

   @Override
   public IIOMetadataNode getStandardDocumentNode() {
      IIOMetadataNode iiometadatanode = new IIOMetadataNode(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("g0@*N:M+"));
      if (this.spr_u2022_ != null) {
         IIOMetadataNode iiometadatanode1 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("g|S~@gwvS`H|O"));
         iiometadatanode.appendChild(iiometadatanode1);
         iiometadatanode1.setAttribute("value", this.spr_u2022_);
      }

      if (this.spr_u2122_ != null) {
         IIOMetadataNode iiometadatanode2 = new IIOMetadataNode(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("p*A6N>D:j1W:Q/Q:W>W6L1"));
         iiometadatanode.appendChild(iiometadatanode2);
         iiometadatanode2.setAttribute("value", this.spr_u2122_.toString());
      }

      if (this.spr_u2020_ != null) {
         IIOMetadataNode iiometadatanode3 = new IIOMetadataNode(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("h~@tDPSv@gH|OGH~D"));
         iiometadatanode.appendChild(iiometadatanode3);
         iiometadatanode3.setAttribute("year", String.valueOf(this.spr_u2020_.get(1)));
         iiometadatanode3.setAttribute("month", String.valueOf(this.spr_u2020_.get(2) + 1));
         iiometadatanode3.setAttribute("day", String.valueOf(this.spr_u2020_.get(5)));
         iiometadatanode3.setAttribute("hour", String.valueOf(this.spr_u2020_.get(11)));
         iiometadatanode3.setAttribute("minute", String.valueOf(this.spr_u2020_.get(12)));
         iiometadatanode3.setAttribute("second", String.valueOf(this.spr_u2020_.get(13)));
      }

      return iiometadatanode.hasChildNodes() ? iiometadatanode : null;
   }

   public sprqmca(sprsfea sprsfea) {
      sprdhea.spr_u2042__u2121_/* $VF was: spr⁂℡ */(sprsfea, sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("=V6O;F-"));
      this.spr_u2019_ = sprsfea.spr_u2525__u2120_/* $VF was: spr┥℠ */(sprsfea);
      this.spr_u203C_ = sprsfea.spr_u2528__u2120_/* $VF was: spr┨℠ */(sprsfea);
      this.spr_u2021_ = sprsfea.spr_u2021__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr‡﻿—﻿— */(sprsfea);
      this.spr_u00A7_ = sprsfea.spr_u253F__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┿﻿—﻿— */(sprsfea);
      this.spr_u00A9_ = sprsfea.spr_u25A6__u2120_/* $VF was: spr▦℠ */(sprsfea);
      this.spr_u2031_ = sprsfea.spr_u2505__u2120_/* $VF was: spr┅℠ */(sprsfea);
      this.spr_u2018_ = sprsfea.spr_u2588__u2120_/* $VF was: spr█℠ */(sprsfea);
      this.spr_u00AE_ = sprsfea.spr_u2031_;
      this.spr_u201D_ = sprsfea.spr_u21C6__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⇆﻿—﻿— */(sprsfea);
      this.spr_u2026_ = sprsfea.spr_u2122__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr™﻿—﻿— */(sprsfea);
      this.spr_u2046_ = sprsfea.spr_u2109__u2120_/* $VF was: spr℉℠ */(sprsfea);
      this.spr_u00B6_ = sprsfea.spr_u2513__u2120_/* $VF was: spr┓℠ */(sprsfea);
      this.spr_u2022_ = sprsfea.spr_u251D__u2120_/* $VF was: spr┝℠ */(sprsfea);
      this.spr_u2020_ = sprsfea.spr_u2447__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⑇﻿—﻿— */(sprsfea);
      this.spr_u2122_ = sprsfea.spr_u2520__u2120_/* $VF was: spr┠℠ */(sprsfea);
      this.spr_u201C_ = sprsfea.spr_u2544__u2120_/* $VF was: spr╄℠ */(sprsfea);
   }

   private static String spr_u250D__u2158_(int arg0, int... arg1) {
      StringBuilder var2 = new StringBuilder();

      int var3;
      for(int var10000 = var3 = 0; var10000 < arg0; var10000 = var3) {
         if (var2.length() > 0) {
            var2.append(' ');
         }

         int var10002 = var3 % arg1.length;
         ++var3;
         var2.append(arg1[var10002]);
      }

      return var2.toString();
   }


    private static /* synthetic */ sprugea spr_u258E__u2157_(ColorSpace arg0) {
        switch (arg0.getType()) {
            case 0: {
                return sprugea.spr_u00AC_;
            }
            case 1: {
                return sprugea.spr_u2020_;
            }
            case 2: {
                return sprugea.spr_u201D_;
            }
            case 3: {
                return sprugea.spr_uFEFF__u2014_;
            }
            case 4: {
                return sprugea.spr_uFE3B_;
            }
            case 5: {
                return sprugea.spr_u2019_;
            }
            case 6: {
                return sprugea.spr_u2026_;
            }
            case 7: {
                return sprugea.spr_u2022_;
            }
            case 8: {
                return sprugea.spr_u203C_;
            }
            case 9: {
                return sprugea.spr_u00B6_;
            }
            case 11: {
                return sprugea.spr_u2021_;
            }
        }
        int n = arg0.getNumComponents();
        if (n == 1) {
            return sprugea.spr_u2026_;
        }
        if (n < 16) {
            return sprugea.valueOf((String)new StringBuilder().insert(0, sprtkm.spr_u2156__u201C_((String)"d\u001am\u001aq\u0016`\u0000")).append(Integer.toHexString(n)).append(sprxub.spr_u2156__u201C_((String)"b_s")).toString());
        }
        throw new IllegalArgumentException(new StringBuilder().insert(0, sprtkm.spr_u2156__u201C_((String)"\nM4M0T1\u0003\u001cL3L-p/B<F\u007fW&S:\u0019\u007f")).append(arg0).toString());
    }

    private static /* synthetic */ String spr_u2523__u2157_(SampleModel arg0) {
        switch (arg0.getDataType()) {
            case 2: 
            case 3: {
                if (arg0 instanceof ComponentSampleModel) {
                    return sprtkm.spr_u2156__u201C_((String)"p6D1F;j1W:D-B3");
                }
            }
            case 0: 
            case 1: {
                return sprxub.spr_u2156__u201C_((String)"FO`HtOvEZOgDtSrM");
            }
            case 4: 
            case 5: {
                return sprtkm.spr_u2156__u201C_((String)"q:B3");
            }
        }
        return null;
    }
}
