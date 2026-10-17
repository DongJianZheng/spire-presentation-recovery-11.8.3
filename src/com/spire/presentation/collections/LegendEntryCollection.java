package com.spire.presentation.collections;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.TextCharacterProperties;
import com.spire.presentation.charts.LegendEntry;
import com.spire.presentation.charts.entity.ChartLegend;
import com.spire.presentation.packages.sprdfca;
import com.spire.presentation.packages.sprisq;
import com.spire.presentation.packages.sprxbca;
import java.util.Iterator;

public class LegendEntryCollection extends sprisq {
   public ChartLegend spr_u2031_;

   @Override
   public int size() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size();
   }

   @Override
   public void removeAt(int i) {
      super.removeAt(i);
   }

   public int spr_u258F__u2109_/* $VF was: spr▏℉ */(LegendEntry legendentry) {
      Iterator iterator = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator.hasNext()) {
         LegendEntry a;
         if ((a = (LegendEntry)iterator.next()).spr_u203C_.spr_u201D_ == legendentry.spr_u203C_.spr_u201D_) {
            return this.spr_u2595__u2109_/* $VF was: spr▕℉ */(a);
         }
      }

      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(legendentry);
   }

   public int getCount() {
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().size();
   }

   public int spr_u25A9__u3004_/* $VF was: spr▩〄 */(String s, int i) {
      Iterator iterator = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator.hasNext()) {
         LegendEntry a;
         if ((a = (LegendEntry)iterator.next()).spr_u203C_.spr_u201D_ == i) {
            return this.spr_u2595__u2109_/* $VF was: spr▕℉ */(a);
         }
      }

      LegendEntry legendentry1 = new LegendEntry();
      legendentry1.spr_u2031_ = new sprxbca(null);

      LegendEntry legendentry2;
      label28: {
         try {
            legendentry1.spr_u2031_.setText(s);
         } catch (DocumentEditException documenteditexception) {
            legendentry2 = legendentry1;
            documenteditexception.printStackTrace();
            break label28;
         }

         legendentry2 = legendentry1;
      }

      legendentry2.spr_u2031_.spr_u257D__u3028_/* $VF was: spr╽〨 */().getDefaultCharacterProperties().spr_u2031_.spr_u2153__u2156_/* $VF was: spr⅓⅖ */(true);
      TextCharacterProperties textcharacterproperties;
      float f;
      ParagraphEx paragraphex;
      if ((paragraphex = this.spr_u2031_.spr_u00B6_.getParagraphs().get(0)) != null
         && (textcharacterproperties = paragraphex.getDefaultCharacterProperties()) != null
         && (f = textcharacterproperties.getFontHeight()) != Float.NaN) {
         legendentry1.spr_u2031_.spr_u257D__u3028_/* $VF was: spr╽〨 */().getDefaultCharacterProperties().spr_u2031_.spr_u201C_ = f;
      }

      legendentry1.spr_u203C_ = new sprdfca();
      legendentry1.spr_u203C_.spr_u201D_ = i;
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(legendentry1);
   }

   public void spr_u00A7__u3004_/* $VF was: spr§〄 */(LegendEntry legendentry) {
      this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u2527__u00AC_/* $VF was: spr┧¬ */(legendentry);
   }

   public int spr_u2595__u2109_/* $VF was: spr▕℉ */(LegendEntry legendentry) {
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().indexOf(legendentry);
   }

   public LegendEntry get(int i) {
      return (LegendEntry)this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }
}
