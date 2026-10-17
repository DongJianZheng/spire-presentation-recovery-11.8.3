package com.spire.presentation.packages;

@sprtea
public class sprvco {
   private boolean spr_u2021_;
   private sprqgp spr_u2022_;
   private boolean spr_u00AE_;
   private sprgdo spr_u00A9_;
   private sprcrn spr_u2019_;
   private static final int spr_u00B6_ = 0;
   private static final int spr_u201C_ = 10000;
   private int spr_u2018_;
   private sprttn spr_u2020_;
   private static final int spr_u2026_ = 1;
   private static final int spr_u203C_ = 2;
   private boolean spr_u201D_;
   private static final float spr_u2031_ = 0.5F;

   public void spr_u2326__u250D_/* $VF was: spr⌦┍ */() {
      if (this.spr_u00AE_) {
         this.spr_u232D__u2510_/* $VF was: spr⌭┐ */();
         this.spr_u2019_.spr_u2507__u250B_/* $VF was: spr┇┋ */(sprdxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u001d"));
         this.spr_u00AE_ = false;
      }
   }

   public sprvco(sprgdo sprgdo, sprcrn sprcrn, sprttn sprttn) {
      this.spr_u00A9_ = sprgdo;
      this.spr_u2019_ = sprcrn;
      this.spr_u2020_ = sprttn;
   }

   public void spr_u251B__u2510_/* $VF was: spr┛┐ */() {
      if (!this.spr_u00AE_) {
         this.spr_u2019_.spr_u2507__u250B_/* $VF was: spr┇┋ */(sprxhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r&"));
         this.spr_u00AE_ = true;
         this.spr_u2022_ = new sprqgp();
      }
   }

   public void spr_u2533__u2507_/* $VF was: spr┳┇ */(sprthn sprthn) {
      this.spr_u251B__u2510_/* $VF was: spr┛┐ */();
      sprewn sprewn = sprthn.spr_u252B__u250B_/* $VF was: spr┫┋ */() != null
         ? this.spr_u2020_.spr_u215E__u250D_/* $VF was: spr⅞┍ */(sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */())
         : this.spr_u2020_.spr_u2023__u2511_/* $VF was: spr‣┑ */(sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), sprthn.spr_u2523__u00AC_/* $VF was: spr┣¬ */());
      this.spr_u2541__u2510_/* $VF was: spr╁┐ */(sprewn, sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u00AC__u2519_/* $VF was: spr¬┙ */());
      this.spr_u215B__u2510_/* $VF was: spr⅛┐ */(sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), sprthn.spr_u2505__u2509_/* $VF was: spr┅┉ */());
      this.spr_u252A__u2510_/* $VF was: spr┪┐ */(sprthn);
      this.spr_u21C7__u250D_/* $VF was: spr⇇┍ */(sprthn, sprewn);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      byte b0 = 5;
      int j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }




