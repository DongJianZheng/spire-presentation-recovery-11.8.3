package com.spire.presentation.packages;

@sprtea
public final class sprorz {
   private StringBuilder spr_u2018_;
   private sprvrx<sprkxz> spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private sprklaa spr_u201D_;
   @sprtea
   public int spr_u2031_ = 0;

   public sprjdaa spr_u2588__u25CF_/* $VF was: spr█● */(int i, int j) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      this.spr_u2026_ = Math.max(this.spr_u2026_, j);
      return new sprjdaa(this, i, j);
   }

   public sprklaa spr_u253D__u2031_/* $VF was: spr┽‱ */() {
      return this.spr_u201D_;
   }

   public sprwvz spr_u2541__u25CD_/* $VF was: spr╁◍ */(int i, int j, String s) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      sprgbaa sprgbaa = new sprgbaa(s);
      if (i < this.spr_u2026_) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprluda.spr_u2156__u201C_/* $VF was: spr⅖“ */("H0e?d%+<d5b7rqm#d+n?+!j#\u007fqd7+5d2~<n?\u007fq#\"\u007f0y%B?o4sl"))
               .append(i)
               .append(sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("TC\n@\u001d_\u001dl\u0016A\u001d]E"))
               .append(this.spr_u2026_)
               .append(sprluda.spr_u2156__u201C_/* $VF was: spr⅖“ */("}j%\u007f4f!\u007f4o\u0005n)\u007fl"))
               .append(this.spr_u2578__u2505_/* $VF was: spr╸┅ */().substring(this.spr_u2026_, this.spr_u2026_ + Math.min(20, this.spr_u203C_)))
               .append(")")
               .toString()
         );
      }

      sprpyz a;
      if ((a = this.spr_u2526__u25CD_/* $VF was: spr┦◍ */(i, false)) == null) {
         sprwvz sprwvz = new sprwvz(sprgbaa);
         int k2 = this.spr_u203C_;
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2018_, s);
         int l2 = this.spr_u2018_.length();
         sprkxz sprkxzx = new sprkxz(k2, l2, sprwvz, -k2);
         this.spr_u2020_.add(sprkxzx);
         this.spr_u203C_ = l2;
         return sprwvz;
      }

      String ax = this.spr_u2578__u2505_/* $VF was: spr╸┅ */().substring(i, i + (j - i));
      this.spr_u2018_.delete(i, i + (j - i));
      this.spr_u2018_.insert(i, s);
      int k = a.spr_u201D_;
      sprvrx sprvrx = new sprvrx();
      int axx = 0;

      for (int i4 = axx; i4 < k; i4 = axx) {
         sprvrx.add(this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(axx++));
      }

      sprkxz sprkxz = a.spr_u2031_;
      if (i > sprkxz.spr_u2026_) {
         sprkxz sprkxzx = new sprkxz(sprkxz.spr_u2026_, i, sprkxz.spr_u2031_, sprkxz.spr_u203C_);
         sprvrx.add(sprkxzx);
      }

      int i3 = i;
      int i1 = s.length();
      sprwvz sprwvz = new sprwvz(sprgbaa, a.spr_u2031_.spr_u2031_, a.spr_u203C_, ax);
      sprkxz sprkxzx = new sprkxz(i3, i3 + i1, sprwvz, -i3);
      i3 += i1;
      sprvrx.add(sprkxzx);
      sprpyz axxx = this.spr_u2526__u25CD_/* $VF was: spr┦◍ */(j, true);
      int j1;
      if (axxx != null) {
         j1 = axxx.spr_u201D_ + 1;
         sprkxz sprkxzxx = axxx.spr_u2031_;
         if (j < sprkxzxx.spr_u201D_) {
            int axxxx = sprkxzxx.spr_u201D_ - j;
            int l1 = sprkxzxx.spr_u203C_ + j - i3;
            sprkxz sprkxzxxx = new sprkxz(i3, i3 + axxxx, sprkxzxx.spr_u2031_, l1);
            sprvrx.add(sprkxzxxx);
            i3 += axxxx;
         }
      } else {
         j1 = 0;
      }

      int j3 = j1;
      int k3 = this.spr_u2020_.size();

      for (int l3 = j3; l3 < k3; l3 = j3) {
         sprkxz sprkxzxx;
         int axxxx = (sprkxzxx = this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(j3)).spr_u201D_ - sprkxzxx.spr_u2026_;
         int j2 = sprkxzxx.spr_u203C_ + sprkxzxx.spr_u2026_ - i3;
         sprkxz sprkxzxx__local98_17 = new sprkxz(i3, i3 + axxxx, sprkxzxx.spr_u2031_, j2);
         sprvrx.add(sprkxzxx__local98_17);
         j3++;
         i3 += axxxx;
      }

      this.spr_u2020_.clear();
      this.spr_u2020_.spr_u2500__u2584_/* $VF was: spr─▄ */(sprvrx);
      if (this.spr_u2018_.length() != i3) {
         try {
            throw new sprogaa(
               new StringBuilder()
                  .insert(
                     0,
                     sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "c\u0019L\u0014@\u001c\u0005\u000bD\u0016L\f\\XF\u0010@\u001bNB\u0005\u001aP\u001eC\u001dWXI\u001dK\u001fQ\u0010\u0005\u0011VX"
                     )
                  )
                  .append(this.spr_u2018_.length())
                  .append(sprluda.spr_u2156__u201C_/* $VF was: spr⅖“ */("}+=j\"\u007fqi>j#oqb?o4sl"))
                  .append(i3)
                  .toString()
            );
         } catch (sprogaa sprogaa) {
            sprogaa.printStackTrace();
         }
      }

      this.spr_u203C_ = i3;
      return sprwvz;
   }

   public void spr_u3180__u25CD_/* $VF was: sprㆀ◍ */(int i) {
      this.spr_u2026_ = i;
   }

   public boolean spr_u2591__u25CD_/* $VF was: spr░◍ */(int i, char j) {
      return (char)this.spr_u2527__u25CD_/* $VF was: spr┧◍ */(i) == j;
   }

   public sprpyz spr_u2526__u25CD_/* $VF was: spr┦◍ */(int i, boolean j) {
      this.spr_u21C6__u25CD_/* $VF was: spr⇆◍ */(i, sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("1K\u001c@\u0000"));
      if (j && i == 0) {
         return null;
      }

      sprpyz sprpyz = null;
      int a = this.spr_u2031_;
      int l = this.spr_u2020_.size();
      int i1 = a;

      while (true) {
         if (i1 >= 0 && a < l) {
            sprkxz ax;
            if ((ax = this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2026_ > i) {
               i1 = --a;
               continue;
            }

            if (i >= ax.spr_u201D_ && (!j || i != ax.spr_u201D_)) {
               i1 = ++a;
               continue;
            }

            sprpyz = new sprpyz(a, ax, i + ax.spr_u203C_);
            break;
         }

         break;
      }

      this.spr_u2031_ = sprpyz != null ? a : this.spr_u2031_;
      return sprpyz;
   }

   public boolean spr_u2328__u25CD_/* $VF was: spr⌨◍ */(int i, String s) {
      return this.spr_u2026__u21A0_/* $VF was: spr…↠ */() - i < s.length() ? false : s.equals(this.spr_u2046__u25CD_/* $VF was: spr⁆◍ */(i, i + s.length()));
   }

   public String spr_u2046__u25CD_/* $VF was: spr⁆◍ */(int i, int j) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      return this.spr_u2578__u2505_/* $VF was: spr╸┅ */().substring(i, i + (j - i));
   }

   public int spr_u2026__u21A0_/* $VF was: spr…↠ */() {
      return this.spr_u203C_;
   }

   public int spr_u2020__u25CD_/* $VF was: spr†◍ */(int i, String s) {
      int j = this.spr_u2026__u21A0_/* $VF was: spr…↠ */() - s.length();

      int a;
      for (int l = a = i; l <= j; l = ++a) {
         if (this.spr_u2328__u25CD_/* $VF was: spr⌨◍ */(a, s)) {
            return a;
         }
      }

      return -1;
   }

   public String spr_u2578__u2505_/* $VF was: spr╸┅ */() {
      return this.spr_u2018_.toString();
   }

   public int spr_u322C__u20DD__u25CF_/* $VF was: spr㈬⃝● */(int i, char j) {
      int a;
      for (int l = a = i; l < this.spr_u2026__u21A0_/* $VF was: spr…↠ */(); l = ++a) {
         if ((char)this.spr_u2527__u25CD_/* $VF was: spr┧◍ */(a) == j) {
            return a;
         }
      }

      return -1;
   }

   public int spr_u2527__u25CD_/* $VF was: spr┧◍ */(int i) {
      return i >= 0 && i < this.spr_u203C_ ? this.spr_u2018_.charAt(i) : -1;
   }

   public int spr_u25CF__u25CD_/* $VF was: spr●◍ */(int i) {
      sprpyz sprpyz = this.spr_u2526__u25CD_/* $VF was: spr┦◍ */(i, false);
      int j = 0;

      sprwvz a;
      for (sprwvz sprwvzx = a = sprpyz.spr_u2031_.spr_u2031_; sprwvzx.spr_u2020_ != null; a = a.spr_u2020_) {
         sprwvzx = a.spr_u2020_;
         j++;
      }

      return j;
   }

   public boolean spr_uFE3B__u25CD_/* $VF was: spr︻◍ */(int i, int j) {
      if (i == j) {
         return false;
      }

      int a;
      for (int l = a = i; l < j; l = ++a) {
         if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */((char)this.spr_u2527__u25CD_/* $VF was: spr┧◍ */(a))) {
            return false;
         }
      }

      return true;
   }

   @sprtea
   public sprorz(String s, sprrvz sprrvz) {
      this.spr_u2020_ = new sprvrx<>();
      this.spr_u2026_ = 0;
      this.spr_u2018_ = new StringBuilder(s);
      this.spr_u203C_ = this.spr_u2018_.length();
      this.spr_u201D_ = sprrvz.spr_u253D__u2031_/* $VF was: spr┽‱ */();
      sprwvz a = new sprwvz(sprrvz);
      this.spr_u2020_.add(new sprkxz(0, this.spr_u203C_, a, 0));
   }

   private void spr_u254B__u2584_(int startIndex, int endIndex) {
      this.spr_u21C6__u25CD_(startIndex, sprpjc.spr_u2156__u201C_("+Q\u0019W\f\u00051K\u001c@\u0000"));
      this.spr_u21C6__u25CD_(endIndex, sprluda.spr_u2156__u201C_("\u0014e5+\u0018e5n)"));
      if (startIndex > endIndex) {
         throw new IllegalArgumentException((new StringBuilder()).insert(0, sprpjc.spr_u2156__u201C_("v\fD\nQXL\u0016A\u001d]X")).append(startIndex).append(sprluda.spr_u2156__u201C_("+<~\"\u007fqi4+m6qn?oqb?o4sq")).append(endIndex).toString());
      }
   }

   private void spr_u21C6__u25CD_(int index, String errorStart) {
      if (index < 0 || index > this.spr_u203C_) {
         throw new IndexOutOfBoundsException((new StringBuilder()).insert(0, errorStart).append(" ").append(index).append(sprluda.spr_u2156__u201C_("+8xqd$\u007f&b%cq\u007f9nqh$y#n?\u007fqi>~?o\"+\n;}")).append(this.spr_u203C_).append(")").toString());
      }
   }
}
