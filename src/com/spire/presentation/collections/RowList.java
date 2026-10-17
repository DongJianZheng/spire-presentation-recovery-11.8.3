package com.spire.presentation.collections;

import com.spire.presentation.Cell;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.TableColumn;
import com.spire.presentation.TableRow;
import com.spire.presentation.packages.sprdgca;
import com.spire.presentation.packages.sprdwaa;
import com.spire.presentation.packages.sprfkba;
import com.spire.presentation.packages.sprlhca;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprwvn;
import java.util.ArrayList;
import java.util.Arrays;

public class RowList implements sproq {
   public ArrayList spr_u2031_ = new ArrayList();

   @Override
   public sprtca iterator() {
      return null;
   }

   public int getCount() {
      return this.spr_u2031_.size() - 1;
   }

   public int append(TableRow tablerow) throws DocumentEditException, sprdwaa {
      return this.spr_u2541__u3004_/* $VF was: spr╁〄 */(tablerow, true);
   }

   public int spr_u2541__u3004_/* $VF was: spr╁〄 */(TableRow tablerow, boolean i) throws DocumentEditException, sprdwaa {
      int a;
      this.spr_u3181__u3004_/* $VF was: sprㆁ〄 */(a = this.getCount(), tablerow, (boolean)i);
      return a;
   }