   // Restored from original CFR bodies after descriptor confirmation.
private /* synthetic */ void spr_u21C7__u250D_(sprthn arg0, sprewn arg1) {
        sprpon[] sprponArray = arg0.spr_u252B__u250B_();
        if (sprponArray == null) {
            sprthn sprthn2;
            int n = 0;
            sprvjn sprvjn2 = arg0.spr_u2446__u2509_();
            if (sprvjn2 instanceof sprthn && sprznp.spr_u2589__u252A_((String)(sprthn2 = (sprthn)spresca.spr_u2527__u2158_((Object)sprvjn2, sprthn.class)).spr_u2523__u00AC_())) {
                n = sprthn2.spr_u2523__u00AC_().charAt(sprthn2.spr_u2523__u00AC_().length() - 1);
            }
            sprponArray = arg0.spr_u250B__u00AC_().spr_u253B__u2527_(arg0.spr_u2523__u00AC_(), arg0.spr_u00AE__u2509_(), n);
        }
        this.spr_u2159__u250C_(sprponArray, arg0, arg1);
    }

private /* synthetic */ void spr_u252A__u2510_(sprthn arg0) {
        sprvco sprvco2;
        boolean bl;
        boolean bl2 = !arg0.spr_u224C__u00B6_().spr_u250A__u2013_();
        boolean bl3 = bl = !arg0.spr_u2507__u00AC_().spr_u250A__u2013_() || arg0.spr_u250B__u00AC_().spr_u222E__u2510_();
        if (!bl) {
            sprvco sprvco3 = this;
            sprvco3.spr_u257F__u2510_(0);
            sprwbp sprwbp2 = (sprvco3.spr_u00A9_.spr_u232E__u250D_() || this.spr_u00A9_.spr_u322D__u20DF__u2510_()) && arg0.spr_u224C__u00B6_().spr_u250A__u2013_() ? sprwbp.spr_u251D_ : arg0.spr_u224C__u00B6_();
            this.spr_u2508__u2510_(sprwbp2, false);
            return;
        }
        float f = 0.5f;
        sprthn sprthn2 = arg0;
        sprwbp sprwbp3 = sprthn2.spr_u2507__u00AC_();
        if (sprthn2.spr_u250B__u00AC_().spr_u222E__u2510_()) {
            sprthn sprthn3 = arg0;
            f = sprthn3.spr_u250B__u00AC_().spr_u00AC__u2519_() / 30.0f;
            sprthn sprthn4 = arg0;
            sprwbp3 = !sprthn3.spr_u224C__u00B6_().spr_u250A__u2013_() ? sprthn4.spr_u224C__u00B6_() : sprthn4.spr_u2507__u00AC_();
        }
        sprvco sprvco4 = this;
        if (bl2) {
            sprvco4.spr_u257F__u2510_(2);
            sprvco sprvco5 = this;
            sprvco2 = sprvco5;
            sprvco5.spr_u2508__u2510_(arg0.spr_u224C__u00B6_(), false);
        } else {
            sprvco4.spr_u257F__u2510_(1);
            sprvco2 = this;
        }
        sprvco2.spr_u203B__u250D_(f);
        this.spr_u2508__u2510_(sprwbp3, true);
    }

private /* synthetic */ void spr_u2541__u2510_(sprewn arg0, float arg1) {
        if (this.spr_u00A9_.spr_u253B__u250D_().spr_u2542__u250B_(arg0, arg1)) {
            return;
        }
        sprvco sprvco2 = this;
        sprvco2.spr_u232D__u2510_();
        sprvco2.spr_u00A9_.spr_u253B__u250D_().spr_u2546__u250B_(arg0, arg1, this.spr_u2019_);
    }

private /* synthetic */ void spr_u232D__u2510_() {
        if (!this.spr_u2021_) {
            return;
        }
        sprvco sprvco2 = this;
        sprvco2.spr_u222C__u250D_();
        sprvco2.spr_u2019_.spr_u2507__u250B_(sprdxn.spr_u2156__u201C_((String)"}it\u0003"));
        sprvco2.spr_u2021_ = false;
        this.spr_u2018_ = 0;
    }

private /* synthetic */ void spr_u215B__u2510_(sprhhp arg0, sprsuja arg1) {
        sprqgp sprqgp2 = sprvco.spr_u254B__u2510_(arg0, arg1);
        if (sprvco.spr_u2501__u250D_(sprqgp2, this.spr_u2022_)) {
            return;
        }
        if (!sprvco.spr_u201D__u250D_(sprqgp2, this.spr_u2022_)) {
            this.spr_u2593__u2510_(sprqgp2);
            return;
        }
        if (!sprvco.spr_u232C__u250D_(sprqgp2.spr_u2505__u2527_(), this.spr_u2022_.spr_u2505__u2527_())) {
            this.spr_u2593__u2510_(sprqgp2);
        }
        if ((float)sprrgga.spr_u2538__u224B_((int)sprvco.spr_u203B__u2510_(sprqgp2.spr_u251F__u2520_() - this.spr_u2022_.spr_u251F__u2520_(), arg0.spr_u00AC__u2519_())) > 30000.0f) {
            this.spr_u2593__u2510_(sprqgp2);
        }
    }


   // Additional private helpers restored from CFR; descriptors verified against original javap.



