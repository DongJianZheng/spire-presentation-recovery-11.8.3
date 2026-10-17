package com.spire.presentation.packages;

import java.io.InputStream;

public class sprutg extends sprcxg {
   public sprjem spr_u2031_;

   public int spr_u2502__u232C_(com.spire.presentation.packages.sprxug arg0) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprjem recoveredValue0 = ((com.spire.presentation.packages.sprutg)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprjem)(recoveredValue0)).spr_u201D_();
      if (recoveredValue1 != 4) {
         com.spire.presentation.packages.sprjem recoveredValue2 = ((com.spire.presentation.packages.sprutg)(this)).spr_u2031_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprjem)(recoveredValue2)).spr_u201D_();
         if (recoveredValue3 != 5) {
            com.spire.presentation.packages.sprxam recoveredValue4 = ((com.spire.presentation.packages.sprkah)(this)).spr_u2031_;
            com.spire.presentation.packages.sproam recoveredValue5 = (com.spire.presentation.packages.sproam)(recoveredValue4);
            int recoveredValue6 = ((com.spire.presentation.packages.sproam)(recoveredValue5)).spr_u2018__u2500_();
            return (int)(recoveredValue6);
         } else {
            com.spire.presentation.packages.sprjem recoveredValue7 = ((com.spire.presentation.packages.sprutg)(this)).spr_u2031_;
            int recoveredValue8 = ((com.spire.presentation.packages.sprjem)(recoveredValue7)).spr_u2502__u2500_();
            return (int)(recoveredValue8);
         }
      } else {
         com.spire.presentation.packages.sprjem recoveredValue9 = ((com.spire.presentation.packages.sprutg)(this)).spr_u2031_;
         int recoveredValue10 = ((com.spire.presentation.packages.sprjem)(recoveredValue9)).spr_u2502__u2500_();
         com.spire.presentation.packages.sprjem recoveredValue11 = ((com.spire.presentation.packages.sprutg)(this)).spr_u2031_;
         com.spire.presentation.packages.sprpik recoveredValue12 = ((com.spire.presentation.packages.sprjem)(recoveredValue11)).spr_u3181__u2326_();
         byte[] recoveredValue13 = ((com.spire.presentation.packages.sprxug)(arg0)).spr_u201D__u232B_((int)(recoveredValue10), (com.spire.presentation.packages.sprpik)(recoveredValue12));
         byte[] recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprjem recoveredValue15 = ((com.spire.presentation.packages.sprutg)(this)).spr_u2031_;
         int recoveredValue16 = ((com.spire.presentation.packages.sprjem)(recoveredValue15)).spr_u2502__u2500_();
         com.spire.presentation.packages.sprjem recoveredValue17 = ((com.spire.presentation.packages.sprutg)(this)).spr_u2031_;
         byte[] recoveredValue18 = ((com.spire.presentation.packages.sprjem)(recoveredValue17)).spr_u25A6__u2476_();
         byte[] recoveredValue19 = ((com.spire.presentation.packages.sprxug)(arg0)).spr_u2022__u232B_((int)(recoveredValue16), (byte[])(recoveredValue14), (byte[])(recoveredValue18));
         byte recoveredValue20 = recoveredValue19[0];
         return (int)(recoveredValue20);
      }
   }

   /** @deprecated */
   public InputStream spr_u246B__u232C_/* $VF was: spr⑫⌬ */(sprie sprie) throws sprtqg {
      try {
         spraxg spraxg = sprie.spr_u2516__u2013_/* $VF was: spr┖– */();
         this.spr_u201D_ = this.spr_u2153__u232B_/* $VF was: spr⅓⌫ */(sprie, spraxg);
         return this.spr_u201D_;
      } catch (sprtqg sprtqg) {
         throw sprtqg;
      } catch (Exception exception) {
         throw new sprtqg(sprwlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\fl\u0011\u007f\u0000f\u001baTl\u0006j\u0015{\u001da\u0013/\u0017f\u0004g\u0011}"), exception);
      }
   }

   @Override
   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_.spr_u201D_/* $VF was: spr” */();
   }

   public sprutg(sprjem sprjem, sprxam sprxam) {
      super(sprxam);
      this.spr_u2031_ = sprjem;
      spr_u2591__u232C_/* $VF was: spr░⌬ */(sprjem, sprxam);
   }

   public spraxg spr_u2591__u232B_/* $VF was: spr░⌫ */(sprxug sprxug) throws sprtqg {
      byte[] abyte = sprxug.spr_u201D__u232B_/* $VF was: spr”⌫ */(this.spr_u2031_.spr_u2502__u2500_/* $VF was: spr│─ */(), this.spr_u2031_.spr_u3181__u2326_/* $VF was: sprㆁ⌦ */());
      int i;
      if ((i = this.spr_u201D_/* $VF was: spr” */()) == 4) {
         byte[] abyte3;
         int k = (abyte3 = sprxug.spr_u2022__u232B_/* $VF was: spr•⌫ */(this.spr_u2031_.spr_u2502__u2500_/* $VF was: spr│─ */(), abyte, this.spr_u2031_.spr_u25A6__u2476_/* $VF was: spr▦⑶ */()))[0] & 255;
         byte[] abyte2 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte3, 1, abyte3.length);
         return new spraxg(k, abyte2);
      }

      if (i != 5 && i != 6) {
         throw new sprwhm(new StringBuilder().insert(0, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019*?1<4#68!(d<%//)0l2)6?-#*vd")).append(i).toString());
      }

      int j = this.spr_u2502__u232C_/* $VF was: spr│⌬ */(sprxug);
      byte[] abyte1 = sprxug.spr_u2525__u232B_/* $VF was: spr┥⌫ */(this.spr_u2031_, abyte);
      return new spraxg(j, abyte1);
   }

   public InputStream spr_u2519__u232C_/* $VF was: spr┙⌬ */(sprxug sprxug) throws sprtqg {
      try {
         spraxg spraxg = this.spr_u2591__u232B_/* $VF was: spr░⌫ */(sprxug);
         this.spr_u201D_ = this.spr_u2153__u232B_/* $VF was: spr⅓⌫ */(sprxug, spraxg);
         return this.spr_u201D_;
      } catch (sprtqg sprtqg) {
         throw sprtqg;
      } catch (Exception exception) {
         throw new sprtqg(sprwlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\fl\u0011\u007f\u0000f\u001baTl\u0006j\u0015{\u001da\u0013/\u0017f\u0004g\u0011}"), exception);
      }
   }

   @Override
   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u2031_.spr_u2502__u2500_/* $VF was: spr│─ */();
   }

   private static void spr_u2591__u232C_(com.spire.presentation.packages.sprjem arg0, com.spire.presentation.packages.sprxam arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
      switch (recoveredValue0) {
         case 4: {
         com.spire.presentation.packages.sprxam recoveredValue1 = (com.spire.presentation.packages.sprxam)(arg1);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprxam recoveredValue3 = (com.spire.presentation.packages.sprxam)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               boolean recoveredValue4 = ((java.lang.Object)(recoveredValue1) instanceof com.spire.presentation.packages.sprwdm);
               if (!((recoveredValue4 ? 1 : 0) == 0)) {
                  return;
               }
               boolean recoveredValue5 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sproam);
               if (!((recoveredValue5 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sproam recoveredValue6 = (com.spire.presentation.packages.sproam)((java.lang.Object)(arg1));
                  com.spire.presentation.packages.sproam recoveredValue7 = recoveredValue6;
                  int recoveredValue8 = ((com.spire.presentation.packages.sproam)(recoveredValue6)).spr_u201D_();
                  if (!(recoveredValue8 != 1)) {
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlp.spr_u2156__u201C_((java.lang.String)(("\"j\u0006|\u001d`\u001a/@/'D1\\?/\u0017n\u001aa\u001b{T\u007f\u0006j\u0017j\u0010jT\\1F$KT`\u0012/\u0002j\u0006|\u001d`\u001a/"))))))))).append((int)((((com.spire.presentation.packages.sproam)(recoveredValue7)).spr_u201D_())))))).toString())));
                  throw recoveredValue18;
               }
               boolean recoveredValue19 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprwdm);
               if ((recoveredValue19 ? 1 : 0) == 0) {
                  boolean recoveredValue20 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sproam);
                  if ((recoveredValue20 ? 1 : 0) == 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sproam recoveredValue21 = (com.spire.presentation.packages.sproam)((java.lang.Object)(arg1));
                     com.spire.presentation.packages.sproam recoveredValue22 = recoveredValue21;
                     int recoveredValue23 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                     if (recoveredValue23 != 4) {
                        int recoveredValue24 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                        if (recoveredValue24 != 6) {
                           return;
                        } else {
                           int recoveredValue25 = ((com.spire.presentation.packages.sproam)(recoveredValue22)).spr_u201D_();
                           if (!(recoveredValue25 != 1)) {
                              java.lang.IllegalArgumentException recoveredValue29 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                              throw recoveredValue29;
                           }
                           return;
                        }
                     } else {
                        int recoveredValue30 = ((com.spire.presentation.packages.sproam)(recoveredValue22)).spr_u201D_();
                        if (!(recoveredValue30 == 1)) {
                           java.lang.IllegalArgumentException recoveredValue34 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwlp.spr_u2156__u201C_((java.lang.String)(("Y\u0011}\u0007f\u001baT;T\\?J'DTl\u0015aT`\u001ac\r/\u0004}\u0011l\u0011k\u0011/\u0002j\u0006|\u001d`\u001a/E/'J=_0!"))))));
                           throw recoveredValue34;
                        }
                        int recoveredValue35 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                        if (recoveredValue35 != 6) {
                           return;
                        } else {
                           int recoveredValue36 = ((com.spire.presentation.packages.sproam)(recoveredValue22)).spr_u201D_();
                           if (!(recoveredValue36 != 1)) {
                              java.lang.IllegalArgumentException recoveredValue40 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                              throw recoveredValue40;
                           }
                           return;
                        }
                     }
                  }
               } else {
                  int recoveredValue41 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (!(recoveredValue41 == 4)) {
                     java.lang.IllegalArgumentException recoveredValue45 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u0012)6?-#*l+*d\u001f\u000f\t\u0017\u0007d<%//)0l4>!/!(-\"#l%l\u0017\t\u0000l4-''!8d/%\"d#* =l&)dxj"))))));
                     throw recoveredValue45;
                  }
                  boolean recoveredValue46 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sproam);
                  if ((recoveredValue46 ? 1 : 0) == 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sproam recoveredValue47 = (com.spire.presentation.packages.sproam)((java.lang.Object)(arg1));
                     com.spire.presentation.packages.sproam recoveredValue48 = recoveredValue47;
                     int recoveredValue49 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                     if (recoveredValue49 != 4) {
                        int recoveredValue50 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                        if (recoveredValue50 != 6) {
                           return;
                        } else {
                           int recoveredValue51 = ((com.spire.presentation.packages.sproam)(recoveredValue48)).spr_u201D_();
                           if (!(recoveredValue51 != 1)) {
                              java.lang.IllegalArgumentException recoveredValue55 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                              throw recoveredValue55;
                           }
                           return;
                        }
                     } else {
                        int recoveredValue56 = ((com.spire.presentation.packages.sproam)(recoveredValue48)).spr_u201D_();
                        if (!(recoveredValue56 == 1)) {
                           java.lang.IllegalArgumentException recoveredValue60 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwlp.spr_u2156__u201C_((java.lang.String)(("Y\u0011}\u0007f\u001baT;T\\?J'DTl\u0015aT`\u001ac\r/\u0004}\u0011l\u0011k\u0011/\u0002j\u0006|\u001d`\u001a/E/'J=_0!"))))));
                           throw recoveredValue60;
                        }
                        int recoveredValue61 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                        if (recoveredValue61 != 6) {
                           return;
                        } else {
                           int recoveredValue62 = ((com.spire.presentation.packages.sproam)(recoveredValue48)).spr_u201D_();
                           if (!(recoveredValue62 != 1)) {
                              java.lang.IllegalArgumentException recoveredValue66 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                              throw recoveredValue66;
                           }
                           return;
                        }
                     }
                  }
               }
            }
         }
         }
         case 5: {
         boolean recoveredValue67 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprwdm);
         if ((recoveredValue67 ? 1 : 0) == 0) {
            boolean recoveredValue68 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sproam);
            if ((recoveredValue68 ? 1 : 0) == 0) {
               return;
            } else {
               com.spire.presentation.packages.sproam recoveredValue69 = (com.spire.presentation.packages.sproam)((java.lang.Object)(arg1));
               com.spire.presentation.packages.sproam recoveredValue70 = recoveredValue69;
               int recoveredValue71 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
               if (recoveredValue71 != 4) {
                  int recoveredValue72 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue72 != 6) {
                     return;
                  } else {
                     int recoveredValue73 = ((com.spire.presentation.packages.sproam)(recoveredValue70)).spr_u201D_();
                     if (!(recoveredValue73 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue77 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue77;
                     }
                     return;
                  }
               } else {
                  int recoveredValue78 = ((com.spire.presentation.packages.sproam)(recoveredValue70)).spr_u201D_();
                  if (!(recoveredValue78 == 1)) {
                     java.lang.IllegalArgumentException recoveredValue82 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwlp.spr_u2156__u201C_((java.lang.String)(("Y\u0011}\u0007f\u001baT;T\\?J'DTl\u0015aT`\u001ac\r/\u0004}\u0011l\u0011k\u0011/\u0002j\u0006|\u001d`\u001a/E/'J=_0!"))))));
                     throw recoveredValue82;
                  }
                  int recoveredValue83 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue83 != 6) {
                     return;
                  } else {
                     int recoveredValue84 = ((com.spire.presentation.packages.sproam)(recoveredValue70)).spr_u201D_();
                     if (!(recoveredValue84 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue88 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue88;
                     }
                     return;
                  }
               }
            }
         } else {
            int recoveredValue89 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
            if (!(recoveredValue89 == 4)) {
               java.lang.IllegalArgumentException recoveredValue93 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u0012)6?-#*l+*d\u001f\u000f\t\u0017\u0007d<%//)0l4>!/!(-\"#l%l\u0017\t\u0000l4-''!8d/%\"d#* =l&)dxj"))))));
               throw recoveredValue93;
            }
            boolean recoveredValue94 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sproam);
            if ((recoveredValue94 ? 1 : 0) == 0) {
               return;
            } else {
               com.spire.presentation.packages.sproam recoveredValue95 = (com.spire.presentation.packages.sproam)((java.lang.Object)(arg1));
               com.spire.presentation.packages.sproam recoveredValue96 = recoveredValue95;
               int recoveredValue97 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
               if (recoveredValue97 != 4) {
                  int recoveredValue98 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue98 != 6) {
                     return;
                  } else {
                     int recoveredValue99 = ((com.spire.presentation.packages.sproam)(recoveredValue96)).spr_u201D_();
                     if (!(recoveredValue99 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue103 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue103;
                     }
                     return;
                  }
               } else {
                  int recoveredValue104 = ((com.spire.presentation.packages.sproam)(recoveredValue96)).spr_u201D_();
                  if (!(recoveredValue104 == 1)) {
                     java.lang.IllegalArgumentException recoveredValue108 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwlp.spr_u2156__u201C_((java.lang.String)(("Y\u0011}\u0007f\u001baT;T\\?J'DTl\u0015aT`\u001ac\r/\u0004}\u0011l\u0011k\u0011/\u0002j\u0006|\u001d`\u001a/E/'J=_0!"))))));
                     throw recoveredValue108;
                  }
                  int recoveredValue109 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue109 != 6) {
                     return;
                  } else {
                     int recoveredValue110 = ((com.spire.presentation.packages.sproam)(recoveredValue96)).spr_u201D_();
                     if (!(recoveredValue110 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue114 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue114;
                     }
                     return;
                  }
               }
            }
         }
         }
         case 6: {
         boolean recoveredValue115 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sproam);
         if (!((recoveredValue115 ? 1 : 0) != 0)) {
            java.lang.IllegalArgumentException recoveredValue119 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d\u0001\u0011\u001f\u0010l&)d*+ (#3) l+\"(5d.=l\u0017\t\r\u001c\u0000l2)6?-#*lv"))))));
            throw recoveredValue119;
         }
         com.spire.presentation.packages.sproam recoveredValue120 = (com.spire.presentation.packages.sproam)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sproam recoveredValue121 = recoveredValue120;
         int recoveredValue122 = ((com.spire.presentation.packages.sproam)(recoveredValue120)).spr_u201D_();
         if (!(recoveredValue122 == 2)) {
            java.lang.IllegalArgumentException recoveredValue126 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwlp.spr_u2156__u201C_((java.lang.String)(("\"j\u0006|\u001d`\u001a/B/'D1\\?/9Z'[Tm\u0011/\u0012`\u0018c\u001bx\u0011kT`\u001ac\r/\u0016vT\\1F$KTy\u0011}\u0007f\u001baT="))))));
            throw recoveredValue126;
         }
         boolean recoveredValue127 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprwdm);
         if ((recoveredValue127 ? 1 : 0) == 0) {
            boolean recoveredValue128 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sproam);
            if ((recoveredValue128 ? 1 : 0) == 0) {
               return;
            } else {
               com.spire.presentation.packages.sproam recoveredValue129 = (com.spire.presentation.packages.sproam)((java.lang.Object)(arg1));
               com.spire.presentation.packages.sproam recoveredValue130 = recoveredValue129;
               int recoveredValue131 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
               if (recoveredValue131 != 4) {
                  int recoveredValue132 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue132 != 6) {
                     return;
                  } else {
                     int recoveredValue133 = ((com.spire.presentation.packages.sproam)(recoveredValue130)).spr_u201D_();
                     if (!(recoveredValue133 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue137 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue137;
                     }
                     return;
                  }
               } else {
                  int recoveredValue138 = ((com.spire.presentation.packages.sproam)(recoveredValue130)).spr_u201D_();
                  if (!(recoveredValue138 == 1)) {
                     java.lang.IllegalArgumentException recoveredValue142 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwlp.spr_u2156__u201C_((java.lang.String)(("Y\u0011}\u0007f\u001baT;T\\?J'DTl\u0015aT`\u001ac\r/\u0004}\u0011l\u0011k\u0011/\u0002j\u0006|\u001d`\u001a/E/'J=_0!"))))));
                     throw recoveredValue142;
                  }
                  int recoveredValue143 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue143 != 6) {
                     return;
                  } else {
                     int recoveredValue144 = ((com.spire.presentation.packages.sproam)(recoveredValue130)).spr_u201D_();
                     if (!(recoveredValue144 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue148 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue148;
                     }
                     return;
                  }
               }
            }
         } else {
            int recoveredValue149 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
            if (!(recoveredValue149 == 4)) {
               java.lang.IllegalArgumentException recoveredValue153 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u0012)6?-#*l+*d\u001f\u000f\t\u0017\u0007d<%//)0l4>!/!(-\"#l%l\u0017\t\u0000l4-''!8d/%\"d#* =l&)dxj"))))));
               throw recoveredValue153;
            }
            boolean recoveredValue154 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sproam);
            if ((recoveredValue154 ? 1 : 0) == 0) {
               return;
            } else {
               com.spire.presentation.packages.sproam recoveredValue155 = (com.spire.presentation.packages.sproam)((java.lang.Object)(arg1));
               com.spire.presentation.packages.sproam recoveredValue156 = recoveredValue155;
               int recoveredValue157 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
               if (recoveredValue157 != 4) {
                  int recoveredValue158 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue158 != 6) {
                     return;
                  } else {
                     int recoveredValue159 = ((com.spire.presentation.packages.sproam)(recoveredValue156)).spr_u201D_();
                     if (!(recoveredValue159 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue163 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue163;
                     }
                     return;
                  }
               } else {
                  int recoveredValue164 = ((com.spire.presentation.packages.sproam)(recoveredValue156)).spr_u201D_();
                  if (!(recoveredValue164 == 1)) {
                     java.lang.IllegalArgumentException recoveredValue168 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwlp.spr_u2156__u201C_((java.lang.String)(("Y\u0011}\u0007f\u001baT;T\\?J'DTl\u0015aT`\u001ac\r/\u0004}\u0011l\u0011k\u0011/\u0002j\u0006|\u001d`\u001a/E/'J=_0!"))))));
                     throw recoveredValue168;
                  }
                  int recoveredValue169 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue169 != 6) {
                     return;
                  } else {
                     int recoveredValue170 = ((com.spire.presentation.packages.sproam)(recoveredValue156)).spr_u201D_();
                     if (!(recoveredValue170 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue174 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue174;
                     }
                     return;
                  }
               }
            }
         }
         }
         default: {
         boolean recoveredValue175 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprwdm);
         if ((recoveredValue175 ? 1 : 0) == 0) {
            boolean recoveredValue176 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sproam);
            if ((recoveredValue176 ? 1 : 0) == 0) {
               return;
            } else {
               com.spire.presentation.packages.sproam recoveredValue177 = (com.spire.presentation.packages.sproam)((java.lang.Object)(arg1));
               com.spire.presentation.packages.sproam recoveredValue178 = recoveredValue177;
               int recoveredValue179 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
               if (recoveredValue179 != 4) {
                  int recoveredValue180 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue180 != 6) {
                     return;
                  } else {
                     int recoveredValue181 = ((com.spire.presentation.packages.sproam)(recoveredValue178)).spr_u201D_();
                     if (!(recoveredValue181 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue185 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue185;
                     }
                     return;
                  }
               } else {
                  int recoveredValue186 = ((com.spire.presentation.packages.sproam)(recoveredValue178)).spr_u201D_();
                  if (!(recoveredValue186 == 1)) {
                     java.lang.IllegalArgumentException recoveredValue190 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwlp.spr_u2156__u201C_((java.lang.String)(("Y\u0011}\u0007f\u001baT;T\\?J'DTl\u0015aT`\u001ac\r/\u0004}\u0011l\u0011k\u0011/\u0002j\u0006|\u001d`\u001a/E/'J=_0!"))))));
                     throw recoveredValue190;
                  }
                  int recoveredValue191 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue191 != 6) {
                     return;
                  } else {
                     int recoveredValue192 = ((com.spire.presentation.packages.sproam)(recoveredValue178)).spr_u201D_();
                     if (!(recoveredValue192 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue196 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue196;
                     }
                     return;
                  }
               }
            }
         } else {
            int recoveredValue197 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
            if (!(recoveredValue197 == 4)) {
               java.lang.IllegalArgumentException recoveredValue201 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u0012)6?-#*l+*d\u001f\u000f\t\u0017\u0007d<%//)0l4>!/!(-\"#l%l\u0017\t\u0000l4-''!8d/%\"d#* =l&)dxj"))))));
               throw recoveredValue201;
            }
            boolean recoveredValue202 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sproam);
            if ((recoveredValue202 ? 1 : 0) == 0) {
               return;
            } else {
               com.spire.presentation.packages.sproam recoveredValue203 = (com.spire.presentation.packages.sproam)((java.lang.Object)(arg1));
               com.spire.presentation.packages.sproam recoveredValue204 = recoveredValue203;
               int recoveredValue205 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
               if (recoveredValue205 != 4) {
                  int recoveredValue206 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue206 != 6) {
                     return;
                  } else {
                     int recoveredValue207 = ((com.spire.presentation.packages.sproam)(recoveredValue204)).spr_u201D_();
                     if (!(recoveredValue207 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue211 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue211;
                     }
                     return;
                  }
               } else {
                  int recoveredValue212 = ((com.spire.presentation.packages.sproam)(recoveredValue204)).spr_u201D_();
                  if (!(recoveredValue212 == 1)) {
                     java.lang.IllegalArgumentException recoveredValue216 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwlp.spr_u2156__u201C_((java.lang.String)(("Y\u0011}\u0007f\u001baT;T\\?J'DTl\u0015aT`\u001ac\r/\u0004}\u0011l\u0011k\u0011/\u0002j\u0006|\u001d`\u001a/E/'J=_0!"))))));
                     throw recoveredValue216;
                  }
                  int recoveredValue217 = ((com.spire.presentation.packages.sprjem)(arg0)).spr_u201D_();
                  if (recoveredValue217 != 6) {
                     return;
                  } else {
                     int recoveredValue218 = ((com.spire.presentation.packages.sproam)(recoveredValue204)).spr_u201D_();
                     if (!(recoveredValue218 != 1)) {
                        java.lang.IllegalArgumentException recoveredValue222 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u001a!>7%+\"dzd\u001f\u000f\t\u0017\u0007d<%//)0l\t\u0019\u0017\u0018d\u0002\u000b\u0018d<6)') )d-d\u001aul\u0017\t\r\u001c\u0000l4-''!8j"))))));
                        throw recoveredValue222;
                     }
                     return;
                  }
               }
            }
         }
         }
      }
   }
}