   public void removeAt(int i, boolean j) throws DocumentEditException {
      TableRow a;
      sprdgca sprdgca = (a = this.get(i)).spr_u2020_;
      int k = i + 1;
      int i3;
      if (!j) {
         int j2;
         for (int j3 = j2 = 0; j3 < a.getCount(); j3 = ++j2) {
            Cell cell3;
            if ((cell3 = (Cell)((com.spire.presentation.CellCollection)a).spr_u203C_.get(j2)) != null) {
               if (cell3.getRowSpan() > 1) {
                  sprwvn sprwvn = sprdgca.getColumnsList().spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(cell3.getFirstColumnIndex()).spr_u203C_;
                  if (cell3.getFirstRowIndex() + 1 <= sprwvn.size()) {
                     Cell cell5 = (Cell)sprwvn.get(cell3.getFirstRowIndex() + 1);
                     cell5.spr_u2046__u2158_/* $VF was: spr⁆⅘ */(cell3);
                     cell5.spr_u00AE_ = cell3.getRowSpan() - 1;
                     cell5.spr_u2042_ = null;

                     int ax;
                     for (int k3 = ax = cell5.getFirstRowIndex() + 1; k3 < sprwvn.size(); k3 = ++ax) {
                        Cell axx;
                        if ((axx = (Cell)sprwvn.get(ax)).spr_u2042_ == cell3) {
                           axx.spr_u2042_ = cell5;
                        }
                     }

                     if (cell3.getColSpan() > 1) {
                        cell5.spr_u2031_ = cell3.getColSpan();

                        for (int l3 = ax = cell3.getFirstRowIndex() + 1; l3 < cell3.getFirstRowIndex() + cell3.getRowSpan(); l3 = ++ax) {
                           sprwvn sprwvnx = ((com.spire.presentation.CellCollection)sprdgca.getTableRows().spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax)).spr_u203C_;

                           int axx;
                           for (int i4 = axx = cell3.getFirstColumnIndex() + 1; i4 < cell3.getFirstColumnIndex() + cell3.getColSpan(); i4 = ++axx) {
                              Cell axxx;
                              if ((axxx = (Cell)sprwvnx.get(axx)).spr_u252C__u2157_/* $VF was: spr┬⅗ */() == cell3) {
                                 axxx.spr_u2042_ = cell5;
                              }
                           }
                        }
                     }
                  }
               }

               if (cell3.spr_u2042_ != null && cell3.getRowSpan() == 1 && cell3.spr_u252C__u2157_/* $VF was: spr┬⅗ */().getColSpan() == 1) {
                  cell3.spr_u2042_.spr_u00AE_--;
               }

               if (cell3.spr_u2042_ != null && cell3.getRowSpan() == 1 && cell3.spr_u252C__u2157_/* $VF was: spr┬⅗ */().getColSpan() > 1) {
                  cell3.spr_u2042_.spr_u00AE_--;
                  j2 = j2 + cell3.spr_u2042_.getColSpan() - 1;
               }
            }
         }

         i3 = i;
      } else {
         label147:
         do {
            int l = i;
            TableRow tablerow1 = this.get(i);

            int ax;
            for (int l4 = ax = 0; l4 < tablerow1.getCount(); l4 = ++ax) {
               Cell axx;
               int axxx;
               if ((axx = tablerow1.get(ax)).getRowSpan() > 1 && axx.spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */() != tablerow1 && (axxx = axx.getFirstRowIndex()) < i) {
                  i = axxx;
                  i3 = l;
                  continue label147;
               }
            }

            i3 = l;
         } while (i3 != i);

         label135:
         while (true) {
            int i2 = k;
            TableRow tablerow2 = this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k);
            int k2;
            i3 = k2 = 0;

            while (true) {
               if (i3 < tablerow2.getCount()) {
                  Cell cell4;
                  if ((cell4 = tablerow2.get(k2)).getRowSpan() <= 1 || cell4.spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */() == tablerow2) {
                     i3 = ++k2;
                     continue;
                  }

                  k = cell4.getFirstRowIndex() + cell4.getRowSpan();
                  i3 = i2;
               } else {
                  i3 = i2;
               }

               if (i3 == k) {
                  i3 = i;
                  break label135;
               }
               break;
            }
         }
      }

      if (i3 == 0 && k == this.getCount() + 1) {
         sprdgca.spr_u00AC_.remove(sprdgca);
      } else {
         double d0 = this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k).spr_u201D_ - this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i).spr_u201D_;
         sprovja.spr_u252E__u2444__uFEFF__u2014_/* $VF was: spr┮⑄﻿— */(this.spr_u2031_, i, k - i);

         int l2;
         for (int j4 = l2 = 0; j4 < sprdgca.getColumnsList().getCount() + 1; j4 = l2) {
            sprwvn sprwvnxx = sprdgca.getColumnsList().spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l2).spr_u203C_;
            l2++;
            sprwvnxx.spr_u2523__u2510_/* $VF was: spr┣┐ */(i, k - i);
         }

         for (int k4 = l2 = i; k4 < this.getCount() + 1; k4 = l2) {
            TableRow tablerow3 = this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l2);
            l2++;
            tablerow3.spr_u201D_ -= d0;
         }
      }
   }

   public TableRow spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(int i) {
      return (TableRow)this.spr_u2031_.get(i);
   }

   public void spr_u3181__u3004_/* $VF was: sprㆁ〄 */(int i, TableRow tablerow, boolean j) throws DocumentEditException, sprdwaa {
      sprdgca sprdgca = tablerow.spr_u2020_;
      if (this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(0).spr_u2020_ != sprdgca) {
         throw new DocumentEditException(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u000b$\u0004'\u0010'\f6B6\u0003 \u000e'\u0011l"));
      }

      if (i >= 0 && i <= this.getCount()) {
         if (i > 0) {
            TableRow tablerow1 = this.get(i - 1);
            int k = 0;
            int l = ((com.spire.presentation.CellCollection)tablerow1).spr_u203C_.size() - 1;
            int k8 = k;

            while (k8 < l) {
               Cell a;
               if ((a = tablerow1.get(k)).getFirstRowIndex() + a.getRowSpan() > i) {
                  throw new sprdwaa(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u00070\u0005'\u0006b\u0001'\u000e.\u0011l"));
               }

               k8 = k += a.getColSpan();
            }
         }

         int j3;
         int k3 = (j3 = tablerow.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(0).getFirstRowIndex()) + 1;
         int l3 = tablerow.getCount();
         int l5;
         if (!j) {
            int k4;
            for (int i6 = k4 = 0; i6 < l3; i6 = ++k4) {
               if (tablerow.get(k4).getRowSpan() > 1) {
                  throw new DocumentEditException(sprlhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("-*\u0016,\u000b;\u0007\u007f\u00100\u0015q"));
               }
            }

            l5 = k3;
         } else {
            label159:
            do {
               int i4 = j3;
               TableRow tablerow2 = this.get(j3);

               int a;
               for (int j5 = a = 0; j5 < tablerow2.getCount(); j5 = ++a) {
                  Cell ax;
                  int axx;
                  if ((ax = tablerow2.get(a)).getRowSpan() > 1 && ax.spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */() != tablerow2 && (axx = ax.getFirstRowIndex()) < j3) {
                     j3 = axx;
                     l5 = i4;
                     continue label159;
                  }
               }

               l5 = i4;
            } while (l5 != j3);

            label147:
            do {
               int j4 = k3;
               TableRow tablerow4 = this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k3);

               int l4;
               for (int k5 = l4 = 0; k5 < tablerow4.getCount(); k5 = ++l4) {
                  Cell cell4;
                  if ((cell4 = tablerow4.get(l4)).getRowSpan() > 1 && cell4.spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */() != tablerow4) {
                     k3 = cell4.getFirstRowIndex() + cell4.getRowSpan();
                     l5 = j4;
                     continue label147;
                  }
               }

               l5 = j4;
            } while (l5 != k3);

            l5 = k3;
         }

         TableRow[] atablerow2 = new TableRow[l5 - j3];
         int i9 = 1;
         TableRow[] atablerow = atablerow2;
         double d1 = this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k3).spr_u201D_ - this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j3).spr_u201D_;

         int i5;
         for (int j6 = i5 = 0; j6 < atablerow.length; j6 = i5) {
            int l8 = i5;
            TableRow tablerow8 = this.get(j3 + i5);
            i5++;
            atablerow[l8] = tablerow8;
         }

         TableRow[] atablerow3 = new TableRow[atablerow.length];
         i9 = 1;
         TableRow[] atablerow1 = atablerow3;
         double d2 = this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i).spr_u201D_;
         double d0 = atablerow[0].spr_u201D_;

         int a;
         for (int k6 = a = 0; k6 < atablerow.length; k6 = a) {
            TableRow ax = atablerow1[a] = new TableRow(sprdgca);
            ax.spr_u201D_ = d2 + atablerow[a].spr_u201D_ - d0;
            ax.spr_u2584__u3028_/* $VF was: spr▄〨 */(atablerow[a].spr_u2019__u3028_/* $VF was: spr’〨 */());
            a++;
            ((com.spire.presentation.CellCollection)ax).spr_u203C_.spr_u233A__u2510_/* $VF was: spr⌺┐ */(((com.spire.presentation.CellCollection)tablerow).spr_u203C_);
         }

         this.spr_u2031_.addAll(i, Arrays.asList(atablerow1));
         a = 0;

         for (int l6 = a; l6 <= l3; l6 = ++a) {
            TableColumn tablecolumn;
            (tablecolumn = tablerow.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(a).spr_u2155__u2157_/* $VF was: spr⅕⅗ */()).spr_u203C_.addAll(i, Arrays.asList(atablerow));
            int ax = 0;

            for (int i7 = ax; i7 < atablerow1.length; i7 = ax) {
               ((com.spire.presentation.CellCollection)atablerow1[ax]).spr_u203C_.set(a, new Cell(atablerow1[ax], tablecolumn));
               i9 = i + ax;
               sprwvn sprwvn = ((com.spire.presentation.CellCollection)atablerow1[ax]).spr_u203C_;
               ax++;
               tablecolumn.spr_u203C_.set(i9, sprwvn.get(a));
            }
         }

         for (int j7 = a = i + atablerow1.length; j7 < this.getCount() + 1; j7 = a) {
            TableRow tablerow7 = this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(a);
            a++;
            tablerow7.spr_u201D_ += d1;
         }

         for (int k7 = a = 0; k7 < atablerow.length; k7 = ++a) {
            TableRow tablerow5 = atablerow[a];
            TableRow tablerow6 = atablerow1[a];

            int ax;
            for (int l7 = ax = 0; l7 <= l3; l7 = ++ax) {
               Cell axx;
               if ((axx = tablerow5.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax)).spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
                  Cell cell3 = tablerow6.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax);
                  int j2 = a + axx.spr_u00AE_;
                  int k2 = ax + axx.spr_u2031_;

                  int axxx;
                  int axxxx;
                  for (int i8 = axxx = a; i8 < j2; i8 = ++axxx) {
                     for (int j8 = axxxx = ax; j8 < k2; j8 = axxxx) {
                        atablerow1[axxx].spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxx++).spr_u2042_ = cell3;
                     }
                  }

                  cell3.spr_u2042_ = null;
                  cell3.spr_u2031_ = axx.spr_u2031_;
                  cell3.spr_u00AE_ = axx.spr_u00AE_;
                  cell3.spr_u2046__u2158_/* $VF was: spr⁆⅘ */(axx);
               }
            }
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprlhca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "5-\r1\u0005\u007f\u000b1\u0006:\u001a\u007f\r9B-\r(oU2>\u0010>\u000f:\u0016:\u0010\u007f\f>\u000f:X\u007f\u000b1\u0006:\u001aRh\u000f\u0003-\u00032\u0007+\u0007-B)\u00033\u0017:X\u007f"
                  )
               )
               .append(i)
               .toString()
         );
      }
   }

   public TableRow get(int i) {
      if (i >= 0 && i <= this.getCount()) {
         return (TableRow)this.spr_u2031_.get(i);
      }

      String s = sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "4\u0003.\u0017'B-\u0004b\u000b,\u0006'\u001ab_b\u0019r\u001fb\u000b1B-\u00176B-\u0004b\u0010#\f%\u0007bRlL9S?"
      );
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = i;
      aobject[1] = this.getCount();
      throw new IndexOutOfBoundsException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
   }

   public void insert(int i, TableRow tablerow) throws DocumentEditException, sprdwaa {
      this.spr_u3181__u3004_/* $VF was: sprㆁ〄 */(i, tablerow, true);
   }
}