   // Private methods restored from CFR after original descriptor verification.
    private /* synthetic */ void spr_u2158__u2510_() {
        if (this.spr_u201D_) {
            return;
        }
        this.spr_u00A9_.spr_u253B__u250D_().spr_u252F__u250B_().spr_u224B__u2018_().spr_u2122__u00AE_().spr_u2328__u2510_(this.spr_u2019_.spr_u258E__u2507_());
        this.spr_u201D_ = true;
    }


    private /* synthetic */ void spr_u2540__u2510_(int arg0, float arg1) {
        float f = (float)arg0 / 1000.0f * arg1;
        this.spr_u2022_.spr_u2551__u2527_(new sprqgp(1.0f, 0.0f, 0.0f, 1.0f, f, 0.0f));
    }

    private /* synthetic */ void spr_u2505__u2510_() {
        if (this.spr_u2021_) {
            return;
        }
        this.spr_u2019_.spr_u251D__u250B_("[");
        this.spr_u2021_ = true;
        this.spr_u2018_ = 0;
    }

    private /* synthetic */ void spr_u215F__u250C_() {
        sprvco sprvco2 = this;
        sprvco2.spr_u232D__u2510_();
        sprvco2.spr_u2019_.spr_u258E__u2507_().spr_u2507__u250B_(sprxhj.spr_u2156__u201C_((String)"7\u00021"));
    }

    private /* synthetic */ void spr_u251F__u2510_(String arg0) {
        sprvco sprvco2 = this;
        sprvco2.spr_u232D__u2510_();
        sprvco2.spr_u2019_.spr_u258E__u2507_().spr_u2507__u250B_(sprdxn.spr_u2156__u201C_((String)"fs9A'\u0000u\u001cfa*T<A%t,X="));
        sprvco2.spr_u2019_.spr_u258E__u2507_().spr_u2031__u250B_(arg0);
        sprvco2.spr_u2019_.spr_u258E__u2507_().spr_u2507__u250B_(sprxhj.spr_u2156__u201C_((String)"qLo0\u000b1"));
    }

    private /* synthetic */ void spr_u232D__u250D_(sprsuja arg0, sprhhp arg1) {
        if (!spryxp.spr_u2515__u2523_((float)arg0.spr_u3181_(), (float)this.spr_u2022_.spr_u2505__u2527_())) {
            this.spr_u2593__u2510_(sprvco.spr_u254B__u2510_(arg1, arg0));
            return;
        }
        int n = sprvco.spr_u203B__u2510_(arg0.spr_u2546__uFEFF__u2014_() - this.spr_u2022_.spr_u251F__u2520_(), arg1.spr_u00AC__u2519_());
        if (n == 0 && !this.spr_u00A9_.spr_u253E__u2508_().spr_u2158__u250C_()) {
            return;
        }
        if (!this.spr_u201D_) {
            this.spr_u2505__u2510_();
        }
        sprvco sprvco2 = this;
        sprvco2.spr_u222C__u250D_();
        int n2 = n;
        sprvco2.spr_u2019_.spr_u258E__u2507_().spr_u2242__u250A_(-((float)n2));
        sprvco2.spr_u2540__u2510_(n2, arg1.spr_u00AC__u2519_());
    }

    private /* synthetic */ void spr_u257E__u2510_(sprthn arg0) {
    }


   // Remaining helpers restored from CFR after descriptor confirmation.
private /* synthetic */ void spr_u222C__u250D_() {
        if (!this.spr_u201D_) {
            return;
        }
        this.spr_u00A9_.spr_u253B__u250D_().spr_u252F__u250B_().spr_u224B__u2018_().spr_u2122__u00AE_().spr_u2447__u2510_(this.spr_u2019_.spr_u258E__u2507_());
        this.spr_u201D_ = false;
    }

private static /* synthetic */ boolean spr_u2501__u250D_(sprqgp arg0, sprqgp arg1) {
        return sprvco.spr_u201D__u250D_(arg0, arg1) && sprvco.spr_u232C__u250D_(arg0.spr_u251F__u2520_(), arg1.spr_u251F__u2520_()) && sprvco.spr_u232C__u250D_(arg0.spr_u2505__u2527_(), arg1.spr_u2505__u2527_());
    }




