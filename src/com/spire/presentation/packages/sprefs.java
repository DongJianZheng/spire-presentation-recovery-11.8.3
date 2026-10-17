package com.spire.presentation.packages;

public final class sprefs {
   private sprdjs spr_u201D_;
   private sprpjs spr_u2031_;

   public sprefs(sprpjs sprpjs) {
      this.spr_u2031_ = sprpjs;
      this.spr_u201D_ = new sprdjs();
   }

   public sprpjs spr_u222B__u2547_/* $VF was: spr∫╇ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 3 ^ 5;
      int l1 = 5 << 4 ^ 5 << 1;
      int i2 = 5 << 4 ^ 5 << 1;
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

   public void spr_u252C__u2546_/* $VF was: spr┬╆ */() {
      sprrgs sprrgs = this.spr_u222B__u2547_/* $VF was: spr∫╇ */().spr_u251D__u2546_/* $VF was: spr┝╆ */().spr_u257F__u2546_/* $VF was: spr╿╆ */();
      spruns a = sprrgs.spr_u2447__u2546_/* $VF was: spr⑇╆ */();
      sprhns[][] ax = sprrgs.spr_u2023__u2547_/* $VF was: spr‣╇ */();
      this.spr_u250D__u2546_/* $VF was: spr┍╆ */(a);
      this.spr_u2013__u2547_/* $VF was: spr–╇ */(a, ax);
      this.spr_u2157__u2546_/* $VF was: spr⅗╆ */(a, ax);
      this.spr_u203B__u2546_/* $VF was: spr※╆ */();
      this.spr_u2122__u2546_/* $VF was: spr™╆ */();
      this.spr_u2592__u2546_/* $VF was: spr▒╆ */();
   }

   public sprdjs spr_u21A1__u2547_/* $VF was: spr↡╇ */() {
      return this.spr_u201D_;
   }

   private void spr_u203B__u2546_/* $VF was: spr※╆ */() {
      int count = this.spr_u21A1__u2547_().spr_u2593__u00AC_();
      for (int i = 0; i < count; i++) {
         this.spr_u21A1__u2547_().spr_u2534_(i).spr_u201D_.spr_u2046__u2546_(new sprsms());
      }
      this.spr_u21A1__u2547_().spr_u2046__u2546_(new sprels());

      for (int i = 0; i < this.spr_u21A1__u2547_().spr_u2593__u00AC_() - 1; i++) {
         sprqhs current = this.spr_u21A1__u2547_().spr_u2534_(i);
         sprqhs next = this.spr_u21A1__u2547_().spr_u2534_(i + 1);
         if (sprqks.spr_u224C__u2547_(current, next)) {
            int children = current.spr_u201D_.spr_u2593__u00AC_();
            if (children == next.spr_u201D_.spr_u2593__u00AC_()) {
               boolean equal = true;
               for (int j = 0; j < children; j++) {
                  if (current.spr_u201D_.spr_u2534_(j).spr_u258E__u2546_()
                        != next.spr_u201D_.spr_u2534_(j).spr_u258E__u2546_()) {
                     equal = false;
                     break;
                  }
               }
               if (equal) {
                  this.spr_u21A1__u2547_().spr_u233B__u00A9_(i-- + 1);
               }
            }
         }
      }
   }

   private void spr_u2122__u2546_/* $VF was: spr™╆ */() {
      int rowCount = this.spr_u21A1__u2547_().spr_u2593__u00AC_();
      for (int i = 0; i < rowCount; i++) {
         sprqhs row = this.spr_u21A1__u2547_().spr_u2534_(i);
         for (int j = 0; j < row.spr_u201D_.spr_u2593__u00AC_(); j++) {
            row.spr_u201D_.spr_u2534_(j).spr_u21A0__u2547_().spr_u2587__u2546_(row);
         }
      }
   }

   private void spr_u2592__u2546_/* $VF was: spr▒╆ */() {
      sprfjs shapes = this.spr_u222B__u2547_().spr_u2541__u2545_();
      int count = shapes.spr_u2593__u00AC_();
      for (int i = 0; i < count; i++) {
         sprogs shape = shapes.spr_u2534_(i);
         if (shape.spr_u21A0__u2547_().spr_u21A1__u2547_().spr_u2593__u00AC_() > 0) {
            sprwgs.spr_u322F__u20E0__u2546_(shape);
         }
      }
      for (int i = 0; i < count; i++) {
         sprogs shape = shapes.spr_u2534_(i);
         if (shape.spr_u21A0__u2547_().spr_u21A1__u2547_().spr_u2593__u00AC_() == 0) {
            sprwgs.spr_u322F__u20E0__u2546_(shape);
         }
      }
   }

