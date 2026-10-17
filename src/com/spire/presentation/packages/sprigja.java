package com.spire.presentation.packages;

import java.io.File;

@sprrsa
public final class sprigja extends sprldja {
   private String spr_u2026_;
   private String spr_u201D_;

   public sprigja(String s) {
      this(s, false);
   }

   public sprigja spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u2026_ != null && this.spr_u2026_.length() != 0 ? new sprigja(this.spr_u2026_) : null;
   }

   @Override
   public boolean spr_u00B6__u2512_/* $VF was: spr¶┒ */() {
      return new File(this.spr_u2031_).exists();
   }

   public sprzdja[] spr_u00B6__u2326__uFEFF__u2014_/* $VF was: spr¶⌦﻿— */(String s, int i) {
      switch (i) {
         case 0:

            return this.spr_u2018__u2326__uFEFF__u2014_/* $VF was: spr‘⌦﻿— */(s);
         case 1:
            String[] astring1;
            sprzdja[] asprzdja1 = new sprzdja[(astring1 = sprsyia.spr_u2550__u2326__uFEFF__u2014_/* $VF was: spr═⌦﻿— */(this.spr_u2031_, s, 1)).length];
            boolean flag = true;
            sprzdja[] asprzdja = asprzdja1;
            int j = 0;
            String[] astring = astring1;
            int k = astring1.length;

            int l;
            for (int i1 = l = 0; i1 < k; i1 = l) {
               String s2 = astring[l];
               int j1 = j++;
               sprzdja sprzdja = new sprzdja(s2);
               l++;
               asprzdja[j1] = sprzdja;
            }

            return asprzdja;
         default:
            String s3 = sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("a;^4D<LuM;]8\b#I9]0\brSeUr\b3G'\brSdUr\u0006");
            Object[] aobject = new Object[2];
            boolean flag1 = true;
            aobject[0] = i;
            aobject[1] = sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0007,\u0010.\n\u0002\u00129\u000b\"\f");
            String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
            throw new sprawja(sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&M4Z6@\u001aX!A:F"), s1);
      }
   }

   public sprigja(String s, boolean i) {
      this.spr_u253F__u2326__uFEFF__u2014_/* $VF was: spr┿⌦﻿— */(s);
      this.spr_u2031_ = sprazia.spr_u233B__u232B__uFEFF__u2014_/* $VF was: spr⌻⌫﻿— */(s);
      sprigja sprigja;
      if (i) {
         sprigja = this;
         this.spr_u203C_ = sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(s);
      } else {
         sprigja = this;
         this.spr_u203C_ = s;
      }

      sprigja.spr_u250A__u2018_/* $VF was: spr┊‘ */();
   }

   @Override
   public void spr_u252D__u250E_/* $VF was: spr┭┎ */() {
      this.spr_u222E__u232B__uFEFF__u2014_/* $VF was: spr∮⌫﻿— */(false);
   }

   public void spr_u00AC__u232B__uFEFF__u2014_/* $VF was: spr¬⌫﻿— */(String s) {
      if (s == null) {
         throw new sprkyja(sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006(\u00119&$\u0010\u0003\u0003 \u0007"));
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         throw new sprquha(sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014FuM8X!QuN<D0\b;I8MuA&\b;G!\b#I9A1\u0006"));
      }

      sprsyia.spr_u215E__u2327__uFEFF__u2014_/* $VF was: spr⅞⌧﻿— */(this.spr_u2031_, sprazia.spr_u233B__u232B__uFEFF__u2014_/* $VF was: spr⌻⌫﻿— */(s));
   }

   public sprigja spr_u2529__u2326__uFEFF__u2014_/* $VF was: spr┩⌦﻿— */(String s) {
      this.spr_u253F__u2326__uFEFF__u2014_/* $VF was: spr┿⌦﻿— */(s);
      String s1;
      sprsyia.spr_u3181__u2326__uFEFF__u2014_/* $VF was: sprㆁ⌦﻿— */(s1 = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(this.spr_u2031_, s));
      return new sprigja(s1);
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public sprzdja[] spr_u2018__u2326__uFEFF__u2014_/* $VF was: spr‘⌦﻿— */(String s) {
      if (s == null) {
         throw new sprkyja(sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011(\u0003?\u0001%2,\u00169\u0007?\f"));
      }

      if (!this.spr_u00B6__u2512_/* $VF was: spr¶┒ */()) {
         throw new sprnfja(this.spr_u2031_);
      }

      String[] astring;
      sprzdja[] asprzdja1 = new sprzdja[(astring = sprsyia.spr_u252F__u2326__uFEFF__u2014_/* $VF was: spr┯⌦﻿— */(this.spr_u2031_, s)).length];
      boolean flag = true;
      sprzdja[] asprzdja = asprzdja1;
      int i = 0;
      String[] astring1 = astring;
      int j = astring.length;

      int k;
      for (int l = k = 0; l < j; l = k) {
         String s1 = astring1[k];
         int i1 = i++;
         sprzdja sprzdja = new sprzdja(s1);
         k++;
         asprzdja[i1] = sprzdja;
      }

      return asprzdja;
   }

   public void spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      sprsyia.spr_u3181__u2326__uFEFF__u2014_/* $VF was: sprㆁ⌦﻿— */(this.spr_u2031_);
   }

   public sprigja[] spr_u2444__u2326__uFEFF__u2014_/* $VF was: spr⑄⌦﻿— */(String s) {
      if (s == null) {
         throw new sprkyja(sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("[0I'K=x4\\!M'F"));
      }

      if (!this.spr_u00B6__u2512_/* $VF was: spr¶┒ */()) {
         throw new sprnfja(this.spr_u2031_);
      }

      String[] astring;
      sprigja[] asprigja1 = new sprigja[(astring = sprsyia.spr_u250F__u2326__uFEFF__u2014_/* $VF was: spr┏⌦﻿— */(this.spr_u2031_, s)).length];
      boolean flag = true;
      sprigja[] asprigja = asprigja1;
      int i = 0;
      String[] astring1 = astring;
      int j = astring.length;

      int k;
      for (int l = k = 0; l < j; l = k) {
         String s1 = astring1[k];
         int i1 = i++;
         sprigja sprigja = new sprigja(s1);
         k++;
         asprigja[i1] = sprigja;
      }

      return asprigja;
   }

   public sprldja[] spr_u322F__u20E0__u2326__uFEFF__u2014_/* $VF was: spr㈯⃠⌦﻿— */() {
      return this.spr_u2449__u232B__uFEFF__u2014_/* $VF was: spr⑉⌫﻿— */("*");
   }

   public sprzdja[] spr_u224B__u222C_/* $VF was: spr≋∬ */() {
      return this.spr_u2018__u2326__uFEFF__u2014_/* $VF was: spr‘⌦﻿— */("*");
   }

   public com.spire.presentation.packages.sprldja[] spr_u2449__u232B__uFEFF__u2014_(java.lang.String arg0) {
      com.spire.presentation.packages.sprldja[] recoveredValue0 = this.spr_u2446__u232B__uFEFF__u2014_((java.lang.String)(arg0), (int)(0));
      return (com.spire.presentation.packages.sprldja[])(recoveredValue0);
   }

   @Override
   public String toString() {
      return this.spr_u203C_;
   }

   public sprigja[] spr_u2026__u232B__uFEFF__u2014_/* $VF was: spr…⌫﻿— */() {
      return this.spr_u2444__u2326__uFEFF__u2014_/* $VF was: spr⑄⌦﻿— */("*");
   }

   public sprigja spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      String s;
      return (s = sprazia.spr_uFEFF__u2014__u2326__uFEFF__u2014_/* $VF was: spr﻿—⌦﻿— */(this.spr_u2031_)) == null ? null : new sprigja(s);
   }

   public sprigja[] spr_u2509__u232B__uFEFF__u2014_/* $VF was: spr┉⌫﻿— */(String s, int i) {
      switch (i) {
         case 0:

            return this.spr_u2444__u2326__uFEFF__u2014_/* $VF was: spr⑄⌦﻿— */(s);
         case 1:
            String[] astring;
            sprigja[] asprigja1 = new sprigja[(astring = sprsyia.spr_u21A1__u2326__uFEFF__u2014_/* $VF was: spr↡⌦﻿— */(this.spr_u2031_, s, 1)).length];
            boolean flag = true;
            sprigja[] asprigja = asprigja1;
            int j = 0;
            String[] astring1 = astring;
            int k = astring.length;

            int l;
            for (int i1 = l = 0; i1 < k; i1 = l) {
               String s2 = astring1[l];
               int j1 = j++;
               sprigja sprigja = new sprigja(s2);
               l++;
               asprigja[j1] = sprigja;
            }

            return asprigja;
         default:
            String s3 = sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("+#\u0014,\u000e$\u0006m\u0007#\u0017 B;\u0003!\u0017(Bj\u0019}\u001fjB+\r?Bj\u0019|\u001fjL");
            Object[] aobject = new Object[2];
            boolean flag1 = true;
            aobject[0] = i;
            aobject[1] = sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006M4Z6@\u001aX!A:F");
            String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
            throw new sprawja(sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u0007,\u0010.\n\u0002\u00129\u000b\"\f"), s1);
      }
   }

   public void spr_u222E__u232B__uFEFF__u2014_/* $VF was: spr∮⌫﻿— */(boolean i) {
      sprsyia.spr_u2327__u2326__uFEFF__u2014_/* $VF was: spr⌧⌦﻿— */(this.spr_u2031_, (boolean)i);
   }

   private com.spire.presentation.packages.sprldja[] spr_u2446__u232B__uFEFF__u2014_(java.lang.String arg0, int arg1) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprasy.spr_u2156__u201C_((java.lang.String)(("[0I'K=x4\\!M'F"))))));
         throw recoveredValue3;
      }
      if (arg1 == 0) {
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
         boolean recoveredValue5 = com.spire.presentation.packages.sprsyia.spr_u2547__u2516_((java.lang.String)(recoveredValue4));
         if (!((recoveredValue5 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprwdda recoveredValue9 = new com.spire.presentation.packages.sprwdda((java.lang.String)((com.spire.presentation.packages.sprvwja.spr_u2156__u201C_((java.lang.String)(("+#\u0014,\u000e$\u0006m\u0006$\u0010(\u00019\r?\u001b"))))));
            throw recoveredValue9;
         }
         com.spire.presentation.packages.sprvrx recoveredValue11 = new com.spire.presentation.packages.sprvrx();
         com.spire.presentation.packages.sprvrx recoveredValue12 = recoveredValue11;
         this.spr_u233C__u232B__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprldja>)(recoveredValue12));
         com.spire.presentation.packages.sprldja[] recoveredValue13 = new com.spire.presentation.packages.sprldja[0];
         java.lang.Object[] recoveredValue14 = ((com.spire.presentation.packages.sprvrx)(recoveredValue11)).toArray((java.lang.Object[])(recoveredValue13));
         com.spire.presentation.packages.sprldja[] recoveredValue15 = (com.spire.presentation.packages.sprldja[])((java.lang.Object)(recoveredValue14));
         return (com.spire.presentation.packages.sprldja[])(recoveredValue15);
      } else {
         if (!(arg1 == 1)) {
            com.spire.presentation.packages.sprawja recoveredValue21 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprvwja.spr_u2156__u201C_((java.lang.String)((">\u0007,\u0010.\n\u0002\u00129\u000b\"\f"))))), (java.lang.String)((com.spire.presentation.packages.sprasy.spr_u2156__u201C_((java.lang.String)(("\u0018]&\\uJ0\b\u0001G%l<Z0K!G'Q\u001aF9QuG'\b\u0014D9l<Z0K!G'A0["))))));
            throw recoveredValue21;
         }
         java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
         boolean recoveredValue23 = com.spire.presentation.packages.sprsyia.spr_u2547__u2516_((java.lang.String)(recoveredValue22));
         if (!((recoveredValue23 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprwdda recoveredValue27 = new com.spire.presentation.packages.sprwdda((java.lang.String)((com.spire.presentation.packages.sprvwja.spr_u2156__u201C_((java.lang.String)(("+#\u0014,\u000e$\u0006m\u0006$\u0010(\u00019\r?\u001b"))))));
            throw recoveredValue27;
         }
         com.spire.presentation.packages.sprvrx recoveredValue29 = new com.spire.presentation.packages.sprvrx();
         com.spire.presentation.packages.sprvrx recoveredValue30 = recoveredValue29;
         this.spr_u233C__u232B__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprldja>)(recoveredValue30));
         com.spire.presentation.packages.sprldja[] recoveredValue31 = new com.spire.presentation.packages.sprldja[0];
         java.lang.Object[] recoveredValue32 = ((com.spire.presentation.packages.sprvrx)(recoveredValue29)).toArray((java.lang.Object[])(recoveredValue31));
         com.spire.presentation.packages.sprldja[] recoveredValue33 = (com.spire.presentation.packages.sprldja[])((java.lang.Object)(recoveredValue32));
         return (com.spire.presentation.packages.sprldja[])(recoveredValue33);
      }
   }

   private void spr_u250A__u2018_() {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
      int recoveredValue1 = ((java.lang.String)(recoveredValue0)).length();
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue12;
      joinrecoveredValue4: {
if (recoveredValue2 <= 1) {
         recoveredValue12 = (int)(recoveredValue3);
         break joinrecoveredValue4;
      } else {
         java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
         char recoveredValue7 = ((java.lang.String)(recoveredValue6)).charAt((int)(recoveredValue3));
         char recoveredValue8 = com.spire.presentation.packages.sprazia.spr_u201C_;
         if (recoveredValue7 != recoveredValue8) {
            recoveredValue12 = (int)(recoveredValue3);
            break joinrecoveredValue4;
         } else {
            int recoveredValue10 = recoveredValue3 + (-1);
            recoveredValue12 = (int)(recoveredValue10);
            break joinrecoveredValue4;
         }
      }
      }
      java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
      char recoveredValue14 = com.spire.presentation.packages.sprazia.spr_u201C_;
      int recoveredValue15 = com.spire.presentation.packages.sprraia.spr_u2533__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue13), (char)(recoveredValue14), (int)(recoveredValue12));
      int recoveredValue16 = recoveredValue15;
      if (recoveredValue15 == -1) {
         java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprigja)(this)).spr_u201D_ = recoveredValue17;
         ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_ = null;
         return;
      } else {
         if (recoveredValue16 != 0) {
            java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
            int recoveredValue19 = (recoveredValue16 + 1);
            int recoveredValue20 = (recoveredValue12 - recoveredValue16);
            java.lang.String recoveredValue21 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue18), (int)(recoveredValue19), (int)(recoveredValue20));
            ((com.spire.presentation.packages.sprigja)(this)).spr_u201D_ = recoveredValue21;
            joinrecoveredValue22: {
      if (recoveredValue16 != 0) {
               java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
               java.lang.String recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue23), (int)(0), (int)(recoveredValue16));
               ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_ = recoveredValue24;
               
               break joinrecoveredValue22;
            } else {
               boolean recoveredValue26 = com.spire.presentation.packages.sprbcja.spr_u201D_;
               if ((recoveredValue26 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
                  java.lang.String recoveredValue28 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue27), (int)(0), (int)(recoveredValue16));
                  ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_ = recoveredValue28;
                  
                  break joinrecoveredValue22;
               } else {
                  char recoveredValue30 = com.spire.presentation.packages.sprazia.spr_u201C_;
                  java.lang.Character recoveredValue31 = java.lang.Character.valueOf((char)(recoveredValue30));
                  java.lang.String recoveredValue32 = com.spire.presentation.packages.sprraia.spr_u258F__u222B__uFEFF__u2014_((java.lang.Object)(recoveredValue31));
                  ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_ = recoveredValue32;
                  
                  break joinrecoveredValue22;
               }
            }
            }
            boolean recoveredValue34 = com.spire.presentation.packages.sprbcja.spr_u201D_;
            joinrecoveredValue35: {
      if ((recoveredValue34 ? 1 : 0) == 0) {
               
               break joinrecoveredValue35;
            } else {
               java.lang.String recoveredValue37 = ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_;
               int recoveredValue38 = ((java.lang.String)(recoveredValue37)).length();
               if (recoveredValue38 != 2) {
                  
                  break joinrecoveredValue35;
               } else {
                  java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_;
                  char recoveredValue41 = ((java.lang.String)(recoveredValue40)).charAt((int)(1));
                  if (recoveredValue41 != 58) {
                     
                     break joinrecoveredValue35;
                  } else {
                     java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_;
                     char recoveredValue44 = ((java.lang.String)(recoveredValue43)).charAt((int)(0));
                     boolean recoveredValue45 = java.lang.Character.isLetter((char)(recoveredValue44));
                     if ((recoveredValue45 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue35;
                     } else {
                        java.lang.String recoveredValue47 = ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_;
                        char recoveredValue48 = com.spire.presentation.packages.sprazia.spr_u201C_;
                        java.lang.String recoveredValue49 = com.spire.presentation.packages.sprraia.spr_u2501__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue47), (char)(recoveredValue48));
                        ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_ = recoveredValue49;
                        
                        break joinrecoveredValue35;
                     }
                  }
               }
            }
            }
            return;
         } else {
            if (!(recoveredValue12 != 0)) {
               java.lang.String recoveredValue51 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
               ((com.spire.presentation.packages.sprigja)(this)).spr_u201D_ = recoveredValue51;
               ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_ = null;
               return;
            }
            java.lang.String recoveredValue52 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
            int recoveredValue53 = (recoveredValue16 + 1);
            int recoveredValue54 = (recoveredValue12 - recoveredValue16);
            java.lang.String recoveredValue55 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue52), (int)(recoveredValue53), (int)(recoveredValue54));
            ((com.spire.presentation.packages.sprigja)(this)).spr_u201D_ = recoveredValue55;
            joinrecoveredValue56: {
      if (recoveredValue16 != 0) {
               java.lang.String recoveredValue57 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
               java.lang.String recoveredValue58 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue57), (int)(0), (int)(recoveredValue16));
               ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_ = recoveredValue58;
               
               break joinrecoveredValue56;
            } else {
               boolean recoveredValue60 = com.spire.presentation.packages.sprbcja.spr_u201D_;
               if ((recoveredValue60 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
                  java.lang.String recoveredValue62 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue61), (int)(0), (int)(recoveredValue16));
                  ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_ = recoveredValue62;
                  
                  break joinrecoveredValue56;
               } else {
                  char recoveredValue64 = com.spire.presentation.packages.sprazia.spr_u201C_;
                  java.lang.Character recoveredValue65 = java.lang.Character.valueOf((char)(recoveredValue64));
                  java.lang.String recoveredValue66 = com.spire.presentation.packages.sprraia.spr_u258F__u222B__uFEFF__u2014_((java.lang.Object)(recoveredValue65));
                  ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_ = recoveredValue66;
                  
                  break joinrecoveredValue56;
               }
            }
            }
            boolean recoveredValue68 = com.spire.presentation.packages.sprbcja.spr_u201D_;
            joinrecoveredValue69: {
      if ((recoveredValue68 ? 1 : 0) == 0) {
               
               break joinrecoveredValue69;
            } else {
               java.lang.String recoveredValue71 = ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_;
               int recoveredValue72 = ((java.lang.String)(recoveredValue71)).length();
               if (recoveredValue72 != 2) {
                  
                  break joinrecoveredValue69;
               } else {
                  java.lang.String recoveredValue74 = ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_;
                  char recoveredValue75 = ((java.lang.String)(recoveredValue74)).charAt((int)(1));
                  if (recoveredValue75 != 58) {
                     
                     break joinrecoveredValue69;
                  } else {
                     java.lang.String recoveredValue77 = ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_;
                     char recoveredValue78 = ((java.lang.String)(recoveredValue77)).charAt((int)(0));
                     boolean recoveredValue79 = java.lang.Character.isLetter((char)(recoveredValue78));
                     if ((recoveredValue79 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue69;
                     } else {
                        java.lang.String recoveredValue81 = ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_;
                        char recoveredValue82 = com.spire.presentation.packages.sprazia.spr_u201C_;
                        java.lang.String recoveredValue83 = com.spire.presentation.packages.sprraia.spr_u2501__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue81), (char)(recoveredValue82));
                        ((com.spire.presentation.packages.sprigja)(this)).spr_u2026_ = recoveredValue83;
                        
                        break joinrecoveredValue69;
                     }
                  }
               }
            }
            }
            return;
         }
      }
   }

   private void spr_u233C__u232B__uFEFF__u2014_(java.lang.String arg0, int arg1, com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprldja> arg2) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
      java.lang.String[] recoveredValue1 = com.spire.presentation.packages.sprsyia.spr_u250F__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue0), (java.lang.String)(arg0));
      java.lang.String[] recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprldja)(this)).spr_u2031_;
      java.lang.String[] recoveredValue4 = com.spire.presentation.packages.sprsyia.spr_u252F__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue3), (java.lang.String)(arg0));
      java.lang.String[] recoveredValue5 = recoveredValue4;
      java.lang.String[] recoveredValue6 = recoveredValue2;
      int recoveredValue7 = recoveredValue2.length;
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 >= recoveredValue8) {
            java.lang.String[] recoveredValue13 = recoveredValue5;
            int recoveredValue14 = recoveredValue5.length;
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = 0;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(0);
            looprecoveredValue19: while (true) {
               if (recoveredValue18 >= recoveredValue15) {
                  if (arg1 != 1) {
                     return;
                  } else {
                     java.lang.String[] recoveredValue20 = recoveredValue2;
                     int recoveredValue21 = recoveredValue2.length;
                     int recoveredValue22 = recoveredValue21;
                     int recoveredValue23 = 0;
                     int recoveredValue24 = (int)(recoveredValue23);
                     int recoveredValue25 = (int)(0);
                     looprecoveredValue26: while (true) {
                        if (recoveredValue25 >= recoveredValue22) {
                           return;
                        } else {
                           java.lang.String recoveredValue27 = recoveredValue20[recoveredValue24];
                           java.lang.String recoveredValue28 = recoveredValue27;
                           com.spire.presentation.packages.sprigja recoveredValue30 = new com.spire.presentation.packages.sprigja((java.lang.String)(recoveredValue28));
                           int recoveredValue31 = recoveredValue24 + (1);
                           recoveredValue30.spr_u233C__u232B__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprldja>)(arg2));
                           int recoveredValue32 = (int)(recoveredValue31);
                           int recoveredValue33 = (int)(recoveredValue31);
                           recoveredValue24 = recoveredValue32;
                           recoveredValue25 = recoveredValue33;
                           continue looprecoveredValue26;
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue34 = recoveredValue13[recoveredValue17];
                  java.lang.String recoveredValue35 = recoveredValue34;
                  int recoveredValue37;
                  com.spire.presentation.packages.sprzdja recoveredValue38 = new com.spire.presentation.packages.sprzdja((switch (0) { default -> {
                     recoveredValue37 = recoveredValue17 + (1);
                     yield (java.lang.String)(recoveredValue35);
                  } }));
                  ((com.spire.presentation.packages.sprvrx)(arg2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue38));
                  int recoveredValue39 = (int)(recoveredValue37);
                  int recoveredValue40 = (int)(recoveredValue37);
                  recoveredValue17 = recoveredValue39;
                  recoveredValue18 = recoveredValue40;
                  continue looprecoveredValue19;
               }
            }
         } else {
            java.lang.String recoveredValue41 = recoveredValue6[recoveredValue10];
            java.lang.String recoveredValue42 = recoveredValue41;
            int recoveredValue44;
            com.spire.presentation.packages.sprigja recoveredValue45 = new com.spire.presentation.packages.sprigja((switch (0) { default -> {
               recoveredValue44 = recoveredValue10 + (1);
               yield (java.lang.String)(recoveredValue42);
            } }));
            ((com.spire.presentation.packages.sprvrx)(arg2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue45));
            int recoveredValue46 = (int)(recoveredValue44);
            int recoveredValue47 = (int)(recoveredValue44);
            recoveredValue10 = recoveredValue46;
            recoveredValue11 = recoveredValue47;
            continue looprecoveredValue12;
         }
      }
   }
}