   // Helpers restored from CFR after matching original method descriptors.
    private /* synthetic */ void spr_u2159__u250C_(sprpon[] arg0, sprthn arg1, sprewn arg2) {
        int n;
        float f = 0.0f;
        sprpon[] sprponArray = arg0;
        int n2 = arg0.length;
        int n3 = n = 0;
        while (n3 < n2) {
            int n4;
            boolean bl;
            sprpon sprpon2 = sprponArray[n];
            boolean bl2 = bl = sprpon2.spr_u2158__u2507_().length != 1 || sprpon2.spr_u2440__u2506_().length != 1;
            if (bl) {
                this.spr_u251F__u2510_(sprpon2.spr_u2327_());
            }
            sprqjn[] sprqjnArray = sprpon2.spr_u2440__u2506_();
            int n5 = sprqjnArray.length;
            int n6 = n4 = 0;
            while (n6 < n5) {
                sprqjn sprqjn2 = sprqjnArray[n4];
                sprsuja sprsuja2 = sprvco.spr_u2526__u2510_(arg1.spr_u250B__u00AC_(), arg1.spr_u2505__u2509_(), f, sprqjn2);
                f += sprqjn2.spr_u2526__u2508_(arg1.spr_u250B__u00AC_().spr_u251E__u2510_().spr_u224C__u2524_(), arg1.spr_u250B__u00AC_().spr_u00AC__u2519_());
                this.spr_u232D__u250D_(sprsuja2, arg1.spr_u250B__u00AC_());
                int n7 = bl ? 0 : sprpon2.spr_u2158__u2507_()[0];
                sprvco sprvco2 = this;
                sprvco2.spr_u257B__u2510_(sprqjn2.spr_u257C__u2507_(), n7, arg2, arg1.spr_u250B__u00AC_().spr_u00AC__u2519_());
                if (sprvco2.spr_u2018_ >= 10000) {
                    this.spr_u232D__u2510_();
                }
                n6 = ++n4;
            }
            if (bl) {
                sprvco.spr_u2046__u250D_(arg2, sprpon2);
                this.spr_u215F__u250C_();
            }
            n3 = ++n;
        }
    }

    private /* synthetic */ void spr_u257F__u2510_(int arg0) {
        if (this.spr_u00A9_.spr_u253B__u250D_().spr_u253B__u250C_(arg0)) {
            return;
        }
        sprvco sprvco2 = this;
        sprvco2.spr_u232D__u2510_();
        sprvco2.spr_u00A9_.spr_u253B__u250D_().spr_u232B__u250C_(arg0, this.spr_u2019_);
    }

    private /* synthetic */ void spr_u2508__u2510_(sprwbp arg0, boolean arg1) {
        if (this.spr_u00A9_.spr_u253B__u250D_().spr_u2542__u250C_(arg0, arg1)) {
            return;
        }
        sprvco sprvco2 = this;
        sprvco2.spr_u232D__u2510_();
        sprvco sprvco3 = this;
        sprvco2.spr_u00A9_.spr_u253B__u250D_().spr_u258C__u250B_(arg0, arg1, sprvco3.spr_u2019_, sprvco3.spr_u2020_);
    }

    private /* synthetic */ void spr_u203B__u250D_(float arg0) {
        if (this.spr_u00A9_.spr_u253B__u250D_().spr_u3180__u250C_(arg0)) {
            return;
        }
        sprvco sprvco2 = this;
        sprvco2.spr_u232D__u2510_();
        sprvco2.spr_u00A9_.spr_u253B__u250D_().spr_u2544__u250C_(arg0, this.spr_u2019_);
    }

    private static /* synthetic */ sprqgp spr_u254B__u2510_(sprhhp arg0, sprsuja arg1) {
        return new sprqgp(1.0f, 0.0f, arg0.spr_u2504__u2510_() ? 0.34906584f : 0.0f, -1.0f, arg1.spr_u2546__uFEFF__u2014_(), arg1.spr_u3181_());
    }

