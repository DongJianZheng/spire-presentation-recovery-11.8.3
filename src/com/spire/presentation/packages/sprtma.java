package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class sprtma {
   public int spr_u00AE_ = -1;
   public boolean spr_u00A9_;
   private sprtzd spr_u2019_;
   private sprbod spr_u00B6_;
   public int spr_u201C_ = -1;
   public int spr_u2018_ = -1;
   private List spr_u2020_;
   private List spr_u2026_;
   private Map spr_u203C_;
   public sprmee spr_u201D_;
   private List spr_u2031_;

   public sprtma(sprbod sprbod, sprpa sprpa, sprtzd sprtzd) throws IllegalArgumentException, sprrua {
      this(sprbod, sprpa, sprtzd, false);
   }

   public void spr_u254B__u201D_/* $VF was: spr╋” */(sprtzd sprtzd, spro spro) {
      this.spr_u203C_.put(sprtzd, spro.spr_u2019_/* $VF was: spr’ */(null));
   }

   public void spr_u2327__u2021_/* $VF was: spr⌧‡ */(spro spro) {
      this.spr_u2031_.addAll(spro.spr_u2019_/* $VF was: spr’ */(null));
   }

   public void spr_u2519__u2021_/* $VF was: spr┙‡ */(spro spro) {
      this.spr_u2026_.addAll(spro.spr_u2019_/* $VF was: spr’ */(null));
   }

   public void spr_u2541__u201D_/* $VF was: spr╁” */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   public void spr_u2153__u201D_/* $VF was: spr⅓” */(int i) {
      this.spr_u2018_ = i;
   }

   public void spr_u2021__u2021_/* $VF was: spr‡‡ */(sprmee sprmee) {
      this.spr_u201D_ = sprmee;
   }

   public void spr_u2519__u201D_/* $VF was: spr┙” */(int i) {
      this.spr_u00AE_ = i;
   }

   public void spr_u257D__u201D_/* $VF was: spr╽” */(spro spro) {
      this.spr_u2020_.addAll(spro.spr_u2019_/* $VF was: spr’ */(null));
   }

   public sprbva spr_u2022__u201D_/* $VF was: spr•” */(sprnua sprnua, BigInteger biginteger, Date date) throws sprrua {
      sprtzd sprtzdxx = sprnua.spr_u2580__u201D_/* $VF was: spr▀” */();
      sprije sprije = new sprije(sprtzdxx, sprume.spr_u201D_);
      spride spride = new spride(sprije, sprnua.spr_u2518__u201D_/* $VF was: spr┘” */());
      spryce spryce = null;
      if (this.spr_u00AE_ > 0 || this.spr_u201C_ > 0 || this.spr_u2018_ > 0) {
         sprooe sprooexxx = null;
         if (this.spr_u00AE_ > 0) {
            sprooexxx = new sprooe(this.spr_u00AE_);
         }

         sprooe sprooex = null;
         if (this.spr_u201C_ > 0) {
            sprooex = new sprooe(this.spr_u201C_);
         }

         sprooe sprooexx = null;
         if (this.spr_u2018_ > 0) {
            sprooexx = new sprooe(this.spr_u2018_);
         }

         spryce = new spryce(sprooexxx, sprooex, sprooexx);
      }

      sprnpe sprnpe = null;
      if (this.spr_u00A9_) {
         sprnpe = new sprnpe(this.spr_u00A9_);
      }

      sprooe sprooe = null;
      if (sprnua.spr_u2587__u2013_/* $VF was: spr▇– */() != null) {
         sprooe = new sprooe(sprnua.spr_u2587__u2013_/* $VF was: spr▇– */());
      }

      sprtzd sprtzdx = this.spr_u2019_;
      if (sprnua.spr_uFE3B__u201D_/* $VF was: spr︻” */() != null) {
         sprtzdx = sprnua.spr_uFE3B__u201D_/* $VF was: spr︻” */();
      }

      sproae sproae = new sproae(
         sprtzdx, spride, new sprooe(biginteger), new sprrpe(date), spryce, sprnpe, sprooe, this.spr_u201D_, sprnua.spr_u25A1__u201D_/* $VF was: spr□” */()
      );

      try {
         sprtxd sprtxd = new sprtxd();
         if (sprnua.spr_u2046__u201D_/* $VF was: spr⁆” */()) {
            sprtxd.spr_u2327__u2021_/* $VF was: spr⌧‡ */(new sprltd(this.spr_u2031_));
            sprtxd.spr_u257D__u201D_/* $VF was: spr╽” */(new sprltd(this.spr_u2020_));
         }

         sprtxd.spr_u2519__u2021_/* $VF was: spr┙‡ */(new sprltd(this.spr_u2026_));
         Iterator iterator;
         if (!this.spr_u203C_.isEmpty()) {
            for (Iterator iterator1 = iterator = this.spr_u203C_.keySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
               sprtzd sprtzdxx__local117_23 = (sprtzd)iterator.next();
               sprtxd.spr_u254B__u201D_/* $VF was: spr╋” */(sprtzdxx__local117_23, new sprltd((Collection)this.spr_u203C_.get(sprtzdxx__local117_23)));
            }
         }

         sprtxd.spr_u2584__u21A1_/* $VF was: spr▄↡ */(this.spr_u00B6_);
         byte[] abyte = sproae.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         sprfud sprfud = sprtxd.spr_u201D__u21A0_/* $VF was: spr”↠ */(new sprard(sprm.spr_u00AE_, abyte), true);
         return new sprbva(sprfud);
      } catch (sprlqd sprlqd) {
         throw new sprrua(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aQ-L-\u00038F1F-B+J1D\u007fW6N:\u000e,W>N/\u0003+L4F1"), sprlqd);
      } catch (IOException ioexception) {
         throw new sprrua(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("*W\fJ\u001f[\u0006@\u0001\u000f\nA\f@\u000bF\u0001HOF\u0001I\u0000"), ioexception);
      }
   }

   public void spr_u2589__u201D_/* $VF was: spr▉” */(int i) {
      this.spr_u201C_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 5 << 1;
      int l1 = 5 << 3 ^ 2 ^ 5;
      int i2 = 1 << 3 ^ 5;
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

   public sprtma(sprbod sprbod, sprpa sprpa, sprtzd sprtzd, boolean i) throws IllegalArgumentException, sprrua {
      this.spr_u00A9_ = false;
      this.spr_u201D_ = null;
      this.spr_u2031_ = new ArrayList();
      this.spr_u2026_ = new ArrayList();
      this.spr_u2020_ = new ArrayList();
      this.spr_u203C_ = new HashMap();
      this.spr_u00B6_ = sprbod;
      this.spr_u2019_ = sprtzd;
      if (!sprbod.spr_u251E_/* $VF was: spr┞ */()) {
         throw new IllegalArgumentException(
            sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fJ8M:Q\u0016M9L\u0018F1F-B+L-\u00032V,W\u007fK>U:\u0003>M\u007fB,P0@6B+F;\u0003<F-W6E6@>W:")
         );
      }

      sprcyd sprcyd;
      sprpua.spr_u2513__u2021_/* $VF was: spr┓‡ */(sprcyd = sprbod.spr_u2514_/* $VF was: spr└ */());

      try {
         OutputStream outputstream = sprpa.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(sprcyd.spr_u2018_/* $VF was: spr‘ */());
         outputstream.close();
         if (sprpa.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */().equals(sprdh.spr_u00A9_)) {
            sprlee sprlee = new sprlee(
               sprpa.spr_u2525_/* $VF was: spr┥ */(),
               i ? new sprnhe(new spryee(new sprmee(sprcyd.spr_u2022_/* $VF was: spr• */())), sprcyd.spr_u00AC_/* $VF was: spr¬ */()) : null
            );
            this.spr_u00B6_ = new sprbod(sprbod, new sprwwa(this, sprbod, sprlee), sprbod.spr_u253C__u21A1_/* $VF was: spr┼↡ */());
         } else {
            sprije sprije = new sprije(sprpa.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */());
            sprbie sprbie = new sprbie(
               sprije,
               sprpa.spr_u2525_/* $VF was: spr┥ */(),
               i ? new sprnhe(new spryee(new sprmee(sprcyd.spr_u2022_/* $VF was: spr• */())), new sprooe(sprcyd.spr_u00AC_/* $VF was: spr¬ */())) : null
            );
            this.spr_u00B6_ = new sprbod(sprbod, new spruqa(this, sprbod, sprbie), sprbod.spr_u253C__u21A1_/* $VF was: spr┼↡ */());
         }
      } catch (IOException ioexception) {
         throw new sprrua(
            sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("*W\fJ\u001f[\u0006@\u0001\u000f\u001f]\u0000L\n\\\u001cF\u0001HOL\n]\u001bF\tF\fN\u001bJA"), ioexception
         );
      }
   }
}
