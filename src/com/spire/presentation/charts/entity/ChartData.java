package com.spire.presentation.charts.entity;

import com.spire.presentation.collections.CellRanges;
import com.spire.presentation.packages.sprolba;
import com.spire.presentation.packages.sprwuba;

public class ChartData {
   private sprwuba spr_u201D_;
   private int spr_u2031_ = 0;

   public CellRanges get(int i, int j, int k, int l) throws Exception {
      CellRanges cellranges = new CellRanges();

      int a;
      int ax;
      for (int l1 = a = i; l1 <= k; l1 = ++a) {
         for (int k1 = ax = j; k1 <= l; k1 = ax) {
            cellranges.add(this.spr_u201D_.spr_u2551__u3020_/* $VF was: spr║〠 */().spr_u250B__u3027_/* $VF was: spr┋〧 */(this.spr_u2031_, a, ax++));
         }
      }

      return cellranges;
   }

   public void clear(int i, int j, int k, int l) throws Exception {
      int a;
      int ax;
      for (int l1 = a = i; l1 < k; l1 = ++a) {
         for (int k1 = ax = j; k1 < l; k1 = ax) {
            this.spr_u201D_.spr_u2551__u3020_/* $VF was: spr║〠 */().spr_u250B__u3027_/* $VF was: spr┋〧 */(this.spr_u2031_, a, ax++).setValue("");
         }
      }
   }

   public CellRanges get(String s, String s1) throws Exception {
      sprolba a = this.spr_u201D_.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u2534_/* $VF was: spr┴ */(this.spr_u2031_).spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u251A_/* $VF was: spr┚ */(s);
      sprolba ax = this.spr_u201D_.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u2534_/* $VF was: spr┴ */(this.spr_u2031_).spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u251A_/* $VF was: spr┚ */(s1);
      return this.get(a.spr_u21AE__u2541_/* $VF was: spr↮╁ */(), a.spr_u250E__u2540_/* $VF was: spr┎╀ */(), ax.spr_u21AE__u2541_/* $VF was: spr↮╁ */(), ax.spr_u250E__u2540_/* $VF was: spr┎╀ */());
   }

   public CellRanges get(int i, int j, int k, int l, int i1) throws Exception {
      CellRanges cellranges = new CellRanges();

      int a;
      int ax;
      for (int i2 = a = j; i2 <= l; i2 = ++a) {
         for (int l1 = ax = k; l1 <= i1; l1 = ax) {
            cellranges.add(this.spr_u201D_.spr_u2551__u3020_/* $VF was: spr║〠 */().spr_u250B__u3027_/* $VF was: spr┋〧 */(i, a, ax++));
         }
      }

      return cellranges;
   }

   public CellRange get(int i, String s) throws Exception {
      return this.spr_u201D_.spr_u2551__u3020_/* $VF was: spr║〠 */().spr_u06E9__u3020_/* $VF was: spr۩〠 */(i, s);
   }

   public CellRange get(String s) throws Exception {
      return this.spr_u201D_.spr_u2551__u3020_/* $VF was: spr║〠 */().spr_u06E9__u3020_/* $VF was: spr۩〠 */(this.spr_u2031_, s);
   }

   public CellRanges get(int i, String s, String s1) throws Exception {
      sprolba a = this.spr_u201D_.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u2534_/* $VF was: spr┴ */(i).spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u251A_/* $VF was: spr┚ */(s);
      sprolba ax = this.spr_u201D_.spr_u2020_.spr_u250E__u3004_/* $VF was: spr┎〄 */().spr_u2534_/* $VF was: spr┴ */(i).spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u251A_/* $VF was: spr┚ */(s1);
      return this.get(i, a.spr_u21AE__u2541_/* $VF was: spr↮╁ */(), a.spr_u250E__u2540_/* $VF was: spr┎╀ */(), ax.spr_u21AE__u2541_/* $VF was: spr↮╁ */(), ax.spr_u250E__u2540_/* $VF was: spr┎╀ */());
   }

   public ChartData(sprwuba sprwuba) {
      this.spr_u201D_ = sprwuba;
   }

   public CellRange get(int i, int j) throws Exception {
      return this.spr_u201D_.spr_u2551__u3020_/* $VF was: spr║〠 */().spr_u250B__u3027_/* $VF was: spr┋〧 */(this.spr_u2031_, i, j);
   }
}