    private static /* synthetic */ boolean spr_u201D__u250D_(sprqgp arg0, sprqgp arg1) {
        return spryxp.spr_u201D__u252B_((double)arg0.spr_u254B__u2527_(), (double)arg1.spr_u254B__u2527_()) && spryxp.spr_u201D__u252B_((double)arg0.spr_u2534__u2520_(), (double)arg1.spr_u2534__u2520_()) && spryxp.spr_u201D__u252B_((double)arg0.spr_u2578__u2520_(), (double)arg1.spr_u2578__u2520_()) && spryxp.spr_u201D__u252B_((double)arg0.spr_u2539__u2527_(), (double)arg1.spr_u2539__u2527_());
    }

    private /* synthetic */ void spr_u2593__u2510_(sprqgp sprqgp2) {
        this.spr_u232D__u2510_();
        this.spr_u2019_.spr_u222C__u250C_(sprqgp2, sprdxn.spr_u2156__u201C_((String)"t$"));
        this.spr_u2022_ = sprqgp2;
    }

    private static /* synthetic */ boolean spr_u232C__u250D_(float arg0, float arg1) {
        float f = 0.001f;
        return spryxp.spr_u25D1__u2523_((double)arg0, (double)arg1, (double)f);
    }

    private static /* synthetic */ int spr_u203B__u2510_(float arg0, float arg1) {
        return spryxp.spr_u2156__u2523_((double)(arg0 * 1000.0f / arg1));
    }


    private static /* synthetic */ sprsuja spr_u2526__u2510_(sprhhp arg0, sprsuja arg1, float arg2, sprqjn arg3) {
        float f = arg2 + arg0.spr_u21C6__u2520_((int)arg3.spr_u250A__u2508_());
        float f2 = -arg0.spr_u21C6__u2520_((int)arg3.spr_u2500__u2508_());
        return new sprsuja(arg1.spr_u2546__uFEFF__u2014_() + f, arg1.spr_u3181_() + f2);
    }

    private static /* synthetic */ void spr_u2046__u250D_(sprewn arg0, sprpon arg1) {
        int n;
        if (arg1.spr_u2584__u2508_() == 0) {
            return;
        }
        int n2 = n = 0;
        while (n2 < arg1.spr_u2440__u2506_().length) {
            sprewn sprewn2;
            int[] nArray;
            int n3 = arg1.spr_u2440__u2506_()[n].spr_u257C__u2507_();
            if (n >= arg1.spr_u2158__u2507_().length) {
                int[] nArray2 = new int[1];
                nArray2[0] = arg1.spr_u2158__u2507_()[arg1.spr_u2158__u2507_().length - 1];
                nArray = nArray2;
                sprewn2 = arg0;
            } else {
                if (n == arg1.spr_u2440__u2506_().length - 1) {
                    int n4;
                    nArray = new int[arg1.spr_u2158__u2507_().length - n];
                    int n5 = n4 = 0;
                    while (n5 < nArray.length) {
                        int n6 = n4++;
                        nArray[n6] = arg1.spr_u2158__u2507_()[n + n6];
                        n5 = n4;
                    }
                } else {
                    int[] nArray3 = new int[1];
                    nArray3[0] = arg1.spr_u2158__u2507_()[n];
                    nArray = nArray3;
                }
                sprewn2 = arg0;
            }
            sprewn2.spr_u215F__u2510_(n3, nArray);
            n2 = ++n;
        }
    }

    private /* synthetic */ void spr_u257B__u2510_(int x, int y, sprewn point, float scale) {
        this.spr_u2505__u2510_();
        this.spr_u2158__u2510_();
        point.spr_u253A__u2510_(x, y, this.spr_u2019_.spr_u258E__u2507_());
        this.spr_u2540__u2510_(point.spr_u2449__u250D_(point.spr_u2022__u250D_().spr_u251E__u2510_().spr_u2440__u2506_().spr_u251A__u251C_(x).spr_u257C__u2524_()), scale);
        this.spr_u2018_++;
    }
}
