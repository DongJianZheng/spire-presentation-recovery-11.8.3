package com.spire.presentation.packages;

public class sprqlia implements sprusa {
   private sprwvn spr_u2020_;
   private sprspga spr_u2026_;
   private boolean spr_u203C_;
   private sprxla spr_u201D_;
   private boolean spr_u2031_;

   public sprwvn spr_u232E__u2243__uFEFF__u2014_/* $VF was: spr⌮≃﻿— */() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprwvn();
      }

      return this.spr_u2020_;
   }

   public sprspga spr_u233E__u2534_/* $VF was: spr⌾┴ */() {
      return this.spr_u2026_;
   }

   public sprqlia() {
      this((sprspga)null, false, null, null);
   }

   public sprqlia(String s, boolean i, String[] astring) {
      this(spr_u224B__u21A1__uFEFF__u2014_/* $VF was: spr≋↡﻿— */(s), (boolean)i, astring, null);
   }

   public void spr_u2542__u2242__uFEFF__u2014_/* $VF was: spr╂≂﻿— */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public String[] spr_u2476__u2242__uFEFF__u2014_/* $VF was: spr⑶≂﻿— */() {
      sprwvn sprwvn = this.spr_u232E__u2243__uFEFF__u2014_/* $VF was: spr⌮≃﻿— */();
      String[] astring = new String[0];
      boolean flag = true;
      return (String[])sprwvn.toArray(astring);
   }

   public boolean spr_u3181__u2242__uFEFF__u2014_/* $VF was: sprㆁ≂﻿— */() {
      return this.spr_u2031_;
   }

   public sprqlia(sprspga sprspga, boolean i) {
      this(sprspga, (boolean)i, null, null);
   }

   public void spr_u2026__u2243__uFEFF__u2014_/* $VF was: spr…≃﻿— */(String[] astring) {
      if (astring == null) {
         throw new sprkyja();
      }

      sprwvn sprwvn = new sprwvn(astring.length);

      int i;
      for (int j = i = 0; j < astring.length; j = i) {
         int k = i;
         sprwvn.spr_u2500__u00AC_/* $VF was: spr─¬ */(i++, astring[k]);
      }

      this.spr_u2020_ = sprwvn;
      this.spr_u258D__u2242__uFEFF__u2014_/* $VF was: spr▍≂﻿— */();
   }

   public boolean spr_u246B__u2242__uFEFF__u2014_/* $VF was: spr⑫≂﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u232D__u2242__uFEFF__u2014_/* $VF was: spr⌭≂﻿— */(sprspga sprspga) {
      this.spr_u2026_ = sprspga;
   }

   @Override
   public void spr_u2500__u201C_/* $VF was: spr─“ */(sprxla sprxla) {
      this.spr_u201D_ = sprxla;
   }

   public void spr_u258D__u2242__uFEFF__u2014_/* $VF was: spr▍≂﻿— */() {
      if (this.spr_u2020_ != null) {
         int i;
         for (int j = i = 0; j < this.spr_u2020_.size(); j = i) {
            new sprruha((String)this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i++));
         }
      }
   }

   public sprqlia(sprspga sprspga, boolean i, String[] astring, sprxla sprxla) {
      this.spr_u2026_ = sprspga;
      this.spr_u2031_ = (boolean)i;
      if (astring != null) {
         sprwvn sprwvn = new sprwvn(astring.length);

         int j;
         for (int k = j = 0; k < astring.length; k = j) {
            int l = j;
            sprwvn.spr_u2500__u00AC_/* $VF was: spr─¬ */(j++, astring[l]);
         }

         this.spr_u2020_ = sprwvn;
      }

      this.spr_u201D_ = sprxla;
      this.spr_u258D__u2242__uFEFF__u2014_/* $VF was: spr▍≂﻿— */();
   }

   public sprqlia(String s) {
      this(spr_u224B__u21A1__uFEFF__u2014_/* $VF was: spr≋↡﻿— */(s), false, null, null);
   }

   public sprqlia(String s, boolean i) {
      this(spr_u224B__u21A1__uFEFF__u2014_/* $VF was: spr≋↡﻿— */(s), (boolean)i, null, null);
   }

   @Override
   public sprxla spr_u25A8_/* $VF was: spr▨ */() {
      return this.spr_u201D_;
   }

   public sprqlia(sprspga sprspga) {
      this(sprspga, false, null, null);
   }

   @Override
   public boolean spr_u322F__u20E0__u201C_/* $VF was: spr㈯⃠“ */(sprspga sprspga) {
      if (sprspga == null) {
         throw new sprkyja(sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("wTlO"));
      }

      if (sprspga.spr_u2588__u2023__uFEFF__u2014_/* $VF was: spr█‣﻿— */() && this.spr_u2031_) {
         return true;
      }

      if (this.spr_u2026_ == null) {
         return true;
      }

      String s = sprspga.spr_u250E__u215D_/* $VF was: spr┎⅝ */();
      if (this.spr_u2031_ && s.indexOf(46) == -1) {
         return true;
      }

      if (!this.spr_u2031_) {
         if (sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(
               s, sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001R\u000e\\\u0001U\u0002N\u0019"), true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()
            )
            == 0) {
            return true;
         }

         if (sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s, sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("sTpK}Z|P"), true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0) {
            return true;
         }

         sprdyia[] asprdyia1 = new sprdyia[1];
         boolean flag = true;
         asprdyia1[0] = null;
         sprdyia[] asprdyia = asprdyia1;
         if (sprdyia.spr_u25D0__u2247__uFEFF__u2014_/* $VF was: spr◐≇﻿— */(s, asprdyia) && sprdyia.spr_u2512__u2247__uFEFF__u2014_/* $VF was: spr┒≇﻿— */(asprdyia[0])) {
            return true;
         }
      }

      if (this.spr_u2020_ != null && this.spr_u2020_.size() != 0) {
         try {
            String s1 = new StringBuilder().insert(0, sprspga.spr_u222C__u2533_/* $VF was: spr∬┳ */()).append("://").append(sprspga.spr_u2515__u2122_/* $VF was: spr┕™ */()).toString();
            int i;
            int j = i = 0;

            while (true) {
               if (j >= this.spr_u2020_.size()) {
                  j = i;
                  break;
               }

               if (new sprruha((String)this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i), 66).spr_u2046__u3181_/* $VF was: spr⁆ㆁ */(s1)) {
                  j = i;
                  break;
               }

               j = ++i;
            }

            if (j == this.spr_u2020_.size()) {
               return false;
            }

            for (int k = i; k < this.spr_u2020_.size(); k = i) {
               new sprruha((String)this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i++));
            }

            return true;
         } catch (sprquha sprquha) {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public sprspga spr_u2582__u2019_/* $VF was: spr▂’ */(sprspga sprspga) {
      return this.spr_u322F__u20E0__u201C_/* $VF was: spr㈯⃠“ */(sprspga) ? sprspga : this.spr_u2026_;
   }

   public sprqlia(String s, boolean i, String[] astring, sprxla sprxla) {
      this(spr_u224B__u21A1__uFEFF__u2014_/* $VF was: spr≋↡﻿— */(s), (boolean)i, astring, sprxla);
   }

   public void spr_u2523__u2242__uFEFF__u2014_/* $VF was: spr┣≂﻿— */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public sprqlia(sprspga sprspga, boolean i, String[] astring) {
      this(sprspga, (boolean)i, astring, null);
   }

   public sprqlia(String s, int i) {
      this(new sprspga(new StringBuilder().insert(0, sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005I\u0019MW\u0012B")).append(s).append(":").append(i).toString()));
   }

   public static sprspga spr_u224B__u21A1__uFEFF__u2014_/* $VF was: spr≋↡﻿— */(String s) {
      if (s == null) {
         return null;
      }

      if (s.indexOf("://", 4) == -1) {
         s = new StringBuilder().insert(0, sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("SkOo\u00010\u0014")).append(s).toString();
      }

      return new sprspga(s);
   }
}
