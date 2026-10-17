package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprksn extends sprasn {
   private static final float spr_u2026_ = 10.0F;
   private sprdqn spr_u203C_;
   private static final String spr_u201D_ = "http://www.w3.org/2000/svg";
   private static final String spr_static_spr_u2031_ = "http://www.w3.org/1999/xlink";

   public sprksn(sprdqn sprdqn) {
      super(sprdqn);
      this.spr_u203C_ = sprdqn;
   }

   @sprtea
   @Override
   public void spr_u215A__u2507_/* $VF was: spr⅚┇ */() {
      sprksn sprksn;
      if (this.spr_u203C_.spr_u2545__u2509_/* $VF was: spr╅┉ */().spr_u253D__u2508_/* $VF was: spr┽┈ */()) {
         sprksn = this;
         this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u2541__u00A9_/* $VF was: spr╁© */("svg");
      } else {
         sprksn = this;
         this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u2594__u00AC_/* $VF was: spr▔¬ */("svg");
      }

      sprksn.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u253B__u00A9_/* $VF was: spr┻© */("xmlns", "http://www.w3.org/2000/svg");
      this.spr_u258E__u2507_/* $VF was: spr▎┇ */()
         .spr_u253B__u00A9_/* $VF was: spr┻© */(sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0003`\u0000\u007fTt\u0002e\u0000g"), "http://www.w3.org/1999/xlink");
      this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u253B__u00A9_/* $VF was: spr┻© */("version", "1.1");
   }

   @Override
   public sprsin spr_u2120__u2509_/* $VF was: spr℠┉ */() {
      return new sprhkn(this.spr_u203C_);
   }

   @sprtea
   @Override
   public void spr_u322E__u20DE__u00AC_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprasn)(this)).spr_u2031_;
      com.spire.presentation.packages.sprwvn recoveredValue1 = ((com.spire.presentation.packages.sprasn)(this)).spr_u203C_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).size();
      int recoveredValue3 = (recoveredValue2 - 1);
      int recoveredValue4 = com.spire.presentation.packages.sprnmp.spr_u250B__u252B_((double)(10.0D));
      int recoveredValue5 = (recoveredValue3 * recoveredValue4);
      int recoveredValue6 = (recoveredValue0 + recoveredValue5);
      ((com.spire.presentation.packages.sprasn)(this)).spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprdqn recoveredValue7 = ((com.spire.presentation.packages.sprksn)(this)).spr_u203C_;
      com.spire.presentation.packages.spronn recoveredValue8 = ((com.spire.presentation.packages.sprdqn)(recoveredValue7)).spr_u2545__u2509_();
      boolean recoveredValue9 = ((com.spire.presentation.packages.spronn)(recoveredValue8)).spr_u2551__u2507_();
      if ((recoveredValue9 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprwin recoveredValue10 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
         java.lang.String recoveredValue11 = "width";
         int recoveredValue12 = ((com.spire.presentation.packages.sprasn)(this)).spr_u2026_;
         java.lang.String recoveredValue13 = java.lang.Integer.toString((int)(recoveredValue12));
         ((com.spire.presentation.packages.sprwin)(recoveredValue10)).spr_u253B__u00A9_((java.lang.String)(recoveredValue11), (java.lang.String)(recoveredValue13));
         com.spire.presentation.packages.sprwin recoveredValue14 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
         java.lang.String recoveredValue15 = "height";
         int recoveredValue16 = ((com.spire.presentation.packages.sprasn)(this)).spr_u2031_;
         java.lang.String recoveredValue17 = java.lang.Integer.toString((int)(recoveredValue16));
         ((com.spire.presentation.packages.sprwin)(recoveredValue14)).spr_u253B__u00A9_((java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue17));
         com.spire.presentation.packages.sprcjn recoveredValue18 = ((com.spire.presentation.packages.sprksn)(this)).spr_u2531__u00AC_();
         com.spire.presentation.packages.sprron recoveredValue19 = ((com.spire.presentation.packages.sprcjn)(recoveredValue18)).spr_u253E__u2508_();
         java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprron)(recoveredValue19)).spr_u2542__u2507_();
         boolean recoveredValue21 = com.spire.presentation.packages.sprznp.spr_u2589__u252A_((java.lang.String)(recoveredValue20));
         if ((recoveredValue21 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprcjn recoveredValue22 = ((com.spire.presentation.packages.sprksn)(this)).spr_u2531__u00AC_();
            ((com.spire.presentation.packages.sprcjn)(recoveredValue22)).spr_u2031__u250A_();
            com.spire.presentation.packages.sprwin recoveredValue23 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
            java.lang.String recoveredValue24 = "g";
            ((com.spire.presentation.packages.sprwin)(recoveredValue23)).spr_u2541__u00A9_((java.lang.String)(recoveredValue24));
            com.spire.presentation.packages.sprwin recoveredValue25 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
            java.lang.String recoveredValue26 = "transform";
            java.lang.String recoveredValue27 = "7\u0007%\b!LuJwWwWwM";
            java.lang.String recoveredValue28 = com.spire.presentation.packages.sprbdd.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
            ((com.spire.presentation.packages.sprwin)(recoveredValue25)).spr_u253B__u00A9_((java.lang.String)(recoveredValue26), (java.lang.String)(recoveredValue28));
            float recoveredValue29 = 0.0F;
            com.spire.presentation.packages.sprwvn recoveredValue30 = ((com.spire.presentation.packages.sprasn)(this)).spr_u203C_;
            java.util.Iterator recoveredValue31 = ((java.lang.Iterable)(recoveredValue30)).iterator();
            java.util.Iterator recoveredValue32 = recoveredValue31;
            float recoveredValue33 = (float)(recoveredValue29);
            java.util.Iterator recoveredValue34 = (java.util.Iterator)(recoveredValue31);
            looprecoveredValue35: while (true) {
               boolean recoveredValue36 = ((java.util.Iterator)(recoveredValue34)).hasNext();
               if ((recoveredValue36 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprwin recoveredValue37 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprwin)(recoveredValue37)).spr_u2109__u00AC_();
                  com.spire.presentation.packages.sprdqn recoveredValue38 = ((com.spire.presentation.packages.sprksn)(this)).spr_u203C_;
                  com.spire.presentation.packages.spronn recoveredValue39 = ((com.spire.presentation.packages.sprdqn)(recoveredValue38)).spr_u2545__u2509_();
                  boolean recoveredValue40 = ((com.spire.presentation.packages.spronn)(recoveredValue39)).spr_u253D__u2508_();
                  if (!((recoveredValue40 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprwin recoveredValue41 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue41)).spr_u2109__u00AC_();
                     com.spire.presentation.packages.sprwin recoveredValue42 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue42)).spr_u222D__u00AE_();
                     return;
                  }
                  com.spire.presentation.packages.sprwin recoveredValue43 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprwin)(recoveredValue43)).spr_u322E__u20DE__u00AC_();
                  return;
               } else {
                  java.lang.Object recoveredValue44 = ((java.util.Iterator)(recoveredValue32)).next();
                  com.spire.presentation.packages.sprhkn recoveredValue45 = (com.spire.presentation.packages.sprhkn)((java.lang.Object)(recoveredValue44));
                  com.spire.presentation.packages.sprhkn recoveredValue46 = recoveredValue45;
                  int recoveredValue47 = ((com.spire.presentation.packages.sprasn)(this)).spr_u2026_;
                  double recoveredValue48 = (double)(recoveredValue47);
                  double recoveredValue49 = com.spire.presentation.packages.sprnmp.spr_u2534__u252B_((double)(recoveredValue48));
                  float recoveredValue50 = (float)(recoveredValue49);
                  com.spire.presentation.packages.sprphja recoveredValue51 = ((com.spire.presentation.packages.sprhkn)(recoveredValue46)).spr_u2517__u2508_();
                  float recoveredValue52 = ((com.spire.presentation.packages.sprphja)(recoveredValue51)).spr_u222B__u00AC_();
                  float recoveredValue53 = (recoveredValue50 - recoveredValue52);
                  float recoveredValue54 = (recoveredValue53 / 2.0F);
                  float recoveredValue55 = recoveredValue54;
                  com.spire.presentation.packages.sprwin recoveredValue56 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  java.lang.String recoveredValue57 = "g";
                  ((com.spire.presentation.packages.sprwin)(recoveredValue56)).spr_u2541__u00A9_((java.lang.String)(recoveredValue57));
                  int recoveredValue58 = (recoveredValue55 > 0.0F ? 1 : recoveredValue55 == 0.0F ? 0 : -1);
                  if (recoveredValue58 > 0) {
                     com.spire.presentation.packages.sprwin recoveredValue59 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     java.lang.String recoveredValue60 = "transform";
                     java.lang.String recoveredValue61 = "\u001a~\u000fb\u001d`\u000fx\u000b$\u0015<\u0013 \u0015=\u0013%";
                     java.lang.String recoveredValue62 = com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(recoveredValue61));
                     java.lang.Object[] recoveredValue63 = new java.lang.Object[2];
                     java.lang.String recoveredValue64 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue55));
                     ((java.lang.Object[])(recoveredValue63))[0] = recoveredValue64;
                     java.lang.String recoveredValue65 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue33));
                     ((java.lang.Object[])(recoveredValue63))[1] = recoveredValue65;
                     java.lang.String recoveredValue66 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue62), (java.lang.Object[])(recoveredValue63));
                     ((com.spire.presentation.packages.sprwin)(recoveredValue59)).spr_u253B__u00A9_((java.lang.String)(recoveredValue60), (java.lang.String)(recoveredValue66));
                     ((com.spire.presentation.packages.sprhkn)(recoveredValue46)).spr_u233A__u2508_();
                     com.spire.presentation.packages.sprwin recoveredValue67 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue67)).spr_u2109__u00AC_();
                     com.spire.presentation.packages.sprphja recoveredValue68 = ((com.spire.presentation.packages.sprhkn)(recoveredValue46)).spr_u2517__u2508_();
                     float recoveredValue69 = ((com.spire.presentation.packages.sprphja)(recoveredValue68)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue70 = (recoveredValue69 + 10.0F);
                     float recoveredValue71 = (recoveredValue33 + recoveredValue70);
                     float recoveredValue72 = recoveredValue71;
                     float recoveredValue73 = (float)(recoveredValue72);
                     java.util.Iterator recoveredValue74 = (java.util.Iterator)(recoveredValue32);
                     recoveredValue33 = recoveredValue73;
                     recoveredValue34 = recoveredValue74;
                     continue looprecoveredValue35;
                  } else {
                     int recoveredValue75 = (recoveredValue33 > 0.0F ? 1 : recoveredValue33 == 0.0F ? 0 : -1);
                     if (recoveredValue75 <= 0) {
                        ((com.spire.presentation.packages.sprhkn)(recoveredValue46)).spr_u233A__u2508_();
                        com.spire.presentation.packages.sprwin recoveredValue76 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprwin)(recoveredValue76)).spr_u2109__u00AC_();
                        com.spire.presentation.packages.sprphja recoveredValue77 = ((com.spire.presentation.packages.sprhkn)(recoveredValue46)).spr_u2517__u2508_();
                        float recoveredValue78 = ((com.spire.presentation.packages.sprphja)(recoveredValue77)).spr_u2525__uFEFF__u2014_();
                        float recoveredValue79 = (recoveredValue78 + 10.0F);
                        float recoveredValue80 = (recoveredValue33 + recoveredValue79);
                        float recoveredValue81 = recoveredValue80;
                        float recoveredValue82 = (float)(recoveredValue81);
                        java.util.Iterator recoveredValue83 = (java.util.Iterator)(recoveredValue32);
                        recoveredValue33 = recoveredValue82;
                        recoveredValue34 = recoveredValue83;
                        continue looprecoveredValue35;
                     } else {
                        com.spire.presentation.packages.sprwin recoveredValue84 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        java.lang.String recoveredValue85 = "transform";
                        java.lang.String recoveredValue86 = "\u001a~\u000fb\u001d`\u000fx\u000b$\u0015<\u0013 \u0015=\u0013%";
                        java.lang.String recoveredValue87 = com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(recoveredValue86));
                        java.lang.Object[] recoveredValue88 = new java.lang.Object[2];
                        java.lang.String recoveredValue89 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue55));
                        ((java.lang.Object[])(recoveredValue88))[0] = recoveredValue89;
                        java.lang.String recoveredValue90 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue33));
                        ((java.lang.Object[])(recoveredValue88))[1] = recoveredValue90;
                        java.lang.String recoveredValue91 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue87), (java.lang.Object[])(recoveredValue88));
                        ((com.spire.presentation.packages.sprwin)(recoveredValue84)).spr_u253B__u00A9_((java.lang.String)(recoveredValue85), (java.lang.String)(recoveredValue91));
                        ((com.spire.presentation.packages.sprhkn)(recoveredValue46)).spr_u233A__u2508_();
                        com.spire.presentation.packages.sprwin recoveredValue92 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprwin)(recoveredValue92)).spr_u2109__u00AC_();
                        com.spire.presentation.packages.sprphja recoveredValue93 = ((com.spire.presentation.packages.sprhkn)(recoveredValue46)).spr_u2517__u2508_();
                        float recoveredValue94 = ((com.spire.presentation.packages.sprphja)(recoveredValue93)).spr_u2525__uFEFF__u2014_();
                        float recoveredValue95 = (recoveredValue94 + 10.0F);
                        float recoveredValue96 = (recoveredValue33 + recoveredValue95);
                        float recoveredValue97 = recoveredValue96;
                        float recoveredValue98 = (float)(recoveredValue97);
                        java.util.Iterator recoveredValue99 = (java.util.Iterator)(recoveredValue32);
                        recoveredValue33 = recoveredValue98;
                        recoveredValue34 = recoveredValue99;
                        continue looprecoveredValue35;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprwin recoveredValue100 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
            java.lang.String recoveredValue101 = ")i\u0000i\u001cm\u001ai\n,\fuNw^q";
            java.lang.String recoveredValue102 = com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(recoveredValue101));
            java.lang.Object[] recoveredValue103 = new java.lang.Object[1];
            com.spire.presentation.packages.sprcjn recoveredValue104 = ((com.spire.presentation.packages.sprksn)(this)).spr_u2531__u00AC_();
            com.spire.presentation.packages.sprron recoveredValue105 = ((com.spire.presentation.packages.sprcjn)(recoveredValue104)).spr_u253E__u2508_();
            java.lang.String recoveredValue106 = ((com.spire.presentation.packages.sprron)(recoveredValue105)).spr_u2542__u2507_();
            ((java.lang.Object[])(recoveredValue103))[0] = recoveredValue106;
            java.lang.String recoveredValue107 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue102), (java.lang.Object[])(recoveredValue103));
            ((com.spire.presentation.packages.sprwin)(recoveredValue100)).spr_u2541__u2508_((java.lang.String)(recoveredValue107));
            com.spire.presentation.packages.sprcjn recoveredValue108 = ((com.spire.presentation.packages.sprksn)(this)).spr_u2531__u00AC_();
            ((com.spire.presentation.packages.sprcjn)(recoveredValue108)).spr_u2031__u250A_();
            com.spire.presentation.packages.sprwin recoveredValue109 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
            java.lang.String recoveredValue110 = "g";
            ((com.spire.presentation.packages.sprwin)(recoveredValue109)).spr_u2541__u00A9_((java.lang.String)(recoveredValue110));
            com.spire.presentation.packages.sprwin recoveredValue111 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
            java.lang.String recoveredValue112 = "transform";
            java.lang.String recoveredValue113 = "7\u0007%\b!LuJwWwWwM";
            java.lang.String recoveredValue114 = com.spire.presentation.packages.sprbdd.spr_u2156__u201C_((java.lang.String)(recoveredValue113));
            ((com.spire.presentation.packages.sprwin)(recoveredValue111)).spr_u253B__u00A9_((java.lang.String)(recoveredValue112), (java.lang.String)(recoveredValue114));
            float recoveredValue115 = 0.0F;
            com.spire.presentation.packages.sprwvn recoveredValue116 = ((com.spire.presentation.packages.sprasn)(this)).spr_u203C_;
            java.util.Iterator recoveredValue117 = ((java.lang.Iterable)(recoveredValue116)).iterator();
            java.util.Iterator recoveredValue118 = recoveredValue117;
            float recoveredValue119 = (float)(recoveredValue115);
            java.util.Iterator recoveredValue120 = (java.util.Iterator)(recoveredValue117);
            looprecoveredValue121: while (true) {
               boolean recoveredValue122 = ((java.util.Iterator)(recoveredValue120)).hasNext();
               if ((recoveredValue122 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprwin recoveredValue123 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprwin)(recoveredValue123)).spr_u2109__u00AC_();
                  com.spire.presentation.packages.sprdqn recoveredValue124 = ((com.spire.presentation.packages.sprksn)(this)).spr_u203C_;
                  com.spire.presentation.packages.spronn recoveredValue125 = ((com.spire.presentation.packages.sprdqn)(recoveredValue124)).spr_u2545__u2509_();
                  boolean recoveredValue126 = ((com.spire.presentation.packages.spronn)(recoveredValue125)).spr_u253D__u2508_();
                  if (!((recoveredValue126 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprwin recoveredValue127 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue127)).spr_u2109__u00AC_();
                     com.spire.presentation.packages.sprwin recoveredValue128 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue128)).spr_u222D__u00AE_();
                     return;
                  }
                  com.spire.presentation.packages.sprwin recoveredValue129 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprwin)(recoveredValue129)).spr_u322E__u20DE__u00AC_();
                  return;
               } else {
                  java.lang.Object recoveredValue130 = ((java.util.Iterator)(recoveredValue118)).next();
                  com.spire.presentation.packages.sprhkn recoveredValue131 = (com.spire.presentation.packages.sprhkn)((java.lang.Object)(recoveredValue130));
                  com.spire.presentation.packages.sprhkn recoveredValue132 = recoveredValue131;
                  int recoveredValue133 = ((com.spire.presentation.packages.sprasn)(this)).spr_u2026_;
                  double recoveredValue134 = (double)(recoveredValue133);
                  double recoveredValue135 = com.spire.presentation.packages.sprnmp.spr_u2534__u252B_((double)(recoveredValue134));
                  float recoveredValue136 = (float)(recoveredValue135);
                  com.spire.presentation.packages.sprphja recoveredValue137 = ((com.spire.presentation.packages.sprhkn)(recoveredValue132)).spr_u2517__u2508_();
                  float recoveredValue138 = ((com.spire.presentation.packages.sprphja)(recoveredValue137)).spr_u222B__u00AC_();
                  float recoveredValue139 = (recoveredValue136 - recoveredValue138);
                  float recoveredValue140 = (recoveredValue139 / 2.0F);
                  float recoveredValue141 = recoveredValue140;
                  com.spire.presentation.packages.sprwin recoveredValue142 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  java.lang.String recoveredValue143 = "g";
                  ((com.spire.presentation.packages.sprwin)(recoveredValue142)).spr_u2541__u00A9_((java.lang.String)(recoveredValue143));
                  int recoveredValue144 = (recoveredValue141 > 0.0F ? 1 : recoveredValue141 == 0.0F ? 0 : -1);
                  if (recoveredValue144 > 0) {
                     com.spire.presentation.packages.sprwin recoveredValue145 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     java.lang.String recoveredValue146 = "transform";
                     java.lang.String recoveredValue147 = "\u001a~\u000fb\u001d`\u000fx\u000b$\u0015<\u0013 \u0015=\u0013%";
                     java.lang.String recoveredValue148 = com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(recoveredValue147));
                     java.lang.Object[] recoveredValue149 = new java.lang.Object[2];
                     java.lang.String recoveredValue150 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue141));
                     ((java.lang.Object[])(recoveredValue149))[0] = recoveredValue150;
                     java.lang.String recoveredValue151 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue119));
                     ((java.lang.Object[])(recoveredValue149))[1] = recoveredValue151;
                     java.lang.String recoveredValue152 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue148), (java.lang.Object[])(recoveredValue149));
                     ((com.spire.presentation.packages.sprwin)(recoveredValue145)).spr_u253B__u00A9_((java.lang.String)(recoveredValue146), (java.lang.String)(recoveredValue152));
                     ((com.spire.presentation.packages.sprhkn)(recoveredValue132)).spr_u233A__u2508_();
                     com.spire.presentation.packages.sprwin recoveredValue153 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue153)).spr_u2109__u00AC_();
                     com.spire.presentation.packages.sprphja recoveredValue154 = ((com.spire.presentation.packages.sprhkn)(recoveredValue132)).spr_u2517__u2508_();
                     float recoveredValue155 = ((com.spire.presentation.packages.sprphja)(recoveredValue154)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue156 = (recoveredValue155 + 10.0F);
                     float recoveredValue157 = (recoveredValue119 + recoveredValue156);
                     float recoveredValue158 = recoveredValue157;
                     float recoveredValue159 = (float)(recoveredValue158);
                     java.util.Iterator recoveredValue160 = (java.util.Iterator)(recoveredValue118);
                     recoveredValue119 = recoveredValue159;
                     recoveredValue120 = recoveredValue160;
                     continue looprecoveredValue121;
                  } else {
                     int recoveredValue161 = (recoveredValue119 > 0.0F ? 1 : recoveredValue119 == 0.0F ? 0 : -1);
                     if (recoveredValue161 <= 0) {
                        ((com.spire.presentation.packages.sprhkn)(recoveredValue132)).spr_u233A__u2508_();
                        com.spire.presentation.packages.sprwin recoveredValue162 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprwin)(recoveredValue162)).spr_u2109__u00AC_();
                        com.spire.presentation.packages.sprphja recoveredValue163 = ((com.spire.presentation.packages.sprhkn)(recoveredValue132)).spr_u2517__u2508_();
                        float recoveredValue164 = ((com.spire.presentation.packages.sprphja)(recoveredValue163)).spr_u2525__uFEFF__u2014_();
                        float recoveredValue165 = (recoveredValue164 + 10.0F);
                        float recoveredValue166 = (recoveredValue119 + recoveredValue165);
                        float recoveredValue167 = recoveredValue166;
                        float recoveredValue168 = (float)(recoveredValue167);
                        java.util.Iterator recoveredValue169 = (java.util.Iterator)(recoveredValue118);
                        recoveredValue119 = recoveredValue168;
                        recoveredValue120 = recoveredValue169;
                        continue looprecoveredValue121;
                     } else {
                        com.spire.presentation.packages.sprwin recoveredValue170 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        java.lang.String recoveredValue171 = "transform";
                        java.lang.String recoveredValue172 = "\u001a~\u000fb\u001d`\u000fx\u000b$\u0015<\u0013 \u0015=\u0013%";
                        java.lang.String recoveredValue173 = com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(recoveredValue172));
                        java.lang.Object[] recoveredValue174 = new java.lang.Object[2];
                        java.lang.String recoveredValue175 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue141));
                        ((java.lang.Object[])(recoveredValue174))[0] = recoveredValue175;
                        java.lang.String recoveredValue176 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue119));
                        ((java.lang.Object[])(recoveredValue174))[1] = recoveredValue176;
                        java.lang.String recoveredValue177 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue173), (java.lang.Object[])(recoveredValue174));
                        ((com.spire.presentation.packages.sprwin)(recoveredValue170)).spr_u253B__u00A9_((java.lang.String)(recoveredValue171), (java.lang.String)(recoveredValue177));
                        ((com.spire.presentation.packages.sprhkn)(recoveredValue132)).spr_u233A__u2508_();
                        com.spire.presentation.packages.sprwin recoveredValue178 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprwin)(recoveredValue178)).spr_u2109__u00AC_();
                        com.spire.presentation.packages.sprphja recoveredValue179 = ((com.spire.presentation.packages.sprhkn)(recoveredValue132)).spr_u2517__u2508_();
                        float recoveredValue180 = ((com.spire.presentation.packages.sprphja)(recoveredValue179)).spr_u2525__uFEFF__u2014_();
                        float recoveredValue181 = (recoveredValue180 + 10.0F);
                        float recoveredValue182 = (recoveredValue119 + recoveredValue181);
                        float recoveredValue183 = recoveredValue182;
                        float recoveredValue184 = (float)(recoveredValue183);
                        java.util.Iterator recoveredValue185 = (java.util.Iterator)(recoveredValue118);
                        recoveredValue119 = recoveredValue184;
                        recoveredValue120 = recoveredValue185;
                        continue looprecoveredValue121;
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprwin recoveredValue186 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
         java.lang.String recoveredValue187 = "width";
         java.lang.String recoveredValue188 = "uTtA";
         java.lang.String recoveredValue189 = com.spire.presentation.packages.sprbdd.spr_u2156__u201C_((java.lang.String)(recoveredValue188));
         ((com.spire.presentation.packages.sprwin)(recoveredValue186)).spr_u253B__u00A9_((java.lang.String)(recoveredValue187), (java.lang.String)(recoveredValue189));
         com.spire.presentation.packages.sprwin recoveredValue190 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
         java.lang.String recoveredValue191 = "height";
         java.lang.String recoveredValue192 = "_<^)";
         java.lang.String recoveredValue193 = com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(recoveredValue192));
         ((com.spire.presentation.packages.sprwin)(recoveredValue190)).spr_u253B__u00A9_((java.lang.String)(recoveredValue191), (java.lang.String)(recoveredValue193));
         com.spire.presentation.packages.sprwin recoveredValue194 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
         java.lang.String recoveredValue195 = "viewBox";
         java.lang.String recoveredValue196 = "TdTd\u001ft\u0019d\u001fu\u0019";
         java.lang.String recoveredValue197 = com.spire.presentation.packages.sprbdd.spr_u2156__u201C_((java.lang.String)(recoveredValue196));
         java.lang.Object[] recoveredValue198 = new java.lang.Object[2];
         int recoveredValue199 = ((com.spire.presentation.packages.sprasn)(this)).spr_u2026_;
         java.lang.Integer recoveredValue200 = java.lang.Integer.valueOf((int)(recoveredValue199));
         ((java.lang.Object[])(recoveredValue198))[0] = recoveredValue200;
         int recoveredValue201 = ((com.spire.presentation.packages.sprasn)(this)).spr_u2031_;
         java.lang.Integer recoveredValue202 = java.lang.Integer.valueOf((int)(recoveredValue201));
         ((java.lang.Object[])(recoveredValue198))[1] = recoveredValue202;
         java.lang.String recoveredValue203 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue197), (java.lang.Object[])(recoveredValue198));
         ((com.spire.presentation.packages.sprwin)(recoveredValue194)).spr_u253B__u00A9_((java.lang.String)(recoveredValue195), (java.lang.String)(recoveredValue203));
         com.spire.presentation.packages.sprcjn recoveredValue204 = ((com.spire.presentation.packages.sprksn)(this)).spr_u2531__u00AC_();
         com.spire.presentation.packages.sprron recoveredValue205 = ((com.spire.presentation.packages.sprcjn)(recoveredValue204)).spr_u253E__u2508_();
         java.lang.String recoveredValue206 = ((com.spire.presentation.packages.sprron)(recoveredValue205)).spr_u2542__u2507_();
         boolean recoveredValue207 = com.spire.presentation.packages.sprznp.spr_u2589__u252A_((java.lang.String)(recoveredValue206));
         if ((recoveredValue207 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprcjn recoveredValue208 = ((com.spire.presentation.packages.sprksn)(this)).spr_u2531__u00AC_();
            ((com.spire.presentation.packages.sprcjn)(recoveredValue208)).spr_u2031__u250A_();
            com.spire.presentation.packages.sprwin recoveredValue209 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
            java.lang.String recoveredValue210 = "g";
            ((com.spire.presentation.packages.sprwin)(recoveredValue209)).spr_u2541__u00A9_((java.lang.String)(recoveredValue210));
            com.spire.presentation.packages.sprwin recoveredValue211 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
            java.lang.String recoveredValue212 = "transform";
            java.lang.String recoveredValue213 = "7\u0007%\b!LuJwWwWwM";
            java.lang.String recoveredValue214 = com.spire.presentation.packages.sprbdd.spr_u2156__u201C_((java.lang.String)(recoveredValue213));
            ((com.spire.presentation.packages.sprwin)(recoveredValue211)).spr_u253B__u00A9_((java.lang.String)(recoveredValue212), (java.lang.String)(recoveredValue214));
            float recoveredValue215 = 0.0F;
            com.spire.presentation.packages.sprwvn recoveredValue216 = ((com.spire.presentation.packages.sprasn)(this)).spr_u203C_;
            java.util.Iterator recoveredValue217 = ((java.lang.Iterable)(recoveredValue216)).iterator();
            java.util.Iterator recoveredValue218 = recoveredValue217;
            float recoveredValue219 = (float)(recoveredValue215);
            java.util.Iterator recoveredValue220 = (java.util.Iterator)(recoveredValue217);
            looprecoveredValue221: while (true) {
               boolean recoveredValue222 = ((java.util.Iterator)(recoveredValue220)).hasNext();
               if ((recoveredValue222 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprwin recoveredValue223 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprwin)(recoveredValue223)).spr_u2109__u00AC_();
                  com.spire.presentation.packages.sprdqn recoveredValue224 = ((com.spire.presentation.packages.sprksn)(this)).spr_u203C_;
                  com.spire.presentation.packages.spronn recoveredValue225 = ((com.spire.presentation.packages.sprdqn)(recoveredValue224)).spr_u2545__u2509_();
                  boolean recoveredValue226 = ((com.spire.presentation.packages.spronn)(recoveredValue225)).spr_u253D__u2508_();
                  if (!((recoveredValue226 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprwin recoveredValue227 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue227)).spr_u2109__u00AC_();
                     com.spire.presentation.packages.sprwin recoveredValue228 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue228)).spr_u222D__u00AE_();
                     return;
                  }
                  com.spire.presentation.packages.sprwin recoveredValue229 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprwin)(recoveredValue229)).spr_u322E__u20DE__u00AC_();
                  return;
               } else {
                  java.lang.Object recoveredValue230 = ((java.util.Iterator)(recoveredValue218)).next();
                  com.spire.presentation.packages.sprhkn recoveredValue231 = (com.spire.presentation.packages.sprhkn)((java.lang.Object)(recoveredValue230));
                  com.spire.presentation.packages.sprhkn recoveredValue232 = recoveredValue231;
                  int recoveredValue233 = ((com.spire.presentation.packages.sprasn)(this)).spr_u2026_;
                  double recoveredValue234 = (double)(recoveredValue233);
                  double recoveredValue235 = com.spire.presentation.packages.sprnmp.spr_u2534__u252B_((double)(recoveredValue234));
                  float recoveredValue236 = (float)(recoveredValue235);
                  com.spire.presentation.packages.sprphja recoveredValue237 = ((com.spire.presentation.packages.sprhkn)(recoveredValue232)).spr_u2517__u2508_();
                  float recoveredValue238 = ((com.spire.presentation.packages.sprphja)(recoveredValue237)).spr_u222B__u00AC_();
                  float recoveredValue239 = (recoveredValue236 - recoveredValue238);
                  float recoveredValue240 = (recoveredValue239 / 2.0F);
                  float recoveredValue241 = recoveredValue240;
                  com.spire.presentation.packages.sprwin recoveredValue242 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  java.lang.String recoveredValue243 = "g";
                  ((com.spire.presentation.packages.sprwin)(recoveredValue242)).spr_u2541__u00A9_((java.lang.String)(recoveredValue243));
                  int recoveredValue244 = (recoveredValue241 > 0.0F ? 1 : recoveredValue241 == 0.0F ? 0 : -1);
                  if (recoveredValue244 > 0) {
                     com.spire.presentation.packages.sprwin recoveredValue245 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     java.lang.String recoveredValue246 = "transform";
                     java.lang.String recoveredValue247 = "\u001a~\u000fb\u001d`\u000fx\u000b$\u0015<\u0013 \u0015=\u0013%";
                     java.lang.String recoveredValue248 = com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(recoveredValue247));
                     java.lang.Object[] recoveredValue249 = new java.lang.Object[2];
                     java.lang.String recoveredValue250 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue241));
                     ((java.lang.Object[])(recoveredValue249))[0] = recoveredValue250;
                     java.lang.String recoveredValue251 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue219));
                     ((java.lang.Object[])(recoveredValue249))[1] = recoveredValue251;
                     java.lang.String recoveredValue252 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue248), (java.lang.Object[])(recoveredValue249));
                     ((com.spire.presentation.packages.sprwin)(recoveredValue245)).spr_u253B__u00A9_((java.lang.String)(recoveredValue246), (java.lang.String)(recoveredValue252));
                     ((com.spire.presentation.packages.sprhkn)(recoveredValue232)).spr_u233A__u2508_();
                     com.spire.presentation.packages.sprwin recoveredValue253 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue253)).spr_u2109__u00AC_();
                     com.spire.presentation.packages.sprphja recoveredValue254 = ((com.spire.presentation.packages.sprhkn)(recoveredValue232)).spr_u2517__u2508_();
                     float recoveredValue255 = ((com.spire.presentation.packages.sprphja)(recoveredValue254)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue256 = (recoveredValue255 + 10.0F);
                     float recoveredValue257 = (recoveredValue219 + recoveredValue256);
                     float recoveredValue258 = recoveredValue257;
                     float recoveredValue259 = (float)(recoveredValue258);
                     java.util.Iterator recoveredValue260 = (java.util.Iterator)(recoveredValue218);
                     recoveredValue219 = recoveredValue259;
                     recoveredValue220 = recoveredValue260;
                     continue looprecoveredValue221;
                  } else {
                     int recoveredValue261 = (recoveredValue219 > 0.0F ? 1 : recoveredValue219 == 0.0F ? 0 : -1);
                     if (recoveredValue261 <= 0) {
                        ((com.spire.presentation.packages.sprhkn)(recoveredValue232)).spr_u233A__u2508_();
                        com.spire.presentation.packages.sprwin recoveredValue262 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprwin)(recoveredValue262)).spr_u2109__u00AC_();
                        com.spire.presentation.packages.sprphja recoveredValue263 = ((com.spire.presentation.packages.sprhkn)(recoveredValue232)).spr_u2517__u2508_();
                        float recoveredValue264 = ((com.spire.presentation.packages.sprphja)(recoveredValue263)).spr_u2525__uFEFF__u2014_();
                        float recoveredValue265 = (recoveredValue264 + 10.0F);
                        float recoveredValue266 = (recoveredValue219 + recoveredValue265);
                        float recoveredValue267 = recoveredValue266;
                        float recoveredValue268 = (float)(recoveredValue267);
                        java.util.Iterator recoveredValue269 = (java.util.Iterator)(recoveredValue218);
                        recoveredValue219 = recoveredValue268;
                        recoveredValue220 = recoveredValue269;
                        continue looprecoveredValue221;
                     } else {
                        com.spire.presentation.packages.sprwin recoveredValue270 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        java.lang.String recoveredValue271 = "transform";
                        java.lang.String recoveredValue272 = "\u001a~\u000fb\u001d`\u000fx\u000b$\u0015<\u0013 \u0015=\u0013%";
                        java.lang.String recoveredValue273 = com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(recoveredValue272));
                        java.lang.Object[] recoveredValue274 = new java.lang.Object[2];
                        java.lang.String recoveredValue275 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue241));
                        ((java.lang.Object[])(recoveredValue274))[0] = recoveredValue275;
                        java.lang.String recoveredValue276 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue219));
                        ((java.lang.Object[])(recoveredValue274))[1] = recoveredValue276;
                        java.lang.String recoveredValue277 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue273), (java.lang.Object[])(recoveredValue274));
                        ((com.spire.presentation.packages.sprwin)(recoveredValue270)).spr_u253B__u00A9_((java.lang.String)(recoveredValue271), (java.lang.String)(recoveredValue277));
                        ((com.spire.presentation.packages.sprhkn)(recoveredValue232)).spr_u233A__u2508_();
                        com.spire.presentation.packages.sprwin recoveredValue278 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprwin)(recoveredValue278)).spr_u2109__u00AC_();
                        com.spire.presentation.packages.sprphja recoveredValue279 = ((com.spire.presentation.packages.sprhkn)(recoveredValue232)).spr_u2517__u2508_();
                        float recoveredValue280 = ((com.spire.presentation.packages.sprphja)(recoveredValue279)).spr_u2525__uFEFF__u2014_();
                        float recoveredValue281 = (recoveredValue280 + 10.0F);
                        float recoveredValue282 = (recoveredValue219 + recoveredValue281);
                        float recoveredValue283 = recoveredValue282;
                        float recoveredValue284 = (float)(recoveredValue283);
                        java.util.Iterator recoveredValue285 = (java.util.Iterator)(recoveredValue218);
                        recoveredValue219 = recoveredValue284;
                        recoveredValue220 = recoveredValue285;
                        continue looprecoveredValue221;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprwin recoveredValue286 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
            java.lang.String recoveredValue287 = ")i\u0000i\u001cm\u001ai\n,\fuNw^q";
            java.lang.String recoveredValue288 = com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(recoveredValue287));
            java.lang.Object[] recoveredValue289 = new java.lang.Object[1];
            com.spire.presentation.packages.sprcjn recoveredValue290 = ((com.spire.presentation.packages.sprksn)(this)).spr_u2531__u00AC_();
            com.spire.presentation.packages.sprron recoveredValue291 = ((com.spire.presentation.packages.sprcjn)(recoveredValue290)).spr_u253E__u2508_();
            java.lang.String recoveredValue292 = ((com.spire.presentation.packages.sprron)(recoveredValue291)).spr_u2542__u2507_();
            ((java.lang.Object[])(recoveredValue289))[0] = recoveredValue292;
            java.lang.String recoveredValue293 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue288), (java.lang.Object[])(recoveredValue289));
            ((com.spire.presentation.packages.sprwin)(recoveredValue286)).spr_u2541__u2508_((java.lang.String)(recoveredValue293));
            com.spire.presentation.packages.sprcjn recoveredValue294 = ((com.spire.presentation.packages.sprksn)(this)).spr_u2531__u00AC_();
            ((com.spire.presentation.packages.sprcjn)(recoveredValue294)).spr_u2031__u250A_();
            com.spire.presentation.packages.sprwin recoveredValue295 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
            java.lang.String recoveredValue296 = "g";
            ((com.spire.presentation.packages.sprwin)(recoveredValue295)).spr_u2541__u00A9_((java.lang.String)(recoveredValue296));
            com.spire.presentation.packages.sprwin recoveredValue297 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
            java.lang.String recoveredValue298 = "transform";
            java.lang.String recoveredValue299 = "7\u0007%\b!LuJwWwWwM";
            java.lang.String recoveredValue300 = com.spire.presentation.packages.sprbdd.spr_u2156__u201C_((java.lang.String)(recoveredValue299));
            ((com.spire.presentation.packages.sprwin)(recoveredValue297)).spr_u253B__u00A9_((java.lang.String)(recoveredValue298), (java.lang.String)(recoveredValue300));
            float recoveredValue301 = 0.0F;
            com.spire.presentation.packages.sprwvn recoveredValue302 = ((com.spire.presentation.packages.sprasn)(this)).spr_u203C_;
            java.util.Iterator recoveredValue303 = ((java.lang.Iterable)(recoveredValue302)).iterator();
            java.util.Iterator recoveredValue304 = recoveredValue303;
            float recoveredValue305 = (float)(recoveredValue301);
            java.util.Iterator recoveredValue306 = (java.util.Iterator)(recoveredValue303);
            looprecoveredValue307: while (true) {
               boolean recoveredValue308 = ((java.util.Iterator)(recoveredValue306)).hasNext();
               if ((recoveredValue308 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprwin recoveredValue309 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprwin)(recoveredValue309)).spr_u2109__u00AC_();
                  com.spire.presentation.packages.sprdqn recoveredValue310 = ((com.spire.presentation.packages.sprksn)(this)).spr_u203C_;
                  com.spire.presentation.packages.spronn recoveredValue311 = ((com.spire.presentation.packages.sprdqn)(recoveredValue310)).spr_u2545__u2509_();
                  boolean recoveredValue312 = ((com.spire.presentation.packages.spronn)(recoveredValue311)).spr_u253D__u2508_();
                  if (!((recoveredValue312 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprwin recoveredValue313 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue313)).spr_u2109__u00AC_();
                     com.spire.presentation.packages.sprwin recoveredValue314 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue314)).spr_u222D__u00AE_();
                     return;
                  }
                  com.spire.presentation.packages.sprwin recoveredValue315 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  ((com.spire.presentation.packages.sprwin)(recoveredValue315)).spr_u322E__u20DE__u00AC_();
                  return;
               } else {
                  java.lang.Object recoveredValue316 = ((java.util.Iterator)(recoveredValue304)).next();
                  com.spire.presentation.packages.sprhkn recoveredValue317 = (com.spire.presentation.packages.sprhkn)((java.lang.Object)(recoveredValue316));
                  com.spire.presentation.packages.sprhkn recoveredValue318 = recoveredValue317;
                  int recoveredValue319 = ((com.spire.presentation.packages.sprasn)(this)).spr_u2026_;
                  double recoveredValue320 = (double)(recoveredValue319);
                  double recoveredValue321 = com.spire.presentation.packages.sprnmp.spr_u2534__u252B_((double)(recoveredValue320));
                  float recoveredValue322 = (float)(recoveredValue321);
                  com.spire.presentation.packages.sprphja recoveredValue323 = ((com.spire.presentation.packages.sprhkn)(recoveredValue318)).spr_u2517__u2508_();
                  float recoveredValue324 = ((com.spire.presentation.packages.sprphja)(recoveredValue323)).spr_u222B__u00AC_();
                  float recoveredValue325 = (recoveredValue322 - recoveredValue324);
                  float recoveredValue326 = (recoveredValue325 / 2.0F);
                  float recoveredValue327 = recoveredValue326;
                  com.spire.presentation.packages.sprwin recoveredValue328 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                  java.lang.String recoveredValue329 = "g";
                  ((com.spire.presentation.packages.sprwin)(recoveredValue328)).spr_u2541__u00A9_((java.lang.String)(recoveredValue329));
                  int recoveredValue330 = (recoveredValue327 > 0.0F ? 1 : recoveredValue327 == 0.0F ? 0 : -1);
                  if (recoveredValue330 > 0) {
                     com.spire.presentation.packages.sprwin recoveredValue331 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     java.lang.String recoveredValue332 = "transform";
                     java.lang.String recoveredValue333 = "\u001a~\u000fb\u001d`\u000fx\u000b$\u0015<\u0013 \u0015=\u0013%";
                     java.lang.String recoveredValue334 = com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(recoveredValue333));
                     java.lang.Object[] recoveredValue335 = new java.lang.Object[2];
                     java.lang.String recoveredValue336 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue327));
                     ((java.lang.Object[])(recoveredValue335))[0] = recoveredValue336;
                     java.lang.String recoveredValue337 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue305));
                     ((java.lang.Object[])(recoveredValue335))[1] = recoveredValue337;
                     java.lang.String recoveredValue338 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue334), (java.lang.Object[])(recoveredValue335));
                     ((com.spire.presentation.packages.sprwin)(recoveredValue331)).spr_u253B__u00A9_((java.lang.String)(recoveredValue332), (java.lang.String)(recoveredValue338));
                     ((com.spire.presentation.packages.sprhkn)(recoveredValue318)).spr_u233A__u2508_();
                     com.spire.presentation.packages.sprwin recoveredValue339 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                     ((com.spire.presentation.packages.sprwin)(recoveredValue339)).spr_u2109__u00AC_();
                     com.spire.presentation.packages.sprphja recoveredValue340 = ((com.spire.presentation.packages.sprhkn)(recoveredValue318)).spr_u2517__u2508_();
                     float recoveredValue341 = ((com.spire.presentation.packages.sprphja)(recoveredValue340)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue342 = (recoveredValue341 + 10.0F);
                     float recoveredValue343 = (recoveredValue305 + recoveredValue342);
                     float recoveredValue344 = recoveredValue343;
                     float recoveredValue345 = (float)(recoveredValue344);
                     java.util.Iterator recoveredValue346 = (java.util.Iterator)(recoveredValue304);
                     recoveredValue305 = recoveredValue345;
                     recoveredValue306 = recoveredValue346;
                     continue looprecoveredValue307;
                  } else {
                     int recoveredValue347 = (recoveredValue305 > 0.0F ? 1 : recoveredValue305 == 0.0F ? 0 : -1);
                     if (recoveredValue347 <= 0) {
                        ((com.spire.presentation.packages.sprhkn)(recoveredValue318)).spr_u233A__u2508_();
                        com.spire.presentation.packages.sprwin recoveredValue348 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprwin)(recoveredValue348)).spr_u2109__u00AC_();
                        com.spire.presentation.packages.sprphja recoveredValue349 = ((com.spire.presentation.packages.sprhkn)(recoveredValue318)).spr_u2517__u2508_();
                        float recoveredValue350 = ((com.spire.presentation.packages.sprphja)(recoveredValue349)).spr_u2525__uFEFF__u2014_();
                        float recoveredValue351 = (recoveredValue350 + 10.0F);
                        float recoveredValue352 = (recoveredValue305 + recoveredValue351);
                        float recoveredValue353 = recoveredValue352;
                        float recoveredValue354 = (float)(recoveredValue353);
                        java.util.Iterator recoveredValue355 = (java.util.Iterator)(recoveredValue304);
                        recoveredValue305 = recoveredValue354;
                        recoveredValue306 = recoveredValue355;
                        continue looprecoveredValue307;
                     } else {
                        com.spire.presentation.packages.sprwin recoveredValue356 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        java.lang.String recoveredValue357 = "transform";
                        java.lang.String recoveredValue358 = "\u001a~\u000fb\u001d`\u000fx\u000b$\u0015<\u0013 \u0015=\u0013%";
                        java.lang.String recoveredValue359 = com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(recoveredValue358));
                        java.lang.Object[] recoveredValue360 = new java.lang.Object[2];
                        java.lang.String recoveredValue361 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue327));
                        ((java.lang.Object[])(recoveredValue360))[0] = recoveredValue361;
                        java.lang.String recoveredValue362 = com.spire.presentation.packages.sprebp.spr_u2501__u2529_((float)(recoveredValue305));
                        ((java.lang.Object[])(recoveredValue360))[1] = recoveredValue362;
                        java.lang.String recoveredValue363 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue359), (java.lang.Object[])(recoveredValue360));
                        ((com.spire.presentation.packages.sprwin)(recoveredValue356)).spr_u253B__u00A9_((java.lang.String)(recoveredValue357), (java.lang.String)(recoveredValue363));
                        ((com.spire.presentation.packages.sprhkn)(recoveredValue318)).spr_u233A__u2508_();
                        com.spire.presentation.packages.sprwin recoveredValue364 = ((com.spire.presentation.packages.sprksn)(this)).spr_u258E__u2507_();
                        ((com.spire.presentation.packages.sprwin)(recoveredValue364)).spr_u2109__u00AC_();
                        com.spire.presentation.packages.sprphja recoveredValue365 = ((com.spire.presentation.packages.sprhkn)(recoveredValue318)).spr_u2517__u2508_();
                        float recoveredValue366 = ((com.spire.presentation.packages.sprphja)(recoveredValue365)).spr_u2525__uFEFF__u2014_();
                        float recoveredValue367 = (recoveredValue366 + 10.0F);
                        float recoveredValue368 = (recoveredValue305 + recoveredValue367);
                        float recoveredValue369 = recoveredValue368;
                        float recoveredValue370 = (float)(recoveredValue369);
                        java.util.Iterator recoveredValue371 = (java.util.Iterator)(recoveredValue304);
                        recoveredValue305 = recoveredValue370;
                        recoveredValue306 = recoveredValue371;
                        continue looprecoveredValue307;
                     }
                  }
               }
            }
         }
      }
   }
}
