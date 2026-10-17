package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ILayout;
import com.spire.presentation.SlideLayoutType;
import com.spire.presentation.collections.IMasterLayouts;
import java.util.Iterator;

public class sprirba implements IMasterLayouts {
   private static byte[] spr_u2026_;
   private static byte[][] spr_u203C_;
   public sprwvn spr_u201D_ = new sprwvn();
   public Object spr_u2031_;

   public sprirba(Object object) {
      this.spr_u2031_ = object;
   }

   static {
      byte[][] abyte1 = new byte[SlideLayoutType.values().length][];
      boolean flag = true;
      spr_u203C_ = abyte1;
      byte[] abyte = new byte[0];
      flag = true;
      spr_u2026_ = abyte;
   }

   @Override
   public int getCount() {
      return this.spr_u201D_.size();
   }

   public void spr_u2556__u3004_/* $VF was: spr╖〄 */(sprzlca sprzlca) {
      sprirba sprirba;
      if (this.spr_u2031_ instanceof sprwmca) {
         ((sprwmca)this.spr_u2031_).spr_u222F__u2026_/* $VF was: spr∯… */().spr_u224C__u2155_/* $VF was: spr≌⅕ */().spr_u201D_.remove(sprzlca);
         sprirba = this;
         this.spr_u201D_.remove(sprzlca);
      } else {
         if (this.spr_u2031_ instanceof sprrbca) {
            sprzlca.spr_u2585__u2153_/* $VF was: spr▅⅓ */().spr_u2018_.spr_u201D_.remove(sprzlca);
            this.spr_u201D_.remove(sprzlca);
         }

         sprirba = this;
      }

      sprirba.spr_u215B__u3004_/* $VF was: spr⅛〄 */(sprzlca);
   }

   public void spr_u25A1__u3004_/* $VF was: spr□〄 */(int i, sprzlca sprzlca) {
      this.spr_u201D_.add(i, sprzlca);
   }

   @Override
   public void removeMasterLayout(int i) {
      this.spr_u201D_.removeAt(i);
   }

   public int spr_u3020__u2109_/* $VF was: spr〠℉ */(sprzlca sprzlca) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprzlca);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
   }

   @Override
   public ILayout get(int i) {
      return (sprzlca)this.spr_u201D_.get(i);
   }

   public void spr_u215B__u3004_/* $VF was: spr⅛〄 */(sprzlca sprzlca) {
      this.spr_u201D_.remove(sprzlca);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2031_ instanceof sprwmca) {
         sprrbca sprrbca = ((sprwmca)this.spr_u2031_).spr_u222F__u2026_/* $VF was: spr∯… */();
         Iterator a;
         Iterator iterator1 = a = ((Iterable)this).iterator();

         while (iterator1.hasNext()) {
            sprzlca ax = (sprzlca)a.next();
            iterator1 = a;
            sprrbca.spr_u224C__u2155_/* $VF was: spr≌⅕ */().spr_u201D_.remove(ax);
         }
      } else if (this.spr_u2031_ instanceof sprrbca) {
         try {
            throw new DocumentEditException(sprose.spr_u2156__u201C_/* $VF was: spr⅖“ */("H9)!l,z9)\"g()!h4f8}>) |>}m`#)={(z(g9h9`\"gc"));
         } catch (DocumentEditException documenteditexception) {
            documenteditexception.printStackTrace();
         }
      }

      this.spr_u201D_.clear();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] spr_u2121__u3004_/* $VF was: spr℡〄 */(SlideLayoutType slidelayouttype) throws Exception {
      byte a;
      if ((a = slidelayouttype.getValue()) >= 0 && a < spr_u203C_.length) {
         if (spr_u203C_[a] == null) {
            sprhdn sprhdn = com.spire.presentation.packages.sprhdn.spr_u253A__u2503_/* $VF was: spr┺┃ */(sprcxba.spr_uFE3B__u3028_/* $VF was: spr︻〨 */());
            boolean flag = false /* VF: Semaphore variable */;

            sprhdn sprhdnx;
            label58: {
               try {
                  flag = true;
                  sprvzm ax;
                  if ((
                        ax = sprhdn.spr_u251A_/* $VF was: spr┚ */(
                           new StringBuilder()
                              .insert(0, sprlsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/#:-660m"))
                              .append(sprzlca.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(a))
                              .append(sprose.spr_u2156__u201C_/* $VF was: spr⅖“ */("'5d!"))
                              .toString()
                        )
                     )
                     != null) {
                     spr_u203C_[a] = spryfz.spr_u3020__u2591_/* $VF was: spr〠░ */(sprhdn, ax);
                     sprhdnx = sprhdn;
                     flag = false;
                     break label58;
                  }

                  spr_u203C_[a] = spr_u2026_;
                  flag = false;
               } finally {
                  if (flag) {
                     if (sprhdn != null) {
                        sprhdn.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                     }
                  }
               }

               sprhdnx = sprhdn;
            }

            if (sprhdnx != null) {
               sprhdn.spr_u215D__u2122_/* $VF was: spr⅝™ */();
            }
         }

         return spr_u203C_[a];
      } else {
         return spr_u2026_;
      }
   }

   @Override
   public ILayout getByType(SlideLayoutType slidelayouttype) {
      int i = this.spr_u201D_.size();

      int a;
      for (int k = a = 0; k < i; k = ++a) {
         if (this.get(a).getLayoutType() == slidelayouttype) {
            return this.get(a);
         }
      }

      return null;
   }

   public sprzlca spr_u250D__u3004_/* $VF was: spr┍〄 */(long i) {
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         sprzlca a;
         if ((a = (sprzlca)iterator.next()).getSlideID() == i) {
            return a;
         }
      }

      return null;
   }
}