   private void spr_u2157__u2546_/* $VF was: spr⅗╆ */(spruns crosses, sprhns[][] pixels) {
      sprrgs grid = this.spr_u222B__u2547_().spr_u251D__u2546_().spr_u257F__u2546_();
      sprfjs shapes = this.spr_u222B__u2547_().spr_u2541__u2545_();
      sprwvn candidates = new sprwvn(4);
      for (int i = 0; i < crosses.spr_u2593__u00AC_(); i++) {
         sprgvja point = crosses.spr_u2534_(i);
         int x = point.spr_u2546__uFEFF__u2014_();
         int y = point.spr_u3181_();
         candidates.clear();
         candidates.add(Short.valueOf(pixels[x][y].spr_u201D_));
         candidates.add(Short.valueOf(pixels[x + 1][y].spr_u201D_));
         candidates.add(Short.valueOf(pixels[x][y + 1].spr_u201D_));
         candidates.add(Short.valueOf(pixels[x + 1][y + 1].spr_u201D_));
         candidates.spr_u2500__u222B_();

         for (int j = 0; j < candidates.size() - 1; j++) {
            if (Integer.parseInt(candidates.get(j).toString()) == -10) {
               candidates.clear();
               break;
            }
            if (candidates.get(j) == candidates.get(j + 1)) {
               candidates.removeAt(j--);
            }
         }

         if (candidates.size() != 3
               || pixels[x][y].spr_u201D_ != pixels[x + 1][y + 1].spr_u201D_
                  && pixels[x + 1][y].spr_u201D_ != pixels[x][y + 1].spr_u201D_) {
            if (candidates.size() == 3) {
               sprogs[] triangle = new sprogs[3];
               triangle[0] = shapes.spr_u2534_((Integer)candidates.get(0));
               triangle[1] = shapes.spr_u2534_((Integer)candidates.get(1));
               triangle[2] = shapes.spr_u2534_((Integer)candidates.get(2));
               sprqhs row = sprlhs.spr_u2544__u2546_(triangle, grid, point);
               if (row != null) {
                  row.spr_u201D_.spr_uFE3C__u2547_(triangle[0]);
                  row.spr_u201D_.spr_uFE3C__u2547_(triangle[1]);
                  row.spr_u201D_.spr_uFE3C__u2547_(triangle[2]);
                  this.spr_u21A1__u2547_().spr_uFE3B__u2546_(row);
               }
            } else if (candidates.size() == 4) {
               sprres.spr_u2501__u2546_(this, crosses, i, candidates);
            }
         }
      }
   }

   private void spr_u2013__u2547_/* $VF was: spr–╇ */(spruns crosses, sprhns[][] pixels) {
      sprrgs grid = this.spr_u222B__u2547_().spr_u251D__u2546_().spr_u257F__u2546_();
      for (int i = 0; i < crosses.spr_u2593__u00AC_(); i++) {
         sprgvja point = crosses.spr_u2534_(i);
         for (int dx = 0; dx <= 1; dx++) {
            for (int dy = 0; dy <= 1; dy++) {
               int x = point.spr_u2546__uFEFF__u2014_() + dx;
               int y = point.spr_u3181_() + dy;
               short value = pixels[x][y].spr_u201D_;
               if (point.spr_u3181_() >= 1 && point.spr_u2546__uFEFF__u2014_() >= 1
                     && point.spr_u3181_() < grid.spr_u2525__uFEFF__u2014_() - 2
                     && point.spr_u2546__uFEFF__u2014_() < grid.spr_u222B__u00AC_() - 2
                     && pixels[x][y - 1].spr_u201D_ != value
                     && pixels[x + 1][y].spr_u201D_ != value
                     && pixels[x][y + 1].spr_u201D_ != value
                     && pixels[x - 1][y].spr_u201D_ != value
                     && pixels[x + 1][y - 1].spr_u201D_ != value
                     && pixels[x + 1][y + 1].spr_u201D_ != value
                     && pixels[x - 1][y + 1].spr_u201D_ != value
                     && pixels[x - 1][y - 1].spr_u201D_ != value) {
                  pixels[x][y].spr_u201D_ = pixels[x - 1][y].spr_u201D_;
                  pixels[x][y].spr_u2031_ = pixels[x - 1][y].spr_u2031_;
               }
            }
         }
      }
   }

   private void spr_u250D__u2546_/* $VF was: spr┍╆ */(spruns items) {
      this.spr_u222B__u2547_().spr_u251D__u2546_().spr_u257F__u2546_()
         .spr_u2447__u2546_().spr_u2046__u2546_(new sprdos(null));
      for (int i = 0; i < items.spr_u232D__u2507_() - 1; i++) {
         if (items.spr_u2534_(i).equals(items.spr_u2534_(i + 1))) {
            items.spr_u233B__u00A9_(i-- + 1);
         }
      }
   }
}
