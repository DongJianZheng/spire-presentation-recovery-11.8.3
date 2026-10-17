package com.spire.presentation.packages;

public final class sprvky extends sprrys {
   private long spr_u2031_id = 1L;

   public int spr_u2018__u2588_/* $VF was: spr‘█ */() throws Exception {
      return this.spr_u257C__u2590_/* $VF was: spr╼▐ */().spr_u2527__u2590_/* $VF was: spr┧▐ */(super.spr_u2031_);
   }

   public long spr_u2513__u2590_/* $VF was: spr┓▐ */() {
      return this.spr_u2031_id;
   }

   public sprvky(Object object) {
      this.spr_u2019_ = object;
   }

   public sprwvn spr_u251A__u2590_/* $VF was: spr┚▐ */() {
      sprwvn sprwvn = new sprwvn();

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if (((sprtwr)this.spr_u2031_.get(a)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 1016) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, this.spr_u2031_.get(a));
         }
      }

      return sprwvn;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) throws Exception {
      int j = 0;

      int a;
      for (int l = a = 0; l < this.spr_u2031_.size(); l = a) {
         sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, j + i + 0, ((sprtwr)this.spr_u2031_.get(a)).spr_u232C__u2527_/* $VF was: spr⌬┧ */());
         sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte, j + i + 2, ((sprtwr)this.spr_u2031_.get(a)).spr_u2339__u2543_/* $VF was: spr⌹╃ */());
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j + i + 4, ((sprtwr)this.spr_u2031_.get(a)).spr_u222B__u2518_/* $VF was: spr∫┘ */());
         int i1 = ((sprtwr)this.spr_u2031_.get(a)).spr_u2449__u2543_/* $VF was: spr⑉╃ */(j + i + 8, abyte);
         a++;
         j += i1 + 8;
      }

      return j;
   }

   public sprwvn spr_u257D__u258F_/* $VF was: spr╽▏ */() {
      sprwvn sprwvn = new sprwvn();

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if (((sprtwr)this.spr_u2031_.get(a)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 1006) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, this.spr_u2031_.get(a));
         }
      }

      return sprwvn;
   }

   public void spr_u253E__u258F_/* $VF was: spr┾▏ */(long i) {
      this.spr_u2031_id = i;
   }

   public sprijy spr_u2247__u2588_/* $VF was: spr≇█ */(long i) {
      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = ++a) {
         sprijy ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.get(a), sprijy.class)) != null) {
            sprmmy axx = ax.spr_u2031_;
            if (ax.spr_u2031_ != null && axx.spr_u25A1__u2541_/* $VF was: spr□╁ */() == i) {
               return ax;
            }
         }
      }

      return null;
   }

   public static sprvky spr_u224C__u2590_/* $VF was: spr≌▐ */(Object object, sprwvn sprwvn) {
      sprvky sprvky = new sprvky(object);
      sprwvn sprwvnx = new sprwvn(sprwvn.size());

      int a;
      for (int j = a = 0; j < sprwvn.size(); j = a) {
         sprtwr ax = (sprtwr)sprwvn.get(a);
         a++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, ax);
      }

      sprvky.spr_u2031_ = sprwvnx;
      return sprvky;
   }

   public int spr_u222E__u2588_/* $VF was: spr∮█ */() throws Exception {
      int i = -1;

      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = a) {
         if (((sprtwr)this.spr_u2031_.get(a)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 6002) {
            return i;
         }

         if (a == 0) {
            i = 0;
         }

         int l = ((sprtwr)this.spr_u2031_.get(a)).spr_u222B__u2518_/* $VF was: spr∫┘ */();
         a++;
         i += l + 8;
      }

      return i;
   }

   public sprtoy spr_u257C__u2590_/* $VF was: spr╼▐ */() throws sprftaa {
      sprtoy sprtoy = null;
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = ++a) {
         if (((sprtwr)this.spr_u2031_.get(a)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 6002) {
            i++;
            sprtoy = (sprtoy)this.spr_u2031_.get(a);
         }
      }

      if (i == 0) {
         throw new sprftaa(
            sprgxha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "_\u001dr[h\\s\fy\u0012<\fn\u0019o\u0019r\b}\bu\u0013rR<,y\u000eo\u0015o\bL\bn5r\u001fn\u0019q\u0019r\b}\u0010^\u0010s\u001fw\\n\u0019\u007f\u0013n\u0018<\u0012s\b<\u001as\tr\u00182"
            )
         );
      } else {
         return sprtoy;
      }
   }

   public int spr_u2030__u2588_/* $VF was: spr‰█ */() {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = a) {
         sprtwr sprtwr = (sprtwr)this.spr_u2031_.get(a);
         a++;
         i = Math.max(i, sprtwr.spr_u2521__u2543_/* $VF was: spr┡╃ */());
      }

      return i;
   }

   public spryaz spr_u232B__u2122_/* $VF was: spr⌫™ */() throws Exception {
      spryaz a;
      if ((a = (spryaz)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(1000)) == null && ((sprrraa)this.spr_u2019_).spr_u2591__u3181_/* $VF was: spr░ㆁ */()) {
         throw new Exception(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b(<5<z>(!*+(:#"));
      } else {
         return a;
      }
   }

   public sprsmy spr_u2511__u2588_/* $VF was: spr┑█ */() {
      sprsmy sprsmy = null;

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if (((sprtwr)this.spr_u2031_.get(a)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 4085) {
            sprsmy = (sprsmy)this.spr_u2031_.get(a);
         }
      }

      return sprsmy;
   }

   public void spr_u2534__u2590_/* $VF was: spr┴▐ */(sprgly sprgly) {
      this.spr_u2031_.add(this.spr_u2031_.size() - 2, sprgly);
   }

   public int spr_u25CF__u2587_/* $VF was: spr●▇ */() throws Exception {
      int i = -1;

      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = a) {
         if (((sprtwr)this.spr_u2031_.get(a)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 4085) {
            return i;
         }

         if (a == 0) {
            i = 0;
         }

         int l = ((sprtwr)this.spr_u2031_.get(a)).spr_u222B__u2518_/* $VF was: spr∫┘ */();
         a++;
         i += l + 8;
      }

      return i;
   }

   public sprljy spr_u258D__u258F_/* $VF was: spr▍▏ */() {
      return (sprljy)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(1016);
   }

   public sprtwr spr_u2447__u2590_/* $VF was: spr⑇▐ */(int i) {
      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = ++a) {
         if (((sprtwr)this.spr_u2031_.get(a)).spr_u2521__u2543_/* $VF was: spr┡╃ */() == i) {
            return (sprtwr)this.spr_u2031_.get(a);
         }
      }

      return null;
   }

   public void spr_u252B__u258F_/* $VF was: spr┫▏ */(sprljy sprljy) {
      this.spr_u2031_.add(this.spr_u2031_.size() - 2, sprljy);
   }
}
