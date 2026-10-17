package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;

public class sprbjba extends sprxraa {
   public int[] spr_u201D_;
   private sprzkba spr_u2031_;

   public sprbjba(sprvzaa parent, sprksaa frame) {
      super(parent, frame);
      this.spr_u2031_ = this.spr_u201D__u253C_() != sprubba.spr_u2447_ && this.spr_u201D__u253C_().spr_u2540_() != sprgvaa.spr_u2019_.spr_u2540_() ? sprzkba.spr_u251C__u322F__u20E0_(this.spr_u201D__u253C_()) : sprzkba.spr_u2532__u322C__u20DD_(this, frame);
      if (this.spr_u2031_ != null && ((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u21A1_ != null) {
         this.spr_u201D_ = (int[])((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u21A1_.clone();

         try {
            sprxraa a;
            if ((a = this.spr_u2525__u25A2_()) != null && a instanceof sprbjba) {
               int[] ax = ((sprbjba)a).spr_u201D_;
               int axx = 0;

               while (axx < ax.length) {
                  int var10001 = axx;
                  int var10002 = ax[axx];
                  axx++;
                  this.spr_u201D_[var10001] = var10002;
               }
            }
         } catch (Exception var8) {
            spraqaa.spr_u232C__u25A4_(var8);
         }

         try {
            sprfuaa a = frame.spr_u215E__u25A4_().spr_u25A5__u251F_();

            for (int ax = 0; ax < this.spr_u201D_.length; ax++) {
               sprotaa var11;
               if ((var11 = spresca.spr_u2527__u2158_(a.spr_u2447__u00A9_(ax + 327), sprotaa.class)) != null) {
                  this.spr_u201D_[ax] = (int)(var11.spr_u2540_() & 4294967295L);
               }
            }
         } catch (Exception var7) {
            spraqaa.spr_u232C__u25A4_(var7);
         }
      }

      if (this.spr_u2026_ == null) {
         try {
            this.spr_u2026_ = new sprpxaa(this);
            return;
         } catch (Exception var6) {
            var6.printStackTrace();
         }
      }
   }

   @Override
   public void spr_u2594__u25A2_/* $VF was: spr_u2594__u25A2_*/(sprcuaa saveContext) {
      int a;
      if (this.spr_u2550__u25A4_() != null && this.spr_u2550__u25A4_().spr_u215E__u25A4_() != null && this.spr_u201D_ != null) {
         for (int var10000 = a = 0; var10000 < this.spr_u201D_.length; var10000 = a) {
            int ax = a + 327;
            sprfuaa var4 = this.spr_u2550__u25A4_().spr_u215E__u25A4_().spr_u25A5__u251F_();
            Integer var10001 = ax;
            int var10006 = this.spr_u201D_[a];
            a++;
            var4.spr_u257A__u00AC_(var10001, new sprotaa(ax, false, var10006));
         }
      }

      super.spr_u2594__u25A2_(saveContext);
   }

   public sprzkba spr_u251E__u322F__u20E0_/* $VF was: spr_u251E__u322F__u20E0_*/() {
      return this.spr_u2031_;
   }

   public sprmbba spr_uFE3C__u253E_/* $VF was: spr_uFE3C__u253E_*/() {
      return this.spr_u201D_ != null ? new sprmbba(this) : null;
   }

   public void spr_u2031__u322F__u20E0_/* $VF was: spr_u2031__u322F__u20E0_*/(sprubba autoShapeType) {
      sprgvaa a = new sprgvaa("", -1).spr_u2530__u25A4_(autoShapeType.spr_u2540_());
      this.spr_u2550__u25A4_().spr_u2582__u2520_().spr_u322C__u20DD__u25A4_(a);
      this.spr_u2031_ = sprzkba.spr_u251C__u322F__u20E0_(this.spr_u201D__u253C_());
      if (this.spr_u2031_ != null) {
         if (((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u21A1_ != null) {
            this.spr_u201D_ = (int[])((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u21A1_.clone();
         } else {
            this.spr_u201D_ = null;
         }
      }
   }

   @Override
   public void spr_u250C__u25A2_/* $VF was: spr_u250C__u25A2_*/(spreen stream) throws Exception {
      sprfgja a = new sprfgja(stream);
      a.spr_u2536__u2517_(288424245);
      a.spr_u00AE__u2503_((byte)sprduaa.spr_u2026_.spr_u2540_());
      this.spr_u2550__u25A4_().spr_u00A9__u251B_(a);
      if (this.spr_u2582__u2512_().spr_u2586__u00B6_() == sprbhba.spr_u201D_ || this.spr_u2582__u2512_().spr_u2586__u00B6_() == sprbhba.spr_u2026_ || this.spr_u2582__u2512_().spr_u2586__u00B6_() == sprbhba.spr_u201C_) {
         sprctaa ax;
         if ((ax = this.spr_u25A6__u25A2_().spr_u250B__u322E__u20DE_().spr_u2510__u322E__u20DE_().spr_u252F__u3181_(this.spr_u2582__u2512_().spr_u25D0__u25A4_())) != null) {
            a.spr_u00AE__u2503_((byte)sprduaa.spr_u2031_.spr_u2540_());
            ax.spr_u2026_.spr_u00A9__u251B_(a);
         }
      }
   }

   @Override
   public sprsuja[] spr_u257E__u253F_/* $VF was: spr_u257E__u253F_*/() {
      return this.spr_u21A1__u2540_();
   }

   @Override
   public void spr_u06E9__u2540_/* $VF was: spr_u06E9__u2540_*/() {
      if (this.spr_u251E__u322F__u20E0_() != null) {
         if (super.spr_u201D_ != null && super.spr_u201D_.spr_u2447__u3180_() && !super.spr_u201D_.spr_u203C_ && this.spr_u2022_ != this.spr_u201D_()) {
            sprgeja a = this.spr_u2509__u322C__u20DD_(0);
            float ax = (float)this.spr_u2505__u25A2_() / this.spr_u2242__u322C__u20DD_();
            float axx = (float)this.spr_u224C__u25A2_() / this.spr_u251B__u322C__u20DD_();
            float axxx = (int)(this.spr_u2544__u25A4_() + a.spr_u2546__uFEFF__u2014_() * ax);
            float axxxx = (int)(this.spr_u2031__u25A2_() + a.spr_u3181_() * axx);
            float axxxxx = (int)(a.spr_u222B__u00AC_() * ax);
            float axxxxxx = (int)(a.spr_u2525__uFEFF__u2014_() * axx);
            super.spr_u201D_.spr_u2157__u25A2_(new sprgeja(axxx, axxxx, axxxxx, axxxxxx));
            super.spr_u06E9__u2540_();
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2155__u25A4_/* $VF was: spr_u2155__u25A4_*/(sprdtz canvas, sprwvn rotations, sprivaa renderingContext) throws Exception {
      if (!this.spr_u253F__u2516_()) {
         if (!this.spr_u2556__u25A2_()) {
            float a = 0.0F;
            float[] var10000 = new float[1];
            boolean var10002 = true;
            var10000[0] = a;
            float[] ax = var10000;
            sprqgp axx = this.spr_u3020__u25A2_(rotations, ax);
            a = ax[0];
            canvas.spr_u2523__u250B_(axx);
            sprniba axxx = this.spr_u2582__u2512_();
            sprkhba axxxx = this.spr_u25A0__u00A7_();
            sprmqja axxxxx = axxx.spr_u203C__u2026_();
            sprmgba axxxxxx = new sprmgba(axxxx);
            sprmgba axxxxxxx;
            sprmgba var61 = axxxxxxx = new sprmgba(axxxx);
            var61.spr_u252E__u322D__u20DF_(spreiba.spr_u00B6_);
            var61.spr_u2555__u322D__u20DF_(spreiba.spr_u00B6_);
            sprybba axxxxxxxx = new sprybba(this, a, null);
            sprybba axxxxxxxxx = new sprybba(this, a, null);
            sprybba axxxxxxxxxx = new sprybba(this, a, null);
            sprybba axxxxxxxxxxx = new sprybba(this, a, null);
            sprybba axxxxxxxxxxxx = new sprybba(this, a, null);
            axxxxxxxxx.spr_u2504__u322D__u20DF_(
               sprmqja.spr_u2579__u2527_(axxxxx.spr_u2589__u233C__uFEFF__u2014_(), (int)(axxxxx.spr_u201D__u233E__uFEFF__u2014_() * 0.8 + 0.5), (int)(axxxxx.spr_u2156__u233C__uFEFF__u2014_() * 0.8 + 0.5), (int)(axxxxx.spr_u2018__u233E__uFEFF__u2014_() * 0.8 + 0.5))
            );
            axxxxxxxxxx.spr_u2504__u322D__u20DF_(
               sprmqja.spr_u2579__u2527_(
                  axxxxx.spr_u2589__u233C__uFEFF__u2014_(),
                  255 - (int)((255 - axxxxx.spr_u201D__u233E__uFEFF__u2014_()) * 0.8 + 0.5),
                  255 - (int)((255 - axxxxx.spr_u2156__u233C__uFEFF__u2014_()) * 0.8 + 0.5),
                  255 - (int)((255 - axxxxx.spr_u2018__u233E__uFEFF__u2014_()) * 0.8 + 0.5)
               )
            );
            axxxxxxxxxxx.spr_u2504__u322D__u20DF_(
               sprmqja.spr_u2579__u2527_(axxxxx.spr_u2589__u233C__uFEFF__u2014_(), (int)(axxxxx.spr_u201D__u233E__uFEFF__u2014_() * 0.6 + 0.5), (int)(axxxxx.spr_u2156__u233C__uFEFF__u2014_() * 0.6 + 0.5), (int)(axxxxx.spr_u2018__u233E__uFEFF__u2014_() * 0.6 + 0.5))
            );
            axxxxxxxxxxxx.spr_u2504__u322D__u20DF_(
               sprmqja.spr_u2579__u2527_(
                  axxxxx.spr_u2589__u233C__uFEFF__u2014_(),
                  255 - (int)((255 - axxxxx.spr_u201D__u233E__uFEFF__u2014_()) * 0.6 + 0.5),
                  255 - (int)((255 - axxxxx.spr_u2156__u233C__uFEFF__u2014_()) * 0.6 + 0.5),
                  255 - (int)((255 - axxxxx.spr_u2018__u233E__uFEFF__u2014_()) * 0.6 + 0.5)
               )
            );
            axxxxxxxxxxxx.spr_u258F__u322D__u20DF_(axxx.spr_u2586__u00B6_() == sprbhba.spr_u00B6_ ? sprbhba.spr_u00B6_ : sprbhba.spr_u2031_);
            axxxxxxxxxx.spr_u258F__u322D__u20DF_(axxxxxxxxxxxx.spr_u2583_());
            axxxxxxxxx.spr_u258F__u322D__u20DF_(axxxxxxxxxx.spr_u2583_());
            if (this.spr_u253A__u25A4_() != null) {
               canvas.spr_u2503__u25A1_(this.spr_u253A__u25A4_());
            }

            try {
               int[] axxxxxxxxxxxxx = ((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u258B_;
               float axxxxxxxxxxxxxx = this.spr_u2242__u322C__u20DD_();
               float axxxxxxxxxxxxxxx = this.spr_u251B__u322C__u20DD_();
               sprfqja axxxxxxxxxxxxxxxx = new sprfqja();
               axxxxxxxxxxxxxxxx.spr_u2444__u2520_(this.spr_u2544__u25A4_(), this.spr_u2031__u25A2_(), 0);
               axxxxxxxxxxxxxxxx.spr_u2545__u2527_(this.spr_u2505__u25A2_() / axxxxxxxxxxxxxx, this.spr_u224C__u25A2_() / axxxxxxxxxxxxxxx, 0);
               sprsuja[] axxxxxxxxxxxxxxxxx = this.spr_u2593__u00A7_();
               if (this.spr_u201D__u253C_() == sprubba.spr_u2538_) {
                  this.spr_u232B__u322F__u20E0_(axxxxxxxxxxxxxxxxx);
               }

               axxxxxxxxxxxxxxxx.spr_u2525__u2515_(axxxxxxxxxxxxxxxxx);
               sprwvn axxxxxxxxxxxxxxxxxx = new sprwvn();
               sprghba axxxxxxxxxxxxxxxxxxx = new sprghba(0);
               int[] axxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxx;

               while (true) {
                  sprshba axxxxxxxxxxxxxxxxxxxxx = null;
                  sproiba axxxxxxxxxxxxxxxxxxxxxx = null;
                  boolean axxxxxxxxxxxxxxxxxxxxxxx = false;
                  boolean axxxxxxxxxxxxxxxxxxxxxxxx = false;
                  sprghba[] var62 = new sprghba[1];
                  var10002 = true;
                  var62[0] = axxxxxxxxxxxxxxxxxxx;
                  sprghba[] axxxxxxxxxxxxxxxxxxxxxxxxx = var62;
                  sprshba[] var63 = new sprshba[1];
                  var10002 = true;
                  var63[0] = axxxxxxxxxxxxxxxxxxxxx;
                  sprshba[] axxxxxxxxxxxxxxxxxxxxxxxxxx = var63;
                  sproiba[] var64 = new sproiba[1];
                  var10002 = true;
                  var64[0] = axxxxxxxxxxxxxxxxxxxxxx;
                  sproiba[] axxxxxxxxxxxxxxxxxxxxxxxxxxx = var64;
                  boolean[] var65 = new boolean[1];
                  var10002 = true;
                  var65[0] = axxxxxxxxxxxxxxxxxxxxxxx;
                  boolean[] axxxxxxxxxxxxxxxxxxxxxxxxxxxx = var65;
                  boolean[] var66 = new boolean[1];
                  var10002 = true;
                  var66[0] = axxxxxxxxxxxxxxxxxxxxxxxx;
                  boolean[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var66;
                  sprdrja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.spr_u251F__u322F__u20E0_(
                     axxxxxxxxxxxxxxxxxxxxxxxxx,
                     axxxxxxxxxxxxxxxxxxxx,
                     axxxxxxxxxxxxxxxxx,
                     axxxxxxxxxxxxxxxxxxxxxxxxxx,
                     axxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                  );
                  axxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxx[0];
                  axxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxx[0];
                  axxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxx[0];
                  boolean var54 = axxxxxxxxxxxxxxxxxxxxxxxxxxxx[0];
                  boolean var57 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0];
                  if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == null) {
                     sprpsaa axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
                     Iterator axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxx.iterator();

                     while (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.hasNext()) {
                        sprabba var55;
                        if ((var55 = (sprabba)axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.next()).spr_u2031_) {
                           sprpsaa[] var68 = new sprpsaa[1];
                           var10002 = true;
                           var68[0] = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                           sprpsaa[] var58 = var68;
                           this.spr_u21A1__u25A2_(axx, var55.spr_u2020_, var58);
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var68[0];
                        }
                     }

                     boolean axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = false;
                     boolean[] var69 = new boolean[1];
                     var10002 = true;
                     var69[0] = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     boolean[] var56 = var69;
                     this.spr_u2511__u25A2_(canvas, rotations, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, renderingContext, var56);
                     if (!var69[0]) {
                        for (Object element : axxxxxxxxxxxxxxxxxx) {
                           sprabba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (sprabba)element;
                           canvas.spr_u232C__u25A1_(
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2020_, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u201D_, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2018_
                           );
                        }
                     }
                     break;
                  }

                  sprybba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
                  if (this.spr_u2582__u2512_().spr_u2586__u00B6_() != sprbhba.spr_u00B6_) {
                     switch (spraiba.spr_u2031_[axxxxxxxxxxxxxxxxxxxxx.ordinal()]) {
                        case 1:
                           break;
                        case 2:
                        default:
                           if (var54) {
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprybba(this, a, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                           } else {
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxx;
                           }
                           break;
                        case 3:

                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxx;
                           break;
                        case 4:
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxx;
                           break;
                        case 5:
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxx;
                           break;
                        case 6:
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxx;
                     }
                  }

                  sprmgba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  label119: {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
                     if (this.spr_u25A0__u00A7_().spr_u215E__u322E__u20DE_()) {
                        switch (spraiba.spr_u201D_[axxxxxxxxxxxxxxxxxxxxxx.ordinal()]) {
                           case 1:
                           default:
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxx;
                              axxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxx;
                              break label119;
                           case 2:

                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxx;
                              axxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxx;
                              break label119;
                           case 3:
                        }
                     }

                     axxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxx;
                  }

                  sprovja.spr_u2122__u2446__uFEFF__u2014_(
                     axxxxxxxxxxxxxxxxxx, new sprabba(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, var57)
                  );
               }
            } catch (Exception var38) {
               spraqaa.spr_u232C__u25A4_(var38);
            }

            if (this.spr_u253A__u25A4_() != null) {
               canvas.spr_u253F__u25A1_();
            }

            sprgeja axxxxxxxxxxxxx = new sprgeja(this.spr_u2544__u25A4_(), this.spr_u2031__u25A2_(), this.spr_u2505__u25A2_(), this.spr_u224C__u25A2_());

            label80: {
               try {
                  sprgeja var41 = this.spr_u2509__u322C__u20DD_(0);
                  float var43 = (float)this.spr_u2505__u25A2_() / this.spr_u2242__u322C__u20DD_();
                  float var44 = (float)this.spr_u224C__u25A2_() / this.spr_u251B__u322C__u20DD_();
                  float var45 = (int)(this.spr_u2544__u25A4_() + var41.spr_u2546__uFEFF__u2014_() * var43);
                  float axxxxxxxxxxxxxx = (int)(this.spr_u2031__u25A2_() + var41.spr_u3181_() * var44);
                  float var47 = (int)(var41.spr_u222B__u00AC_() * var43);
                  float axxxxxxxxxxxxxxx = (int)(var41.spr_u2525__uFEFF__u2014_() * var44);
                  axxxxxxxxxxxxx = new sprgeja(var45, axxxxxxxxxxxxxx, var47, axxxxxxxxxxxxxxx);
               } catch (Exception var37) {
                  spraqaa.spr_u232C__u25A4_(var37);
                  break label80;
               }

            }

            if (this.spr_u322B__u20E1__u253E_() != null) {
               this.spr_u322B__u20E1__u253E_().spr_u2157__u25A2_(axxxxxxxxxxxxx);
               this.spr_u322B__u20E1__u253E_().spr_u2155__u25A4_(canvas, rotations, renderingContext);
            }

            sprcpaa var42;
            if (this.spr_u250B__u25A2_() && (var42 = this.spr_uFEFF__u2014__u253F_()) != null) {
               var42.spr_u2157__u25A2_(axxxxxxxxxxxxx);
               var42.spr_u257D__u3180_(canvas, rotations, this, renderingContext);
            }
         }
      }
   }

   public sprgeja spr_u2588__u2547_/* $VF was: spr_u2588__u2547_*/() {
      sprgeja a = this.spr_u2509__u322C__u20DD_(0);
      float ax = (float)this.spr_u2505__u25A2_() / this.spr_u2242__u322C__u20DD_();
      float axx = (float)this.spr_u224C__u25A2_() / this.spr_u251B__u322C__u20DD_();
      float axxx = (int)(this.spr_u2544__u25A4_() + a.spr_u2546__uFEFF__u2014_() * ax);
      float axxxx = (int)(this.spr_u2031__u25A2_() + a.spr_u3181_() * axx);
      float axxxxx = (int)(a.spr_u222B__u00AC_() * ax);
      float axxxxxx = (int)(a.spr_u2525__uFEFF__u2014_() * axx);
      return new sprgeja(axxx, axxxx, axxxxx, axxxxxx);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public spruwaa[] spr_u203B__u2540_/* $VF was: spr_u203B__u2540_*/() {
      this.spr_u06E9__u2540_();
      sprniba a = this.spr_u2582__u2512_();
      sprkhba ax = this.spr_u25A0__u00A7_();
      sprmqja axx = null;

      try {
         axx = a.spr_u203C__u2026_();
      } catch (sprftaa var31) {
         var31.printStackTrace();
      }

      sprcraa axxx = new sprcraa(ax);
      sprmqja axxxx = sprmqja.spr_u2579__u2527_(axx.spr_u2589__u233C__uFEFF__u2014_(), (int)(axx.spr_u201D__u233E__uFEFF__u2014_() * 0.8 + 0.5), (int)(axx.spr_u2156__u233C__uFEFF__u2014_() * 0.8 + 0.5), (int)(axx.spr_u2018__u233E__uFEFF__u2014_() * 0.8 + 0.5));
      sprmqja axxxxx = sprmqja.spr_u2579__u2527_(
         axx.spr_u2589__u233C__uFEFF__u2014_(),
         255 - (int)((255 - axx.spr_u201D__u233E__uFEFF__u2014_()) * 0.8 + 0.5),
         255 - (int)((255 - axx.spr_u2156__u233C__uFEFF__u2014_()) * 0.8 + 0.5),
         255 - (int)((255 - axx.spr_u2018__u233E__uFEFF__u2014_()) * 0.8 + 0.5)
      );
      sprmqja axxxxxx = sprmqja.spr_u2579__u2527_(axx.spr_u2589__u233C__uFEFF__u2014_(), (int)(axx.spr_u201D__u233E__uFEFF__u2014_() * 0.6 + 0.5), (int)(axx.spr_u2156__u233C__uFEFF__u2014_() * 0.6 + 0.5), (int)(axx.spr_u2018__u233E__uFEFF__u2014_() * 0.6 + 0.5));
      sprmqja axxxxxxx = sprmqja.spr_u2579__u2527_(
         axx.spr_u2589__u233C__uFEFF__u2014_(),
         255 - (int)((255 - axx.spr_u201D__u233E__uFEFF__u2014_()) * 0.6 + 0.5),
         255 - (int)((255 - axx.spr_u2156__u233C__uFEFF__u2014_()) * 0.6 + 0.5),
         255 - (int)((255 - axx.spr_u2018__u233E__uFEFF__u2014_()) * 0.6 + 0.5)
      );

      try {
         int[] axxxxxxxx = ((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u258B_;
         float axxxxxxxxx = this.spr_u2242__u322C__u20DD_();
         float axxxxxxxxxx = this.spr_u251B__u322C__u20DD_();
         sprfqja axxxxxxxxxxx = new sprfqja();
         axxxxxxxxxxx.spr_u2444__u2520_(this.spr_u2544__u25A4_(), this.spr_u2031__u25A2_(), 0);
         axxxxxxxxxxx.spr_u2545__u2527_(this.spr_u2505__u25A2_() / axxxxxxxxx, this.spr_u224C__u25A2_() / axxxxxxxxxx, 0);
         sprsuja[] axxxxxxxxxxxx = this.spr_u2593__u00A7_();
         if (this.spr_u201D__u253C_() == sprubba.spr_u2538_) {
            this.spr_u232B__u322F__u20E0_(axxxxxxxxxxxx);
         }

         axxxxxxxxxxx.spr_u2525__u2515_(axxxxxxxxxxxx);
         sprwvn axxxxxxxxxxxxx = new sprwvn();
         sprghba axxxxxxxxxxxxxx = new sprghba(0);
         int[] axxxxxxxxxxxxxxx = axxxxxxxx;

         while (true) {
            sprshba axxxxxxxxxxxxxxxx = null;
            sproiba axxxxxxxxxxxxxxxxx = null;
            boolean axxxxxxxxxxxxxxxxxx = false;
            boolean axxxxxxxxxxxxxxxxxxx = false;
            sprghba[] var10000 = new sprghba[1];
            boolean var10002 = true;
            var10000[0] = axxxxxxxxxxxxxx;
            sprghba[] axxxxxxxxxxxxxxxxxxxx = var10000;
            sprshba[] var37 = new sprshba[1];
            var10002 = true;
            var37[0] = axxxxxxxxxxxxxxxx;
            sprshba[] axxxxxxxxxxxxxxxxxxxxx = var37;
            sproiba[] var38 = new sproiba[1];
            var10002 = true;
            var38[0] = axxxxxxxxxxxxxxxxx;
            sproiba[] axxxxxxxxxxxxxxxxxxxxxx = var38;
            boolean[] var39 = new boolean[1];
            var10002 = true;
            var39[0] = axxxxxxxxxxxxxxxxxx;
            boolean[] axxxxxxxxxxxxxxxxxxxxxxx = var39;
            boolean[] var40 = new boolean[1];
            var10002 = true;
            var40[0] = axxxxxxxxxxxxxxxxxxx;
            boolean[] axxxxxxxxxxxxxxxxxxxxxxxx = var40;
            sprdrja axxxxxxxxxxxxxxxxxxxxxxxxx = this.spr_u251F__u322F__u20E0_(
               axxxxxxxxxxxxxxxxxxxx,
               axxxxxxxxxxxxxxx,
               axxxxxxxxxxxx,
               axxxxxxxxxxxxxxxxxxxxx,
               axxxxxxxxxxxxxxxxxxxxxx,
               axxxxxxxxxxxxxxxxxxxxxxx,
               axxxxxxxxxxxxxxxxxxxxxxxx
            );
            axxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxx[0];
            axxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxx[0];
            axxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxx[0];
            boolean var35 = axxxxxxxxxxxxxxxxxxxxxxx[0];
            boolean var36 = axxxxxxxxxxxxxxxxxxxxxxxx[0];
            if (axxxxxxxxxxxxxxxxxxxxxxxxx == null) {
               return (spruwaa[])sprovja.spr_u2509__u2444__uFEFF__u2014_((ArrayList)sprwvn.spr_u233C__u2510_(axxxxxxxxxxxxx), spruwaa.class);
            }

            sprnuaa axxxxxxxxxxxxxxxxxxxxxxxxxx = sprnuaa.spr_u2031_;
            sprmqja axxxxxxxxxxxxxxxxxxxxxxxxxxx = sprmqja.spr_u2031_;
            if (this.spr_u2582__u2512_().spr_u2586__u00B6_() != sprbhba.spr_u00B6_) {
               switch (spraiba.spr_u2031_[axxxxxxxxxxxxxxxx.ordinal()]) {
                  case 1:

                     axxxxxxxxxxxxxxxxxxxxxxxxxx = sprnuaa.spr_u201D_;
                     break;
                  case 2:
                  default:
                     axxxxxxxxxxxxxxxxxxxxxxxxxx = sprnuaa.spr_u2026_;
                     break;
                  case 3:
                     axxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxx;
                     break;
                  case 4:
                     axxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxx;
                     break;
                  case 5:
                     axxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxx;
                     break;
                  case 6:
                     axxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxx;
               }
            }

            sprxoaa axxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            sprcraa axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            label74: {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxx = sprxoaa.spr_u2026_;
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
               if (this.spr_u25A0__u00A7_().spr_u215E__u322E__u20DE_()) {
                  switch (spraiba.spr_u201D_[axxxxxxxxxxxxxxxxx.ordinal()]) {
                     case 1:
                     default:
                        break;
                     case 2:

                        axxxxxxxxxxxxxxxxxxxxxxxxxxxx = sprxoaa.spr_u2031_;
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxx;
                        axxxxxxxxxxxxx = axxxxxxxxxxxxx;
                        break label74;
                     case 3:
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxx = sprxoaa.spr_u2018_;
                  }
               }

               axxxxxxxxxxxxx = axxxxxxxxxxxxx;
            }

            spruwaa var10001;
            boolean var10006;
            sprnuaa var10007;
            if (!var36) {
               var10006 = true;
               var10007 = axxxxxxxxxxxxxxxxxxxxxxxxxx;
            } else {
               var10006 = false;
               var10007 = axxxxxxxxxxxxxxxxxxxxxxxxxx;
            }

            var10001 = new spruwaa(
               this,
               axxxxxxxxxxxxxxxxxxxxxxxxx,
               sprutaa.spr_u2020_,
               var10006,
               var10007,
               new sprouaa(axxxxxxxxxxxxxxxxxxxxxxxxxxx),
               axxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxx
            );
            sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxx, var10001);
         }
      } catch (Exception var32) {
         spraqaa.spr_u232C__u25A4_(var32);
         return spr_u00A9_;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprwvn spr_u2555__u253E_/* $VF was: spr_u2555__u253E_*/() throws Exception {
      this.spr_u06E9__u2540_();
      sprniba a = this.spr_u2582__u2512_();
      sprkhba ax = this.spr_u25A0__u00A7_();
      sprmqja axx = a.spr_u203C__u2026_();
      sprfvja axxx = ax.spr_u2528__u322D__u20DF_();
      sprfvja axxxx = ax.spr_u2528__u322D__u20DF_();
      axxxx.spr_u2504__u2527_(0);
      axxxx.spr_u257C__u2520_(0);
      float axxxxx = 0.0F;
      spricja axxxxxx = a.spr_u252B__u322D__u20DF_(this, 0.0F);
      spricja axxxxxxx = new sprpgja(
         sprmqja.spr_u2579__u2527_(axx.spr_u2589__u233C__uFEFF__u2014_(), (int)(axx.spr_u201D__u233E__uFEFF__u2014_() * 0.8 + 0.5), (int)(axx.spr_u2156__u233C__uFEFF__u2014_() * 0.8 + 0.5), (int)(axx.spr_u2018__u233E__uFEFF__u2014_() * 0.8 + 0.5))
      );
      spricja axxxxxxxx = new sprpgja(
         sprmqja.spr_u2579__u2527_(
            axx.spr_u2589__u233C__uFEFF__u2014_(),
            255 - (int)((255 - axx.spr_u201D__u233E__uFEFF__u2014_()) * 0.8 + 0.5),
            255 - (int)((255 - axx.spr_u2156__u233C__uFEFF__u2014_()) * 0.8 + 0.5),
            255 - (int)((255 - axx.spr_u2018__u233E__uFEFF__u2014_()) * 0.8 + 0.5)
         )
      );
      spricja axxxxxxxxx = new sprpgja(
         sprmqja.spr_u2579__u2527_(axx.spr_u2589__u233C__uFEFF__u2014_(), (int)(axx.spr_u201D__u233E__uFEFF__u2014_() * 0.6 + 0.5), (int)(axx.spr_u2156__u233C__uFEFF__u2014_() * 0.6 + 0.5), (int)(axx.spr_u2018__u233E__uFEFF__u2014_() * 0.6 + 0.5))
      );
      spricja axxxxxxxxxx = new sprpgja(
         sprmqja.spr_u2579__u2527_(
            axx.spr_u2589__u233C__uFEFF__u2014_(),
            255 - (int)((255 - axx.spr_u201D__u233E__uFEFF__u2014_()) * 0.6 + 0.5),
            255 - (int)((255 - axx.spr_u2156__u233C__uFEFF__u2014_()) * 0.6 + 0.5),
            255 - (int)((255 - axx.spr_u2018__u233E__uFEFF__u2014_()) * 0.6 + 0.5)
         )
      );

      try {
         int[] axxxxxxxxxxx = ((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u258B_;
         float axxxxxxxxxxxx = this.spr_u2242__u322C__u20DD_();
         float axxxxxxxxxxxxx = this.spr_u251B__u322C__u20DD_();
         sprfqja axxxxxxxxxxxxxx = new sprfqja();
         axxxxxxxxxxxxxx.spr_u2444__u2520_(this.spr_u2544__u25A4_(), this.spr_u2031__u25A2_(), 0);
         axxxxxxxxxxxxxx.spr_u2545__u2527_(this.spr_u2505__u25A2_() / axxxxxxxxxxxx, this.spr_u224C__u25A2_() / axxxxxxxxxxxxx, 0);
         sprsuja[] axxxxxxxxxxxxxxx = this.spr_u2593__u00A7_();
         if (this.spr_u201D__u253C_() == sprubba.spr_u2538_) {
            this.spr_u232B__u322F__u20E0_(axxxxxxxxxxxxxxx);
         }

         axxxxxxxxxxxxxx.spr_u2525__u2515_(axxxxxxxxxxxxxxx);
         sprwvn axxxxxxxxxxxxxxxx = new sprwvn();
         sprghba axxxxxxxxxxxxxxxxx = new sprghba(0);
         int[] axxxxxxxxxxxxxxxxxx = axxxxxxxxxxx;

         while (true) {
            sprshba axxxxxxxxxxxxxxxxxxx = null;
            sproiba axxxxxxxxxxxxxxxxxxxx = null;
            boolean axxxxxxxxxxxxxxxxxxxxx = false;
            boolean axxxxxxxxxxxxxxxxxxxxxx = false;
            sprghba[] var10000 = new sprghba[1];
            boolean var10002 = true;
            var10000[0] = axxxxxxxxxxxxxxxxx;
            sprghba[] axxxxxxxxxxxxxxxxxxxxxxx = var10000;
            sprshba[] var37 = new sprshba[1];
            var10002 = true;
            var37[0] = axxxxxxxxxxxxxxxxxxx;
            sprshba[] axxxxxxxxxxxxxxxxxxxxxxxx = var37;
            sproiba[] var38 = new sproiba[1];
            var10002 = true;
            var38[0] = axxxxxxxxxxxxxxxxxxxx;
            sproiba[] axxxxxxxxxxxxxxxxxxxxxxxxx = var38;
            boolean[] var39 = new boolean[1];
            var10002 = true;
            var39[0] = axxxxxxxxxxxxxxxxxxxxx;
            boolean[] axxxxxxxxxxxxxxxxxxxxxxxxxx = var39;
            boolean[] var40 = new boolean[1];
            var10002 = true;
            var40[0] = axxxxxxxxxxxxxxxxxxxxxx;
            boolean[] axxxxxxxxxxxxxxxxxxxxxxxxxxx = var40;
            sprdrja axxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.spr_u251F__u322F__u20E0_(
               axxxxxxxxxxxxxxxxxxxxxxx,
               axxxxxxxxxxxxxxxxxx,
               axxxxxxxxxxxxxxx,
               axxxxxxxxxxxxxxxxxxxxxxxx,
               axxxxxxxxxxxxxxxxxxxxxxxxx,
               axxxxxxxxxxxxxxxxxxxxxxxxxx,
               axxxxxxxxxxxxxxxxxxxxxxxxxxx
            );
            axxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxx[0];
            axxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxx[0];
            axxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxx[0];
            boolean var35 = axxxxxxxxxxxxxxxxxxxxxxxxxx[0];
            boolean var36 = axxxxxxxxxxxxxxxxxxxxxxxxxxx[0];
            if (axxxxxxxxxxxxxxxxxxxxxxxxxxxx == null) {
               return axxxxxxxxxxxxxxxx;
            }

            spricja axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
            if (this.spr_u2582__u2512_().spr_u2586__u00B6_() != sprbhba.spr_u00B6_) {
               switch (spraiba.spr_u2031_[axxxxxxxxxxxxxxxxxxx.ordinal()]) {
                  case 1:
                     break;
                  case 2:
                  default:
                     if (var35) {
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.spr_u2582__u2512_().spr_u250E__u322D__u20DF_(this, axxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                     } else {
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxx;
                     }
                     break;
                  case 3:

                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxx;
                     break;
                  case 4:
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxx;
                     break;
                  case 5:
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxx;
                     break;
                  case 6:
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxx;
               }
            }

            sprfvja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            label63: {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
               if (this.spr_u25A0__u00A7_().spr_u215E__u322E__u20DE_()) {
                  switch (spraiba.spr_u201D_[axxxxxxxxxxxxxxxxxxxx.ordinal()]) {
                     case 1:
                     default:
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxx;
                        axxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxx;
                        break label63;
                     case 2:

                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxx;
                        axxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxx;
                        break label63;
                     case 3:
                  }
               }

               axxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxx;
            }

            sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxx, new sprabba(axxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, var36));
         }
      } catch (Exception var32) {
         spraqaa.spr_u232C__u25A4_(var32);
         return new sprwvn();
      }
   }

   public sprbjba(sprvzaa parent) {
      super(parent);
      this.spr_u2031_ = sprzkba.spr_u251C__u322F__u20E0_(this.spr_u201D__u253C_());
      if (this.spr_u2031_ != null && ((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u21A1_ != null) {
         this.spr_u201D_ = (int[])((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u21A1_.clone();
         sprksaa a = spresca.spr_u2527__u2158_(this.spr_u2122_, sprksaa.class);

         try {
            sprfuaa ax = a.spr_u215E__u25A4_().spr_u25A5__u251F_();

            for (int axx = 0; axx < this.spr_u201D_.length; axx++) {
               sprotaa axxx;
               if ((axxx = spresca.spr_u2527__u2158_(ax.spr_u2447__u00A9_(axx + 327), sprotaa.class)) != null) {
                  this.spr_u201D_[axx] = (int)(axxx.spr_u2540_() & 4294967295L);
               }
            }
         } catch (Exception var6) {
            spraqaa.spr_u232C__u25A4_(var6);
         }
      }
   }

   public sprubba spr_u201D__u253C_/* $VF was: spr_u201D__u253C_*/() {
      return this.spr_u2550__u25A4_() != null && this.spr_u2550__u25A4_().spr_u2582__u2520_() != null ? sprubba.spr_u2157__u322C__u20DD_(this.spr_u2550__u25A4_().spr_u2582__u2520_().spr_u201D__u253C_().spr_u2540_()) : sprubba.spr_u2515_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2531__u25A4_/* $VF was: spr_u2531__u25A4_*/(sprgmja img, sprqgp lastTransform, sprwvn ancestors, sprwvn rotations, sprivaa renderingContext) throws Exception {
      if (!this.spr_u253F__u2516_()) {
         if (!this.spr_u2556__u25A2_()) {
            boolean var74;
            label149: {
               boolean a = false;
               sprvda[] var10000 = new sprvda[1];
               boolean var10002 = true;
               var10000[0] = renderingContext.spr_u2018_;
               sprvda[] ax = var10000;
               boolean[] var72 = new boolean[1];
               var10002 = true;
               var72[0] = a;
               boolean[] axx = var72;
               boolean axxx = this.spr_u233A__u253F_(renderingContext.spr_u2018_.spr_u2030__u00A7_(this, ancestors), ax, axx);
               renderingContext.spr_u2018_ = ax[0];
               a = var72[0];
               label148:
               if (axxx) {
                  sprniba axxxx = this.spr_u2582__u2512_();
                  sprkhba axxxxx = this.spr_u25A0__u00A7_();
                  sprmqja axxxxxx = axxxx.spr_u203C__u2026_();
                  sprfrja axxxxxxx = sprfrja.spr_u222C__u2339__uFEFF__u2014_(img);
                  float axxxxxxxx = 0.0F;
                  float[] var10001 = new float[1];
                  boolean var10003 = true;
                  var10001[0] = axxxxxxxx;
                  float[] axxxxxxxxx = var10001;
                  sprqgp axxxxxxxxxx;
                  sprqgp var73 = axxxxxxxxxx = this.spr_u3020__u25A2_(rotations, axxxxxxxxx);
                  axxxxxxxx = axxxxxxxxx[0];
                  sprqgp axxxxxxxxxxx = axxxxxxxxxx.spr_u322E__u20DE__u2013_();
                  var73.spr_u2544__u2520_(lastTransform, 1);
                  axxxxxxx.spr_u2521__u2122_(sprcsaa.spr_u2520__u25A4_(axxxxxxxxxx));
                  axxxxxxx.spr_u251D__u00A7_(2);
                  sprfvja axxxxxxxxxxxx = axxxxx.spr_u2501__u322D__u20DF_(axxxxxxxxxx);
                  sprfvja axxxxxxxxxxxxx = axxxxx.spr_u2501__u322D__u20DF_(axxxxxxxxxx);
                  axxxxxxxxxxxxx.spr_u2504__u2527_(0);
                  axxxxxxxxxxxxx.spr_u257C__u2520_(0);

                  try {
                     int[] axxxxxxxxxxxxxx = ((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u258B_;
                     float axxxxxxxxxxxxxxx = this.spr_u2242__u322C__u20DD_();
                     float axxxxxxxxxxxxxxxx = this.spr_u251B__u322C__u20DD_();
                     sprfqja axxxxxxxxxxxxxxxxx = new sprfqja();
                     axxxxxxxxxxxxxxxxx.spr_u2444__u2520_(this.spr_u2544__u25A4_(), this.spr_u2031__u25A2_(), 0);
                     axxxxxxxxxxxxxxxxx.spr_u2545__u2527_(this.spr_u2505__u25A2_() / axxxxxxxxxxxxxxx, this.spr_u224C__u25A2_() / axxxxxxxxxxxxxxxx, 0);
                     sprsuja[] axxxxxxxxxxxxxxxxxx = this.spr_u2593__u00A7_();
                     if (this.spr_u201D__u253C_() == sprubba.spr_u2538_) {
                        this.spr_u232B__u322F__u20E0_(axxxxxxxxxxxxxxxxxx);
                     }

                     axxxxxxxxxxxxxxxxx.spr_u2525__u2515_(axxxxxxxxxxxxxxxxxx);
                     sprwvn axxxxxxxxxxxxxxxxxxx = new sprwvn();
                     sprghba axxxxxxxxxxxxxxxxxxxx = new sprghba(0);
                     int[] axxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxx;

                     while (true) {
                        sprshba axxxxxxxxxxxxxxxxxxxxxx = null;
                        sproiba axxxxxxxxxxxxxxxxxxxxxxx = null;
                        boolean axxxxxxxxxxxxxxxxxxxxxxxx = false;
                        boolean axxxxxxxxxxxxxxxxxxxxxxxxx = false;
                        sprghba[] var75 = new sprghba[1];
                        var10002 = true;
                        var75[0] = axxxxxxxxxxxxxxxxxxxx;
                        sprghba[] axxxxxxxxxxxxxxxxxxxxxxxxxx = var75;
                        sprshba[] var76 = new sprshba[1];
                        var10002 = true;
                        var76[0] = axxxxxxxxxxxxxxxxxxxxxx;
                        sprshba[] axxxxxxxxxxxxxxxxxxxxxxxxxxx = var76;
                        sproiba[] var77 = new sproiba[1];
                        var10002 = true;
                        var77[0] = axxxxxxxxxxxxxxxxxxxxxxx;
                        sproiba[] axxxxxxxxxxxxxxxxxxxxxxxxxxxx = var77;
                        boolean[] var78 = new boolean[1];
                        var10002 = true;
                        var78[0] = axxxxxxxxxxxxxxxxxxxxxxxx;
                        boolean[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var78;
                        boolean[] var79 = new boolean[1];
                        var10002 = true;
                        var79[0] = axxxxxxxxxxxxxxxxxxxxxxxxx;
                        boolean[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var79;
                        sprdrja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.spr_u251F__u322F__u20E0_(
                           axxxxxxxxxxxxxxxxxxxxxxxxxx,
                           axxxxxxxxxxxxxxxxxxxxx,
                           axxxxxxxxxxxxxxxxxx,
                           axxxxxxxxxxxxxxxxxxxxxxxxxxx,
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                        );
                        axxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxx[0];
                        axxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxx[0];
                        axxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxx[0];
                        boolean var62 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0];
                        boolean var65 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0];
                        if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == null) {
                           sprpsaa axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
                           Iterator axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxx.iterator();

                           while (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.hasNext()) {
                              sprabba var63;
                              if ((var63 = (sprabba)axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.next()).spr_u2031_) {
                                 sprpsaa[] var81 = new sprpsaa[1];
                                 var10002 = true;
                                 var81[0] = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                 sprpsaa[] var66 = var81;
                                 this.spr_u21A1__u25A2_(axxxxxxxxxxx, var63.spr_u2020_, var66);
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var81[0];
                              }
                           }

                           boolean axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = false;
                           boolean[] var82 = new boolean[1];
                           var10002 = true;
                           var82[0] = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                           boolean[] var64 = var82;
                           this.spr_u2540__u25A2_(axxxxxxx, lastTransform, rotations, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, renderingContext, var64);
                           if (!var82[0]) {
                              Iterator axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxx.iterator();

                              while (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.hasNext()) {
                                 sprabba var69;
                                 if ((var69 = (sprabba)axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.next()).spr_u2026_ != null) {
                                    axxxxxxx.spr_u2546__u00B6_(var69.spr_u2026_, var69.spr_u2020_);
                                    var69.spr_u2026_.dispose();
                                 }
                              }

                              Iterator axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxx.iterator();

                              while (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.hasNext()) {
                                 sprabba var70;
                                 if ((var70 = (sprabba)axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.next()).spr_u203C_ != null) {
                                    axxxxxxx.spr_u2446__u00B6_(var70.spr_u203C_, var70.spr_u2020_);
                                 }
                              }
                           }

                           axxxxxxxxxxxx.dispose();
                           axxxxxxx.dispose();
                           break;
                        }

                        spricja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
                        if (this.spr_u2582__u2512_().spr_u2586__u00B6_() != sprbhba.spr_u00B6_) {
                           switch (spraiba.spr_u2031_[axxxxxxxxxxxxxxxxxxxxxx.ordinal()]) {
                              case 1:
                                 break;
                              case 2:
                              default:
                                 if (this.spr_u2582__u2512_().spr_u2586__u00B6_() == sprbhba.spr_u2018_ && renderingContext.spr_u201C_ != null) {
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = renderingContext.spr_u201C_
                                       .spr_u250B__u322D__u20DF_(new sprgeja(new sprsuja(0.0F, 0.0F), sprlfja.spr_u2593__u232C__uFEFF__u2014_(this.spr_u25A6__u25A2_().spr_u2539__u2589_())), axxxxxxxx);
                                 } else {
                                    if (var62) {
                                       if (axxxx.spr_u2530__u2539_() == sprdgba.spr_u201D_ && this.spr_u201D__u253C_().spr_u2540_() == 0) {
                                          sprdrja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                          sprdrja var84 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprdrja();
                                          float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.spr_u2580__u2509_() + this.spr_u222B__u00AC_() / 2;
                                          float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.spr_u250E__u250A_() + this.spr_u2525__uFEFF__u2014_() / 2;
                                          float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)Math.sqrt(2.0);
                                          float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Math.max(this.spr_u222B__u00AC_(), this.spr_u2525__uFEFF__u2014_())
                                             * axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                             / 2.0F;
                                          var84.spr_u2542__u2519_(
                                             axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                             axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                             axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2.0F,
                                             axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2.0F
                                          );
                                          axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.spr_u2582__u2512_().spr_u250E__u322D__u20DF_(this, axxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                                          break;
                                       }

                                       axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.spr_u2582__u2512_().spr_u250E__u322D__u20DF_(this, axxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                                       break;
                                    }

                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxx.spr_u252B__u322D__u20DF_(this, axxxxxxxx);
                                 }
                                 break;
                              case 3:
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprpgja(
                                    sprmqja.spr_u2579__u2527_(
                                       axxxxxx.spr_u2589__u233C__uFEFF__u2014_(),
                                       255 - (int)((255 - axxxxxx.spr_u201D__u233E__uFEFF__u2014_()) * 0.6 + 0.5),
                                       255 - (int)((255 - axxxxxx.spr_u2156__u233C__uFEFF__u2014_()) * 0.6 + 0.5),
                                       255 - (int)((255 - axxxxxx.spr_u2018__u233E__uFEFF__u2014_()) * 0.6 + 0.5)
                                    )
                                 );
                                 break;
                              case 4:
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprpgja(
                                    sprmqja.spr_u2579__u2527_(
                                       axxxxxx.spr_u2589__u233C__uFEFF__u2014_(),
                                       255 - (int)((255 - axxxxxx.spr_u201D__u233E__uFEFF__u2014_()) * 0.8 + 0.5),
                                       255 - (int)((255 - axxxxxx.spr_u2156__u233C__uFEFF__u2014_()) * 0.8 + 0.5),
                                       255 - (int)((255 - axxxxxx.spr_u2018__u233E__uFEFF__u2014_()) * 0.8 + 0.5)
                                    )
                                 );
                                 break;
                              case 5:
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprpgja(
                                    sprmqja.spr_u2579__u2527_(
                                       axxxxxx.spr_u2589__u233C__uFEFF__u2014_(),
                                       (int)(axxxxxx.spr_u201D__u233E__uFEFF__u2014_() * 0.8 + 0.5),
                                       (int)(axxxxxx.spr_u2156__u233C__uFEFF__u2014_() * 0.8 + 0.5),
                                       (int)(axxxxxx.spr_u2018__u233E__uFEFF__u2014_() * 0.8 + 0.5)
                                    )
                                 );
                                 break;
                              case 6:
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprpgja(
                                    sprmqja.spr_u2579__u2527_(
                                       axxxxxx.spr_u2589__u233C__uFEFF__u2014_(),
                                       (int)(axxxxxx.spr_u201D__u233E__uFEFF__u2014_() * 0.6 + 0.5),
                                       (int)(axxxxxx.spr_u2156__u233C__uFEFF__u2014_() * 0.6 + 0.5),
                                       (int)(axxxxxx.spr_u2018__u233E__uFEFF__u2014_() * 0.6 + 0.5)
                                    )
                                 );
                           }
                        }

                        sprfvja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        label117: {
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
                           if (this.spr_u25A0__u00A7_().spr_u215E__u322E__u20DE_()) {
                              switch (spraiba.spr_u201D_[axxxxxxxxxxxxxxxxxxxxxxx.ordinal()]) {
                                 case 1:
                                 default:
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxx;
                                    axxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxx;
                                    break label117;
                                 case 2:

                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxx;
                                    axxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxx;
                                    break label117;
                                 case 3:
                              }
                           }

                           axxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxx;
                        }

                        sprovja.spr_u2122__u2446__uFEFF__u2014_(
                           axxxxxxxxxxxxxxxxxxx, new sprabba(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, var65)
                        );
                     }
                  } catch (Exception var45) {
                     spraqaa.spr_u232C__u25A4_(var45);
                     break label148;
                  }

                  var74 = a;
                  break label149;
               }

               var74 = a;
            }

            if (var74) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_(ancestors, this);
               sprgeja var47 = new sprgeja(this.spr_u2544__u25A4_(), this.spr_u2031__u25A2_(), this.spr_u2505__u25A2_(), this.spr_u224C__u25A2_());

               label87: {
                  try {
                     sprgeja var48 = this.spr_u2509__u322C__u20DD_(0);
                     float var50 = (float)this.spr_u2505__u25A2_() / this.spr_u2242__u322C__u20DD_();
                     float var51 = (float)this.spr_u224C__u25A2_() / this.spr_u251B__u322C__u20DD_();
                     float var53 = (int)(this.spr_u2544__u25A4_() + var48.spr_u2546__uFEFF__u2014_() * var50);
                     float ax = (int)(this.spr_u2031__u25A2_() + var48.spr_u3181_() * var51);
                     float var55 = (int)(var48.spr_u222B__u00AC_() * var50);
                     float axx = (int)(var48.spr_u2525__uFEFF__u2014_() * var51);
                     var47 = new sprgeja(var53, ax, var55, axx);
                  } catch (Exception var44) {
                     spraqaa.spr_u232C__u25A4_(var44);
                     break label87;
                  }

               }

               if (this.spr_u322B__u20E1__u253E_() != null) {
                  this.spr_u322B__u20E1__u253E_().spr_u2157__u25A2_(var47);
                  this.spr_u322B__u20E1__u253E_().spr_u2531__u25A4_(img, lastTransform, ancestors, rotations, renderingContext);
               }

               sprcpaa var49;
               if (this.spr_u250B__u25A2_() && (var49 = this.spr_uFEFF__u2014__u253F_()) != null) {
                  var49.spr_u2157__u25A2_(var47);
                  var49.spr_u2553__u3180_(img, lastTransform, ancestors, rotations, this, renderingContext);
               }

               ancestors.remove(ancestors.size() - 1);
            }
         }
      }
   }

   @Override
   public sprsuja[] spr_u21A1__u2540_/* $VF was: spr_u21A1__u2540_*/() {
      float a = this.spr_u2505__u25A2_();
      float ax = this.spr_u224C__u25A2_();
      sprgvja[] axx;
      sprsuja[] var10000 = new sprsuja[(axx = ((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u2529__uFEFF__u2014_).length];
      boolean var10002 = true;
      sprsuja[] axxx = var10000;

      int axxxx;
      for (int var7 = axxxx = 0; var7 < axx.length; var7 = axxxx) {
         sprgvja axxxxx = axx[axxxx];
         sprsuja var8;
         int var10001 = axxxx;
         float var10004;
         sprbjba var10005;
         if ((axxxxx.spr_u2546__uFEFF__u2014_() & -2147483648) != 0 && axxxxx.spr_u2546__uFEFF__u2014_() < -1073741824) {
            var10004 = this.spr_u251D__u322F__u20E0_((short)(axxxxx.spr_u2546__uFEFF__u2014_() & 65535), a, ax);
            var10005 = this;
         } else {
            var10004 = axxxxx.spr_u2546__uFEFF__u2014_();
            var10005 = this;
         }

         var10004 /= var10005.spr_u2242__u322C__u20DD_();
         float var10;
         sprbjba var10006;
         if ((axxxxx.spr_u3181_() & -2147483648) != 0 && axxxxx.spr_u3181_() < -1073741824) {
            var10 = this.spr_u251D__u322F__u20E0_((short)(axxxxx.spr_u3181_() & 65535), a, ax);
            var10006 = this;
         } else {
            var10 = axxxxx.spr_u3181_();
            var10006 = this;
         }

         var8 = new sprsuja(var10004, var10 / var10006.spr_u251B__u322C__u20DD_());
         axxxx++;
         axxx[var10001] = var8;
      }

      return axxx;
   }

   @Override
   public sprtbba[] spr_u2018__u253F_/* $VF was: spr_u2018__u253F_*/() {
      return ((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u2513_;
   }

   public boolean spr_u00AE__u322F__u20E0_/* $VF was: spr_u00AE__u322F__u20E0_*/() {
      return this.spr_u251E__u322F__u20E0_() != null;
   }

   @Override
   public void spr_u2555__u25A4_/* $VF was: spr_u2555__u25A4_*/(float width, float height) {
      if (this.spr_u201D_ == null) {
         super.spr_u2555__u25A4_(width, height);
      } else {
         sprphja a;
         super.spr_u2555__u25A4_((a = this.spr_u2508__u322C__u20DD_(width, height)).spr_u222B__u00AC_(), a.spr_u2525__uFEFF__u2014_());
      }
   }

    private /* synthetic */ sprsuja[] spr_u2593__u00A7_() {
        int a;
        sprgvja[] a2 = ((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u2530__uFEFF__u2014_;
        sprsuja[] a3 = new sprsuja[a2.length];
        sprbjba sprbjba2 = this;
        float a4 = sprbjba2.spr_u2505__u25A2_();
        float a5 = sprbjba2.spr_u224C__u25A2_();
        int n = a = 0;
        while (n < a2.length) {
            sprgvja sprzkba2;
            float f;
            sprgvja a6 = a2[a];
            if ((((sprgvja)((Object)a6)).spr_u2546__uFEFF__u2014_() & Integer.MIN_VALUE) != 0 && ((sprgvja)((Object)a6)).spr_u2546__uFEFF__u2014_() < -1073741824) {
                f = this.spr_u251D__u322F__u20E0_((short)(((sprgvja)((Object)a6)).spr_u2546__uFEFF__u2014_() & 0xFFFF), a4, a5);
                sprzkba2 = a6;
            } else {
                f = ((sprgvja)((Object)a6)).spr_u2546__uFEFF__u2014_();
                sprzkba2 = a6;
            }
            a3[a] = new sprsuja(f, (((sprgvja)((Object)sprzkba2)).spr_u3181_() & Integer.MIN_VALUE) != 0 && ((sprgvja)((Object)a6)).spr_u3181_() < -1073741824 ? this.spr_u251D__u322F__u20E0_((short)(((sprgvja)((Object)a6)).spr_u3181_() & 0xFFFF), a4, a5) : (float)((sprgvja)((Object)a6)).spr_u3181_());
            n = ++a;
        }
        return a3;
    }


    private static float spr_u2529__u322F__u20E0_(float arg0, float arg1) {
      double recoveredValue0 = (double)(arg1);
      double recoveredValue1 = (double)(arg0);
      double recoveredValue2 = java.lang.Math.atan2((double)(recoveredValue0), (double)(recoveredValue1));
      double recoveredValue3 = com.spire.presentation.packages.spryxp.spr_u258B__u2523_((double)(recoveredValue2));
      float recoveredValue4 = (float)(recoveredValue3);
      float recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue4 < 0.0F ? -1 : recoveredValue4 == 0.0F ? 0 : 1);
      if (recoveredValue6 >= 0) {
         return (float)(recoveredValue5);
      } else {
         float recoveredValue7 = (recoveredValue5 + 360.0F);
         float recoveredValue8 = recoveredValue7;
         return (float)(recoveredValue8);
      }
   }


    private /* synthetic */ float spr_u251D__u322F__u20E0_(short index, float width, float height) {
        byte a = 0;
        byte[] byArray = new byte[1];
        byArray[0] = a;
        byte[] a2 = byArray;
        float a3 = this.spr_u251E__u322F__u20E0_().spr_u2586__u322C__u20DD_(index, this.spr_u201D_, a2);
        a = byArray[0];
        if (width > height) {
            float a4 = height / width;
            if ((a & 0xFF & (sprihba.spr_u2020_.spr_u2540_() & 0xFF)) != 0) {
                a3 = (a & 0xFF & (sprihba.spr_u2026_.spr_u2540_() & 0xFF)) == 0 ? (a3 *= a4) : (a3 - 10800.0f) * a4 + 10800.0f;
            } else if ((a & 0xFF & (sprihba.spr_u2026_.spr_u2540_() & 0xFF)) != 0) {
                a3 = (float)this.spr_u2242__u322C__u20DD_() - ((float)this.spr_u2242__u322C__u20DD_() - a3) * a4;
            }
        } else {
            float a5 = width / height;
            if ((a & 0xFF & (sprihba.spr_u201C_.spr_u2540_() & 0xFF)) != 0) {
                float f = a3;
                if ((a & 0xFF & (sprihba.spr_u2018_.spr_u2540_() & 0xFF)) == 0) {
                    a3 = f * a5;
                    return a3;
                }
                a3 = (f - 10800.0f) * a5 + 10800.0f;
                return a3;
            }
            if ((a & 0xFF & (sprihba.spr_u2018_.spr_u2540_() & 0xFF)) != 0) {
                a3 = (float)this.spr_u251B__u322C__u20DD_() - ((float)this.spr_u251B__u322C__u20DD_() - a3) * a5;
            }
        }
        return a3;
    }


    private /* synthetic */ int spr_u2242__u322C__u20DD_() {
        int a = ((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u2447__uFEFF__u2014_;
        if ((((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u2447__uFEFF__u2014_ & Integer.MIN_VALUE) != 0 && a < -1073741824) {
            sprbjba sprbjba2 = this;
            return (int)sprbjba2.spr_u251D__u322F__u20E0_((short)(a & 0xFFFF), this.spr_u2505__u25A2_(), sprbjba2.spr_u224C__u25A2_());
        }
        return (int)a;
    }


    private com.spire.presentation.packages.sprphja spr_u2508__u322C__u20DD_(float arg0, float arg1) {
      com.spire.presentation.packages.sprzkba recoveredValue0 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u251E__u322F__u20E0_();
      com.spire.presentation.packages.sprgcba[] recoveredValue1 = ((com.spire.presentation.packages.sprraba)(recoveredValue0)).spr_u2500__uFEFF__u2014_;
      com.spire.presentation.packages.sprgcba recoveredValue2 = recoveredValue1[0];
      com.spire.presentation.packages.sprgvja recoveredValue3 = ((com.spire.presentation.packages.sprgcba)(recoveredValue2)).spr_u201D_;
      com.spire.presentation.packages.sprgvja recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprzkba recoveredValue5 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u251E__u322F__u20E0_();
      com.spire.presentation.packages.sprgcba[] recoveredValue6 = ((com.spire.presentation.packages.sprraba)(recoveredValue5)).spr_u2500__uFEFF__u2014_;
      com.spire.presentation.packages.sprgcba recoveredValue7 = recoveredValue6[0];
      com.spire.presentation.packages.sprgvja recoveredValue8 = ((com.spire.presentation.packages.sprgcba)(recoveredValue7)).spr_u2031_;
      com.spire.presentation.packages.sprgvja recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u2505__u25A2_();
      float recoveredValue11 = (float)(recoveredValue10);
      float recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u224C__u25A2_();
      float recoveredValue14 = (float)(recoveredValue13);
      float recoveredValue15 = recoveredValue14;
      int recoveredValue16 = this.spr_u2242__u322C__u20DD_();
      int recoveredValue17 = recoveredValue16;
      int recoveredValue18 = this.spr_u251B__u322C__u20DD_();
      int recoveredValue19 = recoveredValue18;
      int recoveredValue20 = 0;
      int recoveredValue21 = 0;
      int recoveredValue22 = 0;
      int recoveredValue23 = 0;
      byte[] recoveredValue24 = new byte[1];
      recoveredValue24[0] = (byte)(recoveredValue20);
      byte[] recoveredValue25 = recoveredValue24;
      int recoveredValue26 = ((com.spire.presentation.packages.sprgvja)(recoveredValue4)).spr_u2546__uFEFF__u2014_();
      int recoveredValue27 = (recoveredValue26 & -2147483648);
      float recoveredValue43;
      joinrecoveredValue28: {
if (recoveredValue27 == 0) {
         int recoveredValue29 = ((com.spire.presentation.packages.sprgvja)(recoveredValue4)).spr_u2546__uFEFF__u2014_();
         float recoveredValue30 = (float)(recoveredValue29);
         recoveredValue43 = (float)(recoveredValue30);
         break joinrecoveredValue28;
      } else {
         int recoveredValue32 = ((com.spire.presentation.packages.sprgvja)(recoveredValue4)).spr_u2546__uFEFF__u2014_();
         if (recoveredValue32 >= -1073741824) {
            int recoveredValue33 = ((com.spire.presentation.packages.sprgvja)(recoveredValue4)).spr_u2546__uFEFF__u2014_();
            float recoveredValue34 = (float)(recoveredValue33);
            recoveredValue43 = (float)(recoveredValue34);
            break joinrecoveredValue28;
         } else {
            com.spire.presentation.packages.sprzkba recoveredValue36 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u251E__u322F__u20E0_();
            int recoveredValue37 = ((com.spire.presentation.packages.sprgvja)(recoveredValue4)).spr_u2546__uFEFF__u2014_();
            int recoveredValue38 = (recoveredValue37 & 65535);
            short recoveredValue39 = (short)(recoveredValue38);
            int[] recoveredValue40 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u201D_;
            float recoveredValue41 = ((com.spire.presentation.packages.sprzkba)(recoveredValue36)).spr_u2586__u322C__u20DD_((short)(recoveredValue39), (int[])(recoveredValue40), (byte[])(recoveredValue25));
            recoveredValue43 = (float)(recoveredValue41);
            break joinrecoveredValue28;
         }
      }
      }
      float recoveredValue44 = recoveredValue43;
      byte recoveredValue45 = recoveredValue25[0];
      byte recoveredValue46 = recoveredValue45;
      byte[] recoveredValue47 = new byte[1];
      recoveredValue47[0] = (byte)(recoveredValue21);
      byte[] recoveredValue48 = recoveredValue47;
      int recoveredValue49 = ((com.spire.presentation.packages.sprgvja)(recoveredValue4)).spr_u3181_();
      int recoveredValue50 = (recoveredValue49 & -2147483648);
      float recoveredValue66;
      joinrecoveredValue51: {
if (recoveredValue50 == 0) {
         int recoveredValue52 = ((com.spire.presentation.packages.sprgvja)(recoveredValue4)).spr_u3181_();
         float recoveredValue53 = (float)(recoveredValue52);
         recoveredValue66 = (float)(recoveredValue53);
         break joinrecoveredValue51;
      } else {
         int recoveredValue55 = ((com.spire.presentation.packages.sprgvja)(recoveredValue4)).spr_u3181_();
         if (recoveredValue55 >= -1073741824) {
            int recoveredValue56 = ((com.spire.presentation.packages.sprgvja)(recoveredValue4)).spr_u3181_();
            float recoveredValue57 = (float)(recoveredValue56);
            recoveredValue66 = (float)(recoveredValue57);
            break joinrecoveredValue51;
         } else {
            com.spire.presentation.packages.sprzkba recoveredValue59 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u251E__u322F__u20E0_();
            int recoveredValue60 = ((com.spire.presentation.packages.sprgvja)(recoveredValue4)).spr_u3181_();
            int recoveredValue61 = (recoveredValue60 & 65535);
            short recoveredValue62 = (short)(recoveredValue61);
            int[] recoveredValue63 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u201D_;
            float recoveredValue64 = ((com.spire.presentation.packages.sprzkba)(recoveredValue59)).spr_u2586__u322C__u20DD_((short)(recoveredValue62), (int[])(recoveredValue63), (byte[])(recoveredValue48));
            recoveredValue66 = (float)(recoveredValue64);
            break joinrecoveredValue51;
         }
      }
      }
      float recoveredValue67 = recoveredValue66;
      byte recoveredValue68 = recoveredValue48[0];
      byte recoveredValue69 = recoveredValue68;
      byte[] recoveredValue70 = new byte[1];
      recoveredValue70[0] = (byte)(recoveredValue22);
      byte[] recoveredValue71 = recoveredValue70;
      int recoveredValue72 = ((com.spire.presentation.packages.sprgvja)(recoveredValue9)).spr_u2546__uFEFF__u2014_();
      int recoveredValue73 = (recoveredValue72 & -2147483648);
      float recoveredValue89;
      joinrecoveredValue74: {
if (recoveredValue73 == 0) {
         int recoveredValue75 = ((com.spire.presentation.packages.sprgvja)(recoveredValue9)).spr_u2546__uFEFF__u2014_();
         float recoveredValue76 = (float)(recoveredValue75);
         recoveredValue89 = (float)(recoveredValue76);
         break joinrecoveredValue74;
      } else {
         int recoveredValue78 = ((com.spire.presentation.packages.sprgvja)(recoveredValue9)).spr_u2546__uFEFF__u2014_();
         if (recoveredValue78 >= -1073741824) {
            int recoveredValue79 = ((com.spire.presentation.packages.sprgvja)(recoveredValue9)).spr_u2546__uFEFF__u2014_();
            float recoveredValue80 = (float)(recoveredValue79);
            recoveredValue89 = (float)(recoveredValue80);
            break joinrecoveredValue74;
         } else {
            com.spire.presentation.packages.sprzkba recoveredValue82 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u251E__u322F__u20E0_();
            int recoveredValue83 = ((com.spire.presentation.packages.sprgvja)(recoveredValue9)).spr_u2546__uFEFF__u2014_();
            int recoveredValue84 = (recoveredValue83 & 65535);
            short recoveredValue85 = (short)(recoveredValue84);
            int[] recoveredValue86 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u201D_;
            float recoveredValue87 = ((com.spire.presentation.packages.sprzkba)(recoveredValue82)).spr_u2586__u322C__u20DD_((short)(recoveredValue85), (int[])(recoveredValue86), (byte[])(recoveredValue71));
            recoveredValue89 = (float)(recoveredValue87);
            break joinrecoveredValue74;
         }
      }
      }
      float recoveredValue90 = recoveredValue89;
      byte recoveredValue91 = recoveredValue71[0];
      byte recoveredValue92 = recoveredValue91;
      byte[] recoveredValue93 = new byte[1];
      recoveredValue93[0] = (byte)(recoveredValue23);
      byte[] recoveredValue94 = recoveredValue93;
      int recoveredValue95 = ((com.spire.presentation.packages.sprgvja)(recoveredValue9)).spr_u3181_();
      int recoveredValue96 = (recoveredValue95 & -2147483648);
      float recoveredValue112;
      joinrecoveredValue97: {
if (recoveredValue96 == 0) {
         int recoveredValue98 = ((com.spire.presentation.packages.sprgvja)(recoveredValue9)).spr_u3181_();
         float recoveredValue99 = (float)(recoveredValue98);
         recoveredValue112 = (float)(recoveredValue99);
         break joinrecoveredValue97;
      } else {
         int recoveredValue101 = ((com.spire.presentation.packages.sprgvja)(recoveredValue9)).spr_u3181_();
         if (recoveredValue101 >= -1073741824) {
            int recoveredValue102 = ((com.spire.presentation.packages.sprgvja)(recoveredValue9)).spr_u3181_();
            float recoveredValue103 = (float)(recoveredValue102);
            recoveredValue112 = (float)(recoveredValue103);
            break joinrecoveredValue97;
         } else {
            com.spire.presentation.packages.sprzkba recoveredValue105 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u251E__u322F__u20E0_();
            int recoveredValue106 = ((com.spire.presentation.packages.sprgvja)(recoveredValue9)).spr_u3181_();
            int recoveredValue107 = (recoveredValue106 & 65535);
            short recoveredValue108 = (short)(recoveredValue107);
            int[] recoveredValue109 = ((com.spire.presentation.packages.sprbjba)(this)).spr_u201D_;
            float recoveredValue110 = ((com.spire.presentation.packages.sprzkba)(recoveredValue105)).spr_u2586__u322C__u20DD_((short)(recoveredValue108), (int[])(recoveredValue109), (byte[])(recoveredValue94));
            recoveredValue112 = (float)(recoveredValue110);
            break joinrecoveredValue97;
         }
      }
      }
      float recoveredValue113 = recoveredValue112;
      byte recoveredValue114 = recoveredValue94[0];
      byte recoveredValue115 = recoveredValue114;
      int recoveredValue116 = (recoveredValue46 & 255);
      int recoveredValue117 = (recoveredValue69 & 255);
      int recoveredValue118 = (recoveredValue116 | recoveredValue117);
      int recoveredValue119 = (recoveredValue92 & 255);
      int recoveredValue120 = (recoveredValue118 | recoveredValue119);
      int recoveredValue121 = (recoveredValue115 & 255);
      int recoveredValue122 = (recoveredValue120 | recoveredValue121);
      if (!(recoveredValue122 != 0)) {
         com.spire.presentation.packages.sprphja recoveredValue132 = new com.spire.presentation.packages.sprphja((float)(((((arg0 * ((float)(recoveredValue17)))) / ((recoveredValue90 - recoveredValue44))))), (float)(((((arg1 * ((float)(recoveredValue19)))) / ((recoveredValue113 - recoveredValue67))))));
         return (com.spire.presentation.packages.sprphja)(recoveredValue132);
      }
      int recoveredValue133 = (arg0 < 1.0F ? -1 : arg0 == 1.0F ? 0 : 1);
      float recoveredValue138;
      joinrecoveredValue134: {
if (recoveredValue133 >= 0) {
         recoveredValue138 = (float)(arg0);
         break joinrecoveredValue134;
      } else {
         float recoveredValue136 = 1.0F;
         recoveredValue138 = (float)(recoveredValue136);
         break joinrecoveredValue134;
      }
      }
      int recoveredValue139 = (arg1 < 1.0F ? -1 : arg1 == 1.0F ? 0 : 1);
      float recoveredValue144;
      joinrecoveredValue140: {
if (recoveredValue139 >= 0) {
         recoveredValue144 = (float)(arg1);
         break joinrecoveredValue140;
      } else {
         float recoveredValue142 = 1.0F;
         recoveredValue144 = (float)(recoveredValue142);
         break joinrecoveredValue140;
      }
      }
      int recoveredValue145 = (recoveredValue12 < 1.0F ? -1 : recoveredValue12 == 1.0F ? 0 : 1);
      float recoveredValue150;
      joinrecoveredValue146: {
if (recoveredValue145 >= 0) {
         recoveredValue150 = (float)(recoveredValue12);
         break joinrecoveredValue146;
      } else {
         float recoveredValue148 = 1.0F;
         recoveredValue150 = (float)(recoveredValue148);
         break joinrecoveredValue146;
      }
      }
      int recoveredValue151 = (recoveredValue15 < 1.0F ? -1 : recoveredValue15 == 1.0F ? 0 : 1);
      float recoveredValue156;
      joinrecoveredValue152: {
if (recoveredValue151 >= 0) {
         recoveredValue156 = (float)(recoveredValue15);
         break joinrecoveredValue152;
      } else {
         float recoveredValue154 = 1.0F;
         recoveredValue156 = (float)(recoveredValue154);
         break joinrecoveredValue152;
      }
      }
      double recoveredValue157 = (double)(recoveredValue138);
      double recoveredValue158 = (double)(recoveredValue144);
      double recoveredValue159 = (recoveredValue157 / recoveredValue158);
      double recoveredValue160 = recoveredValue159;
      double recoveredValue161 = 1.0D;
      float recoveredValue162 = com.spire.presentation.packages.sprbjba.spr_u3004__u322C__u20DD_((float)(recoveredValue44), (byte)(recoveredValue46), (float)(recoveredValue150), (float)(recoveredValue156), (int)(recoveredValue17), (int)(recoveredValue19));
      float recoveredValue163 = (float)(recoveredValue17);
      float recoveredValue164 = (recoveredValue162 / recoveredValue163);
      float recoveredValue165 = (recoveredValue164 * recoveredValue150);
      float recoveredValue166 = recoveredValue165;
      float recoveredValue167 = com.spire.presentation.packages.sprbjba.spr_u3004__u322C__u20DD_((float)(recoveredValue67), (byte)(recoveredValue69), (float)(recoveredValue150), (float)(recoveredValue156), (int)(recoveredValue17), (int)(recoveredValue19));
      float recoveredValue168 = (float)(recoveredValue19);
      float recoveredValue169 = (recoveredValue167 / recoveredValue168);
      float recoveredValue170 = (recoveredValue169 * recoveredValue156);
      float recoveredValue171 = recoveredValue170;
      float recoveredValue172 = com.spire.presentation.packages.sprbjba.spr_u3004__u322C__u20DD_((float)(recoveredValue90), (byte)(recoveredValue92), (float)(recoveredValue150), (float)(recoveredValue156), (int)(recoveredValue17), (int)(recoveredValue19));
      float recoveredValue173 = (float)(recoveredValue17);
      float recoveredValue174 = (recoveredValue172 / recoveredValue173);
      float recoveredValue175 = (recoveredValue174 * recoveredValue150);
      float recoveredValue176 = recoveredValue175;
      float recoveredValue177 = com.spire.presentation.packages.sprbjba.spr_u3004__u322C__u20DD_((float)(recoveredValue113), (byte)(recoveredValue115), (float)(recoveredValue150), (float)(recoveredValue156), (int)(recoveredValue17), (int)(recoveredValue19));
      float recoveredValue178 = (float)(recoveredValue19);
      float recoveredValue179 = (recoveredValue177 / recoveredValue178);
      float recoveredValue180 = (recoveredValue179 * recoveredValue156);
      float recoveredValue181 = recoveredValue180;
      double recoveredValue182 = (double)(recoveredValue176);
      double recoveredValue183 = (double)(recoveredValue166);
      double recoveredValue184 = (recoveredValue182 - recoveredValue183);
      float recoveredValue185 = (recoveredValue181 - recoveredValue171);
      double recoveredValue186 = (double)(recoveredValue185);
      double recoveredValue187 = (recoveredValue184 / recoveredValue186);
      double recoveredValue188 = recoveredValue187;
      double recoveredValue189 = (recoveredValue160 / recoveredValue188);
      double recoveredValue190 = recoveredValue189;
      double recoveredValue191 = (recoveredValue189 * recoveredValue189);
      double recoveredValue192 = recoveredValue191;
      float recoveredValue193 = (float)(recoveredValue166);
      float recoveredValue194 = (float)(recoveredValue171);
      float recoveredValue195 = (float)(recoveredValue176);
      float recoveredValue196 = (float)(recoveredValue181);
      double recoveredValue197 = (double)(recoveredValue161);
      double recoveredValue198 = (double)(recoveredValue188);
      double recoveredValue199 = (double)(recoveredValue192);
      float recoveredValue200 = (float)(recoveredValue150);
      looprecoveredValue201: while (true) {
         double recoveredValue202 = (double)(recoveredValue200);
         double recoveredValue203 = (recoveredValue202 * recoveredValue197);
         float recoveredValue204 = (float)(recoveredValue203);
         float recoveredValue205 = recoveredValue204;
         double recoveredValue206 = (double)(recoveredValue156);
         double recoveredValue207 = (recoveredValue206 / recoveredValue197);
         float recoveredValue208 = (float)(recoveredValue207);
         float recoveredValue209 = recoveredValue208;
         float recoveredValue210 = com.spire.presentation.packages.sprbjba.spr_u3004__u322C__u20DD_((float)(recoveredValue44), (byte)(recoveredValue46), (float)(recoveredValue205), (float)(recoveredValue209), (int)(recoveredValue17), (int)(recoveredValue19));
         float recoveredValue211 = (float)(recoveredValue17);
         float recoveredValue212 = (recoveredValue210 / recoveredValue211);
         float recoveredValue213 = (recoveredValue212 * recoveredValue205);
         float recoveredValue214 = recoveredValue213;
         float recoveredValue215 = com.spire.presentation.packages.sprbjba.spr_u3004__u322C__u20DD_((float)(recoveredValue67), (byte)(recoveredValue69), (float)(recoveredValue205), (float)(recoveredValue209), (int)(recoveredValue17), (int)(recoveredValue19));
         float recoveredValue216 = (float)(recoveredValue19);
         float recoveredValue217 = (recoveredValue215 / recoveredValue216);
         float recoveredValue218 = (recoveredValue217 * recoveredValue209);
         float recoveredValue219 = recoveredValue218;
         float recoveredValue220 = com.spire.presentation.packages.sprbjba.spr_u3004__u322C__u20DD_((float)(recoveredValue90), (byte)(recoveredValue92), (float)(recoveredValue205), (float)(recoveredValue209), (int)(recoveredValue17), (int)(recoveredValue19));
         float recoveredValue221 = (float)(recoveredValue17);
         float recoveredValue222 = (recoveredValue220 / recoveredValue221);
         float recoveredValue223 = (recoveredValue222 * recoveredValue205);
         float recoveredValue224 = recoveredValue223;
         float recoveredValue225 = com.spire.presentation.packages.sprbjba.spr_u3004__u322C__u20DD_((float)(recoveredValue113), (byte)(recoveredValue115), (float)(recoveredValue205), (float)(recoveredValue209), (int)(recoveredValue17), (int)(recoveredValue19));
         float recoveredValue226 = (float)(recoveredValue19);
         float recoveredValue227 = (recoveredValue225 / recoveredValue226);
         float recoveredValue228 = (recoveredValue227 * recoveredValue209);
         float recoveredValue229 = recoveredValue228;
         double recoveredValue230 = (double)(recoveredValue224);
         double recoveredValue231 = (double)(recoveredValue214);
         double recoveredValue232 = (recoveredValue230 - recoveredValue231);
         float recoveredValue233 = (recoveredValue229 - recoveredValue219);
         double recoveredValue234 = (double)(recoveredValue233);
         double recoveredValue235 = (recoveredValue232 / recoveredValue234);
         double recoveredValue236 = recoveredValue235;
         double recoveredValue237 = (recoveredValue235 - recoveredValue160);
         double recoveredValue238 = java.lang.Math.abs((double)(recoveredValue237));
         int recoveredValue239 = (recoveredValue238 < 0.0001D ? -1 : recoveredValue238 == 0.0001D ? 0 : 1);
         if (!(recoveredValue239 >= 0)) {
            float recoveredValue240 = (recoveredValue224 - recoveredValue214);
            float recoveredValue241 = (recoveredValue138 / recoveredValue240);
            float recoveredValue242 = recoveredValue241;
            com.spire.presentation.packages.sprphja recoveredValue246 = new com.spire.presentation.packages.sprphja((float)(((recoveredValue205 * recoveredValue242))), (float)(((recoveredValue209 * recoveredValue242))));
            return (com.spire.presentation.packages.sprphja)(recoveredValue246);
         }
         int recoveredValue247 = (recoveredValue236 < recoveredValue160 ? -1 : recoveredValue236 == recoveredValue160 ? 0 : 1);
         double recoveredValue270;
         joinrecoveredValue248: {
   if (recoveredValue247 >= 0) {
            int recoveredValue249 = (recoveredValue236 > recoveredValue160 ? 1 : recoveredValue236 == recoveredValue160 ? 0 : -1);
            if (recoveredValue249 <= 0) {
               recoveredValue270 = (double)(recoveredValue199);
               break joinrecoveredValue248;
            } else {
               int recoveredValue251 = (recoveredValue198 < recoveredValue160 ? -1 : recoveredValue198 == recoveredValue160 ? 0 : 1);
               if (recoveredValue251 >= 0) {
                  recoveredValue270 = (double)(recoveredValue199);
                  break joinrecoveredValue248;
               } else {
                  double recoveredValue253 = java.lang.Math.sqrt((double)(recoveredValue199));
                  double recoveredValue254 = (1.0D / recoveredValue253);
                  double recoveredValue255 = recoveredValue254;
                  recoveredValue270 = (double)(recoveredValue255);
                  break joinrecoveredValue248;
               }
            }
         } else {
            int recoveredValue257 = (recoveredValue198 > recoveredValue160 ? 1 : recoveredValue198 == recoveredValue160 ? 0 : -1);
            if (recoveredValue257 > 0) {
               double recoveredValue258 = java.lang.Math.sqrt((double)(recoveredValue199));
               double recoveredValue259 = (1.0D / recoveredValue258);
               double recoveredValue260 = recoveredValue259;
               recoveredValue270 = (double)(recoveredValue260);
               break joinrecoveredValue248;
            } else {
               int recoveredValue262 = (recoveredValue236 > recoveredValue160 ? 1 : recoveredValue236 == recoveredValue160 ? 0 : -1);
               if (recoveredValue262 <= 0) {
                  recoveredValue270 = (double)(recoveredValue199);
                  break joinrecoveredValue248;
               } else {
                  int recoveredValue264 = (recoveredValue198 < recoveredValue160 ? -1 : recoveredValue198 == recoveredValue160 ? 0 : 1);
                  if (recoveredValue264 >= 0) {
                     recoveredValue270 = (double)(recoveredValue199);
                     break joinrecoveredValue248;
                  } else {
                     double recoveredValue266 = java.lang.Math.sqrt((double)(recoveredValue199));
                     double recoveredValue267 = (1.0D / recoveredValue266);
                     double recoveredValue268 = recoveredValue267;
                     recoveredValue270 = (double)(recoveredValue268);
                     break joinrecoveredValue248;
                  }
               }
            }
         }
         }
         double recoveredValue271 = recoveredValue236;
         double recoveredValue272 = (recoveredValue197 * recoveredValue270);
         double recoveredValue273 = recoveredValue272;
         float recoveredValue274 = (float)(recoveredValue214);
         float recoveredValue275 = (float)(recoveredValue219);
         float recoveredValue276 = (float)(recoveredValue224);
         float recoveredValue277 = (float)(recoveredValue229);
         double recoveredValue278 = (double)(recoveredValue273);
         double recoveredValue279 = (double)(recoveredValue271);
         double recoveredValue280 = (double)(recoveredValue270);
         float recoveredValue281 = (float)(recoveredValue150);
         recoveredValue193 = recoveredValue274;
         recoveredValue194 = recoveredValue275;
         recoveredValue195 = recoveredValue276;
         recoveredValue196 = recoveredValue277;
         recoveredValue197 = recoveredValue278;
         recoveredValue198 = recoveredValue279;
         recoveredValue199 = recoveredValue280;
         recoveredValue200 = recoveredValue281;
         continue looprecoveredValue201;
      }
   }


    private /* synthetic */ int spr_u251B__u322C__u20DD_() {
        int a = ((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u2503__uFEFF__u2014_;
        if ((((sprraba)this.spr_u251E__u322F__u20E0_()).spr_u2503__uFEFF__u2014_ & Integer.MIN_VALUE) != 0 && a < -1073741824) {
            sprbjba sprbjba2 = this;
            return (int)sprbjba2.spr_u251D__u322F__u20E0_((short)(a & 0xFFFF), this.spr_u2505__u25A2_(), sprbjba2.spr_u224C__u25A2_());
        }
        return (int)a;
    }


    private /* synthetic */ sprgeja spr_u2509__u322C__u20DD_(int index) {
        float f;
        float f2;
        float f3;
        float f4;
        float a;
        sprbjba sprbjba2 = this;
        sprgvja a2 = sprbjba2.spr_u251E__u322F__u20E0_().spr_u2500__uFEFF__u2014_[index].spr_u201D_;
        sprgvja a3 = sprbjba2.spr_u251E__u322F__u20E0_().spr_u2500__uFEFF__u2014_[index].spr_u2031_;
        float a4 = sprbjba2.spr_u2505__u25A2_();
        float a5 = sprbjba2.spr_u224C__u25A2_();
        float a6 = (a2.spr_u2546__uFEFF__u2014_() & Integer.MIN_VALUE) != 0 && a2.spr_u2546__uFEFF__u2014_() < -1073741824 ? this.spr_u251D__u322F__u20E0_((short)(a2.spr_u2546__uFEFF__u2014_() & 0xFFFF), a4, a5) : (float)a2.spr_u2546__uFEFF__u2014_();
        float f5 = a = (a2.spr_u3181_() & Integer.MIN_VALUE) != 0 && a2.spr_u3181_() < -1073741824 ? this.spr_u251D__u322F__u20E0_((short)(a2.spr_u3181_() & 0xFFFF), a4, a5) : (float)a2.spr_u3181_();
        if ((a3.spr_u2546__uFEFF__u2014_() & Integer.MIN_VALUE) != 0 && a3.spr_u2546__uFEFF__u2014_() < -1073741824) {
            f4 = this.spr_u251D__u322F__u20E0_((short)(a3.spr_u2546__uFEFF__u2014_() & 0xFFFF), a4, a5);
            f3 = a6;
        } else {
            f4 = a3.spr_u2546__uFEFF__u2014_();
            f3 = a6;
        }
        float a7 = f4 - f3;
        if ((a3.spr_u3181_() & Integer.MIN_VALUE) != 0 && a3.spr_u3181_() < -1073741824) {
            f2 = this.spr_u251D__u322F__u20E0_((short)(a3.spr_u3181_() & 0xFFFF), a4, a5);
            f = a;
        } else {
            f2 = a3.spr_u3181_();
            f = a;
        }
        float a8 = f2 - f;
        return new sprgeja(a6, a, a7, a8);
    }


    private void spr_u232B__u322F__u20E0_(com.spire.presentation.packages.sprsuja[] arg0) {
      com.spire.presentation.packages.sprmbba recoveredValue0 = ((com.spire.presentation.packages.sprbjba)(this)).spr_uFE3C__u253E_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprmbba)(recoveredValue0)).spr_u2534_((int)(0));
      int recoveredValue2 = (recoveredValue1 / 65536);
      int recoveredValue3 = (recoveredValue2 % 360);
      float recoveredValue4 = (float)(recoveredValue3);
      float recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprmbba recoveredValue6 = ((com.spire.presentation.packages.sprbjba)(this)).spr_uFE3C__u253E_();
      int recoveredValue7 = ((com.spire.presentation.packages.sprmbba)(recoveredValue6)).spr_u2534_((int)(1));
      int recoveredValue8 = (recoveredValue7 / 65536);
      int recoveredValue9 = (recoveredValue8 % 360);
      float recoveredValue10 = (float)(recoveredValue9);
      float recoveredValue11 = recoveredValue10;
      int recoveredValue12 = (recoveredValue5 < 0.0F ? -1 : recoveredValue5 == 0.0F ? 0 : 1);
      float recoveredValue18;
      joinrecoveredValue13: {
if (recoveredValue12 >= 0) {
         recoveredValue18 = (float)(recoveredValue5);
         break joinrecoveredValue13;
      } else {
         float recoveredValue15 = (recoveredValue5 + 360.0F);
         float recoveredValue16 = recoveredValue15;
         recoveredValue18 = (float)(recoveredValue16);
         break joinrecoveredValue13;
      }
      }
      int recoveredValue19 = (recoveredValue11 < 0.0F ? -1 : recoveredValue11 == 0.0F ? 0 : 1);
      float recoveredValue25;
      joinrecoveredValue20: {
if (recoveredValue19 >= 0) {
         recoveredValue25 = (float)(recoveredValue11);
         break joinrecoveredValue20;
      } else {
         float recoveredValue22 = (recoveredValue11 + 360.0F);
         float recoveredValue23 = recoveredValue22;
         recoveredValue25 = (float)(recoveredValue23);
         break joinrecoveredValue20;
      }
      }
      int recoveredValue26 = (recoveredValue18 < recoveredValue25 ? -1 : recoveredValue18 == recoveredValue25 ? 0 : 1);
      float recoveredValue150;
      float recoveredValue151;
      float recoveredValue152;
      float recoveredValue153;
      float recoveredValue154;
      joinrecoveredValue27: {
if (recoveredValue26 >= 0) {
         int recoveredValue28 = (recoveredValue18 < 270.0F ? -1 : recoveredValue18 == 270.0F ? 0 : 1);
         float recoveredValue43;
         joinrecoveredValue29: {
   if (recoveredValue28 < 0) {
            com.spire.presentation.packages.sprsuja recoveredValue30 = arg0[0];
            float recoveredValue31 = ((com.spire.presentation.packages.sprsuja)(recoveredValue30)).spr_u3181_();
            recoveredValue43 = (float)(recoveredValue31);
            break joinrecoveredValue29;
         } else {
            int recoveredValue33 = (recoveredValue25 > 270.0F ? 1 : recoveredValue25 == 270.0F ? 0 : -1);
            if (recoveredValue33 <= 0) {
               com.spire.presentation.packages.sprsuja recoveredValue34 = arg0[2];
               float recoveredValue35 = ((com.spire.presentation.packages.sprsuja)(recoveredValue34)).spr_u3181_();
               com.spire.presentation.packages.sprsuja recoveredValue36 = arg0[3];
               float recoveredValue37 = ((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_();
               float recoveredValue38 = java.lang.Math.min((float)(recoveredValue35), (float)(recoveredValue37));
               recoveredValue43 = (float)(recoveredValue38);
               break joinrecoveredValue29;
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue40 = arg0[0];
               float recoveredValue41 = ((com.spire.presentation.packages.sprsuja)(recoveredValue40)).spr_u3181_();
               recoveredValue43 = (float)(recoveredValue41);
               break joinrecoveredValue29;
            }
         }
         }
         float recoveredValue44 = recoveredValue43;
         int recoveredValue45 = (recoveredValue18 < 180.0F ? -1 : recoveredValue18 == 180.0F ? 0 : 1);
         float recoveredValue60;
         joinrecoveredValue46: {
   if (recoveredValue45 < 0) {
            com.spire.presentation.packages.sprsuja recoveredValue47 = arg0[0];
            float recoveredValue48 = ((com.spire.presentation.packages.sprsuja)(recoveredValue47)).spr_u2546__uFEFF__u2014_();
            recoveredValue60 = (float)(recoveredValue48);
            break joinrecoveredValue46;
         } else {
            int recoveredValue50 = (recoveredValue25 > 180.0F ? 1 : recoveredValue25 == 180.0F ? 0 : -1);
            if (recoveredValue50 <= 0) {
               com.spire.presentation.packages.sprsuja recoveredValue51 = arg0[2];
               float recoveredValue52 = ((com.spire.presentation.packages.sprsuja)(recoveredValue51)).spr_u2546__uFEFF__u2014_();
               com.spire.presentation.packages.sprsuja recoveredValue53 = arg0[3];
               float recoveredValue54 = ((com.spire.presentation.packages.sprsuja)(recoveredValue53)).spr_u2546__uFEFF__u2014_();
               float recoveredValue55 = java.lang.Math.min((float)(recoveredValue52), (float)(recoveredValue54));
               recoveredValue60 = (float)(recoveredValue55);
               break joinrecoveredValue46;
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue57 = arg0[0];
               float recoveredValue58 = ((com.spire.presentation.packages.sprsuja)(recoveredValue57)).spr_u2546__uFEFF__u2014_();
               recoveredValue60 = (float)(recoveredValue58);
               break joinrecoveredValue46;
            }
         }
         }
         float recoveredValue61 = recoveredValue60;
         int recoveredValue62 = (recoveredValue18 < 90.0F ? -1 : recoveredValue18 == 90.0F ? 0 : 1);
         float recoveredValue77;
         joinrecoveredValue63: {
   if (recoveredValue62 < 0) {
            com.spire.presentation.packages.sprsuja recoveredValue64 = arg0[1];
            float recoveredValue65 = ((com.spire.presentation.packages.sprsuja)(recoveredValue64)).spr_u3181_();
            recoveredValue77 = (float)(recoveredValue65);
            break joinrecoveredValue63;
         } else {
            int recoveredValue67 = (recoveredValue25 > 90.0F ? 1 : recoveredValue25 == 90.0F ? 0 : -1);
            if (recoveredValue67 <= 0) {
               com.spire.presentation.packages.sprsuja recoveredValue68 = arg0[2];
               float recoveredValue69 = ((com.spire.presentation.packages.sprsuja)(recoveredValue68)).spr_u3181_();
               com.spire.presentation.packages.sprsuja recoveredValue70 = arg0[3];
               float recoveredValue71 = ((com.spire.presentation.packages.sprsuja)(recoveredValue70)).spr_u3181_();
               float recoveredValue72 = java.lang.Math.max((float)(recoveredValue69), (float)(recoveredValue71));
               recoveredValue77 = (float)(recoveredValue72);
               break joinrecoveredValue63;
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue74 = arg0[1];
               float recoveredValue75 = ((com.spire.presentation.packages.sprsuja)(recoveredValue74)).spr_u3181_();
               recoveredValue77 = (float)(recoveredValue75);
               break joinrecoveredValue63;
            }
         }
         }
         float recoveredValue78 = recoveredValue77;
         com.spire.presentation.packages.sprsuja recoveredValue79 = arg0[1];
         float recoveredValue80 = ((com.spire.presentation.packages.sprsuja)(recoveredValue79)).spr_u2546__uFEFF__u2014_();
         float recoveredValue81 = recoveredValue80;
         recoveredValue150 = (float)(recoveredValue44);
recoveredValue151 = (float)(recoveredValue61);
recoveredValue152 = (float)(recoveredValue78);
recoveredValue153 = (float)(recoveredValue81);
recoveredValue154 = (float)(recoveredValue44);
         break joinrecoveredValue27;
      } else {
         int recoveredValue83 = (recoveredValue18 < 270.0F ? -1 : recoveredValue18 == 270.0F ? 0 : 1);
         float recoveredValue101;
         joinrecoveredValue84: {
   if (recoveredValue83 >= 0) {
            com.spire.presentation.packages.sprsuja recoveredValue85 = arg0[2];
            float recoveredValue86 = ((com.spire.presentation.packages.sprsuja)(recoveredValue85)).spr_u3181_();
            com.spire.presentation.packages.sprsuja recoveredValue87 = arg0[3];
            float recoveredValue88 = ((com.spire.presentation.packages.sprsuja)(recoveredValue87)).spr_u3181_();
            float recoveredValue89 = java.lang.Math.min((float)(recoveredValue86), (float)(recoveredValue88));
            recoveredValue101 = (float)(recoveredValue89);
            break joinrecoveredValue84;
         } else {
            int recoveredValue91 = (recoveredValue25 > 270.0F ? 1 : recoveredValue25 == 270.0F ? 0 : -1);
            if (recoveredValue91 <= 0) {
               com.spire.presentation.packages.sprsuja recoveredValue92 = arg0[2];
               float recoveredValue93 = ((com.spire.presentation.packages.sprsuja)(recoveredValue92)).spr_u3181_();
               com.spire.presentation.packages.sprsuja recoveredValue94 = arg0[3];
               float recoveredValue95 = ((com.spire.presentation.packages.sprsuja)(recoveredValue94)).spr_u3181_();
               float recoveredValue96 = java.lang.Math.min((float)(recoveredValue93), (float)(recoveredValue95));
               recoveredValue101 = (float)(recoveredValue96);
               break joinrecoveredValue84;
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue98 = arg0[0];
               float recoveredValue99 = ((com.spire.presentation.packages.sprsuja)(recoveredValue98)).spr_u3181_();
               recoveredValue101 = (float)(recoveredValue99);
               break joinrecoveredValue84;
            }
         }
         }
         float recoveredValue102 = recoveredValue101;
         int recoveredValue103 = (recoveredValue18 < 180.0F ? -1 : recoveredValue18 == 180.0F ? 0 : 1);
         float recoveredValue121;
         joinrecoveredValue104: {
   if (recoveredValue103 >= 0) {
            com.spire.presentation.packages.sprsuja recoveredValue105 = arg0[2];
            float recoveredValue106 = ((com.spire.presentation.packages.sprsuja)(recoveredValue105)).spr_u2546__uFEFF__u2014_();
            com.spire.presentation.packages.sprsuja recoveredValue107 = arg0[3];
            float recoveredValue108 = ((com.spire.presentation.packages.sprsuja)(recoveredValue107)).spr_u2546__uFEFF__u2014_();
            float recoveredValue109 = java.lang.Math.min((float)(recoveredValue106), (float)(recoveredValue108));
            recoveredValue121 = (float)(recoveredValue109);
            break joinrecoveredValue104;
         } else {
            int recoveredValue111 = (recoveredValue25 > 180.0F ? 1 : recoveredValue25 == 180.0F ? 0 : -1);
            if (recoveredValue111 <= 0) {
               com.spire.presentation.packages.sprsuja recoveredValue112 = arg0[2];
               float recoveredValue113 = ((com.spire.presentation.packages.sprsuja)(recoveredValue112)).spr_u2546__uFEFF__u2014_();
               com.spire.presentation.packages.sprsuja recoveredValue114 = arg0[3];
               float recoveredValue115 = ((com.spire.presentation.packages.sprsuja)(recoveredValue114)).spr_u2546__uFEFF__u2014_();
               float recoveredValue116 = java.lang.Math.min((float)(recoveredValue113), (float)(recoveredValue115));
               recoveredValue121 = (float)(recoveredValue116);
               break joinrecoveredValue104;
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue118 = arg0[0];
               float recoveredValue119 = ((com.spire.presentation.packages.sprsuja)(recoveredValue118)).spr_u2546__uFEFF__u2014_();
               recoveredValue121 = (float)(recoveredValue119);
               break joinrecoveredValue104;
            }
         }
         }
         float recoveredValue122 = recoveredValue121;
         int recoveredValue123 = (recoveredValue18 < 90.0F ? -1 : recoveredValue18 == 90.0F ? 0 : 1);
         float recoveredValue141;
         joinrecoveredValue124: {
   if (recoveredValue123 >= 0) {
            com.spire.presentation.packages.sprsuja recoveredValue125 = arg0[2];
            float recoveredValue126 = ((com.spire.presentation.packages.sprsuja)(recoveredValue125)).spr_u3181_();
            com.spire.presentation.packages.sprsuja recoveredValue127 = arg0[3];
            float recoveredValue128 = ((com.spire.presentation.packages.sprsuja)(recoveredValue127)).spr_u3181_();
            float recoveredValue129 = java.lang.Math.max((float)(recoveredValue126), (float)(recoveredValue128));
            recoveredValue141 = (float)(recoveredValue129);
            break joinrecoveredValue124;
         } else {
            int recoveredValue131 = (recoveredValue25 > 90.0F ? 1 : recoveredValue25 == 90.0F ? 0 : -1);
            if (recoveredValue131 <= 0) {
               com.spire.presentation.packages.sprsuja recoveredValue132 = arg0[2];
               float recoveredValue133 = ((com.spire.presentation.packages.sprsuja)(recoveredValue132)).spr_u3181_();
               com.spire.presentation.packages.sprsuja recoveredValue134 = arg0[3];
               float recoveredValue135 = ((com.spire.presentation.packages.sprsuja)(recoveredValue134)).spr_u3181_();
               float recoveredValue136 = java.lang.Math.max((float)(recoveredValue133), (float)(recoveredValue135));
               recoveredValue141 = (float)(recoveredValue136);
               break joinrecoveredValue124;
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue138 = arg0[1];
               float recoveredValue139 = ((com.spire.presentation.packages.sprsuja)(recoveredValue138)).spr_u3181_();
               recoveredValue141 = (float)(recoveredValue139);
               break joinrecoveredValue124;
            }
         }
         }
         float recoveredValue142 = recoveredValue141;
         com.spire.presentation.packages.sprsuja recoveredValue143 = arg0[2];
         float recoveredValue144 = ((com.spire.presentation.packages.sprsuja)(recoveredValue143)).spr_u2546__uFEFF__u2014_();
         com.spire.presentation.packages.sprsuja recoveredValue145 = arg0[3];
         float recoveredValue146 = ((com.spire.presentation.packages.sprsuja)(recoveredValue145)).spr_u2546__uFEFF__u2014_();
         float recoveredValue147 = java.lang.Math.max((float)(recoveredValue144), (float)(recoveredValue146));
         float recoveredValue148 = recoveredValue147;
         recoveredValue150 = (float)(recoveredValue102);
recoveredValue151 = (float)(recoveredValue122);
recoveredValue152 = (float)(recoveredValue142);
recoveredValue153 = (float)(recoveredValue148);
recoveredValue154 = (float)(recoveredValue102);
         break joinrecoveredValue27;
      }
      }
      float recoveredValue155 = java.lang.Math.min((float)(recoveredValue154), (float)(10800.0F));
      float recoveredValue156 = recoveredValue155;
      float recoveredValue157 = java.lang.Math.min((float)(recoveredValue151), (float)(10800.0F));
      float recoveredValue158 = recoveredValue157;
      float recoveredValue159 = java.lang.Math.max((float)(recoveredValue152), (float)(10800.0F));
      float recoveredValue160 = recoveredValue159;
      float recoveredValue161 = java.lang.Math.max((float)(recoveredValue153), (float)(10800.0F));
      float recoveredValue162 = recoveredValue161;
      float recoveredValue163 = (recoveredValue161 - recoveredValue158);
      float recoveredValue164 = recoveredValue163;
      float recoveredValue165 = (recoveredValue160 - recoveredValue156);
      float recoveredValue166 = recoveredValue165;
      com.spire.presentation.packages.sprsuja recoveredValue167 = arg0[1];
      float recoveredValue168 = ((com.spire.presentation.packages.sprsuja)(recoveredValue167)).spr_u2546__uFEFF__u2014_();
      float recoveredValue169 = recoveredValue168;
      com.spire.presentation.packages.sprsuja recoveredValue170 = arg0[1];
      float recoveredValue171 = ((com.spire.presentation.packages.sprsuja)(recoveredValue170)).spr_u3181_();
      float recoveredValue172 = recoveredValue171;
      int recoveredValue173 = (recoveredValue166 < 1.0F ? -1 : recoveredValue166 == 1.0F ? 0 : 1);
      if (recoveredValue173 < 0) {
         return;
      } else {
         int recoveredValue174 = (recoveredValue164 < 1.0F ? -1 : recoveredValue164 == 1.0F ? 0 : 1);
         if (!(recoveredValue174 >= 0)) {
            return;
         }
         int recoveredValue175 = 0;
         int recoveredValue176 = (int)(recoveredValue175);
         int recoveredValue177 = (int)(0);
         looprecoveredValue178: while (true) {
            int recoveredValue179 = arg0.length;
            if (recoveredValue177 >= recoveredValue179) {
               return;
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue180 = arg0[recoveredValue176];
               com.spire.presentation.packages.sprsuja recoveredValue181 = arg0[recoveredValue176];
               float recoveredValue182 = ((com.spire.presentation.packages.sprsuja)(recoveredValue181)).spr_u2546__uFEFF__u2014_();
               float recoveredValue183 = (recoveredValue182 - recoveredValue158);
               float recoveredValue184 = (recoveredValue183 / recoveredValue164);
               float recoveredValue185 = (recoveredValue184 * recoveredValue169);
               ((com.spire.presentation.packages.sprsuja)(recoveredValue180)).spr_u25A0__u253F_((float)(recoveredValue185));
               com.spire.presentation.packages.sprsuja recoveredValue186 = arg0[recoveredValue176];
               com.spire.presentation.packages.sprsuja recoveredValue187 = arg0[recoveredValue176];
               float recoveredValue188 = ((com.spire.presentation.packages.sprsuja)(recoveredValue187)).spr_u3181_();
               float recoveredValue189 = (recoveredValue188 - recoveredValue156);
               float recoveredValue190 = (recoveredValue189 / recoveredValue166);
               int recoveredValue191 = recoveredValue176 + (1);
               float recoveredValue192 = (recoveredValue190 * recoveredValue172);
               ((com.spire.presentation.packages.sprsuja)(recoveredValue186)).spr_u2514__u253F_((float)(recoveredValue192));
               int recoveredValue193 = (int)(recoveredValue191);
               int recoveredValue194 = (int)(recoveredValue191);
               recoveredValue176 = recoveredValue193;
               recoveredValue177 = recoveredValue194;
               continue looprecoveredValue178;
            }
         }
      }
   }
   private com.spire.presentation.packages.sprdrja spr_u251F__u322F__u20E0_(com.spire.presentation.packages.sprghba[] arg0, int[] arg1, com.spire.presentation.packages.sprsuja[] arg2, com.spire.presentation.packages.sprshba[] arg3, com.spire.presentation.packages.sproiba[] arg4, boolean[] arg5, boolean[] arg6) {
      com.spire.presentation.packages.sprshba recoveredValue0 = com.spire.presentation.packages.sprshba.spr_u201C_;
      ((java.lang.Object[])(arg3))[0] = recoveredValue0;
      com.spire.presentation.packages.sproiba recoveredValue1 = com.spire.presentation.packages.sproiba.spr_u2031_;
      ((java.lang.Object[])(arg4))[0] = recoveredValue1;
      arg5[0] = ((0 & 1) != 0);
      arg6[0] = ((1 & 1) != 0);
      int recoveredValue2 = 0;
      if (arg1 == null) {
         if (arg2 == null) {
            return (com.spire.presentation.packages.sprdrja)(null);
         } else {
            int recoveredValue3 = arg2.length;
            if (recoveredValue3 == 0) {
               return (com.spire.presentation.packages.sprdrja)(null);
            } else {
               com.spire.presentation.packages.sprghba recoveredValue4 = arg0[0];
               int recoveredValue5 = ((com.spire.presentation.packages.sprghba)(recoveredValue4)).spr_u2031_;
               if (!(recoveredValue5 == 0)) {
                  return (com.spire.presentation.packages.sprdrja)(null);
               }
               com.spire.presentation.packages.sprdrja recoveredValue7 = new com.spire.presentation.packages.sprdrja();
               com.spire.presentation.packages.sprdrja recoveredValue8 = recoveredValue7;
               ((com.spire.presentation.packages.sprdrja)(recoveredValue8)).spr_u257D__u2519_((com.spire.presentation.packages.sprsuja[])(arg2));
               ((com.spire.presentation.packages.sprdrja)(recoveredValue8)).spr_u2512__u2515_();
               com.spire.presentation.packages.sprghba recoveredValue9 = arg0[0];
               ((com.spire.presentation.packages.sprghba)(recoveredValue9)).spr_u2031_ = 1;
               com.spire.presentation.packages.sprghba recoveredValue10 = arg0[0];
               int recoveredValue11 = arg2.length;
               ((com.spire.presentation.packages.sprghba)(recoveredValue10)).spr_u201D_ = recoveredValue11;
               return (com.spire.presentation.packages.sprdrja)(recoveredValue8);
            }
         }
      } else {
         int recoveredValue12 = arg1.length;
         if (!(recoveredValue12 != 0)) {
            if (arg2 == null) {
               return (com.spire.presentation.packages.sprdrja)(null);
            } else {
               int recoveredValue13 = arg2.length;
               if (recoveredValue13 == 0) {
                  return (com.spire.presentation.packages.sprdrja)(null);
               } else {
                  com.spire.presentation.packages.sprghba recoveredValue14 = arg0[0];
                  int recoveredValue15 = ((com.spire.presentation.packages.sprghba)(recoveredValue14)).spr_u2031_;
                  if (!(recoveredValue15 == 0)) {
                     return (com.spire.presentation.packages.sprdrja)(null);
                  }
                  com.spire.presentation.packages.sprdrja recoveredValue17 = new com.spire.presentation.packages.sprdrja();
                  com.spire.presentation.packages.sprdrja recoveredValue18 = recoveredValue17;
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue18)).spr_u257D__u2519_((com.spire.presentation.packages.sprsuja[])(arg2));
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue18)).spr_u2512__u2515_();
                  com.spire.presentation.packages.sprghba recoveredValue19 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue19)).spr_u2031_ = 1;
                  com.spire.presentation.packages.sprghba recoveredValue20 = arg0[0];
                  int recoveredValue21 = arg2.length;
                  ((com.spire.presentation.packages.sprghba)(recoveredValue20)).spr_u201D_ = recoveredValue21;
                  return (com.spire.presentation.packages.sprdrja)(recoveredValue18);
               }
            }
         }
         com.spire.presentation.packages.sprdrja recoveredValue23 = new com.spire.presentation.packages.sprdrja();
         com.spire.presentation.packages.sprdrja recoveredValue24 = recoveredValue23;
         com.spire.presentation.packages.sprghba recoveredValue25 = arg0[0];
         int recoveredValue26 = ((com.spire.presentation.packages.sprghba)(recoveredValue25)).spr_u2031_;
         int recoveredValue27 = recoveredValue26;
         int recoveredValue28 = 0;
         int recoveredValue29 = 0;
         int recoveredValue30 = 0;
         int recoveredValue31 = 0;
         int recoveredValue32 = 0;
         com.spire.presentation.packages.sprghba recoveredValue33 = arg0[0];
         int recoveredValue34 = ((com.spire.presentation.packages.sprghba)(recoveredValue33)).spr_u201D_;
         int recoveredValue35 = recoveredValue34;
         com.spire.presentation.packages.sprghba recoveredValue36 = arg0[0];
         int recoveredValue37 = ((com.spire.presentation.packages.sprghba)(recoveredValue36)).spr_u201D_;
         int recoveredValue38 = recoveredValue37;
         com.spire.presentation.packages.sprghba recoveredValue39 = arg0[0];
         int recoveredValue40 = ((com.spire.presentation.packages.sprghba)(recoveredValue39)).spr_u201D_;
         int recoveredValue41 = recoveredValue40;
         int recoveredValue42 = (int)(recoveredValue2);
         int recoveredValue43 = (int)(recoveredValue27);
         int recoveredValue44 = (int)(recoveredValue28);
         int recoveredValue45 = (int)(recoveredValue29);
         int recoveredValue46 = (int)(recoveredValue30);
         int recoveredValue47 = (int)(recoveredValue31);
         int recoveredValue48 = (int)(recoveredValue32);
         int recoveredValue49 = (int)(recoveredValue35);
         int recoveredValue50 = (int)(recoveredValue38);
         int recoveredValue51 = (int)(recoveredValue41);
         int recoveredValue52 = (int)(recoveredValue27);
         looprecoveredValue53: while (true) {
            int recoveredValue54 = arg1.length;
            if (recoveredValue52 >= recoveredValue54) {
               int recoveredValue55 = ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2528__u2519_();
               if (!(recoveredValue55 <= 0)) {
                  com.spire.presentation.packages.sprshba recoveredValue61;
                  joinrecoveredValue56: {
            if (recoveredValue45 == 0) {
                     com.spire.presentation.packages.sprshba recoveredValue57 = com.spire.presentation.packages.sprshba.spr_u2031_;
                     recoveredValue61 = (com.spire.presentation.packages.sprshba)(recoveredValue57);
                     break joinrecoveredValue56;
                  } else {
                     com.spire.presentation.packages.sprshba recoveredValue59 = com.spire.presentation.packages.sprshba.spr_u201C_;
                     recoveredValue61 = (com.spire.presentation.packages.sprshba)(recoveredValue59);
                     break joinrecoveredValue56;
                  }
                  }
                  ((java.lang.Object[])(arg3))[0] = recoveredValue61;
                  com.spire.presentation.packages.sprghba recoveredValue62 = arg0[0];
                  int recoveredValue63 = arg2.length;
                  ((com.spire.presentation.packages.sprghba)(recoveredValue62)).spr_u201D_ = recoveredValue63;
                  com.spire.presentation.packages.sprghba recoveredValue64 = arg0[0];
                  int recoveredValue65 = arg1.length;
                  ((com.spire.presentation.packages.sprghba)(recoveredValue64)).spr_u2031_ = recoveredValue65;
                  return (com.spire.presentation.packages.sprdrja)(recoveredValue24);
               }
               return (com.spire.presentation.packages.sprdrja)(null);
            } else {
               int recoveredValue66 = (int)(recoveredValue43);
               int recoveredValue101;
               int recoveredValue102;
               int recoveredValue103;
               int recoveredValue104;
               int recoveredValue105;
               int recoveredValue106;
               int recoveredValue107;
               int recoveredValue108;
               int recoveredValue109;
               int recoveredValue110;
               int recoveredValue111;
               int recoveredValue112;
               int recoveredValue113;
               int recoveredValue114;
               tryExitrecoveredValue67: {
         tryExitrecoveredValue68: {
         tryExitrecoveredValue69: {
         tryExitrecoveredValue70: {
         tryExitrecoveredValue71: {
         tryExitrecoveredValue72: {
         tryExitrecoveredValue73: {
         try {
                  int recoveredValue74 = arg1[recoveredValue43];
                  int recoveredValue75 = recoveredValue74;
                  int recoveredValue76 = recoveredValue43 + (1);
                  recoveredValue66 = (int)(recoveredValue76);
                  int recoveredValue77 = (recoveredValue74 & 65535);
                  int recoveredValue78 = (recoveredValue77 >> 13);
                  byte recoveredValue79 = (byte)(recoveredValue78);
                  switch ((int)(recoveredValue79)) {
                     case 0: {
                     recoveredValue101 = (int)(recoveredValue76);
         recoveredValue102 = (int)(recoveredValue75);
                     break tryExitrecoveredValue67;
                     }
                     case 1: {
                     recoveredValue103 = (int)(recoveredValue76);
         recoveredValue104 = (int)(recoveredValue75);
                     break tryExitrecoveredValue68;
                     }
                     case 2: {
                     recoveredValue105 = (int)(recoveredValue76);
         recoveredValue106 = (int)(recoveredValue75);
                     break tryExitrecoveredValue69;
                     }
                     case 3: {
                     recoveredValue109 = (int)(recoveredValue76);
         recoveredValue110 = (int)(recoveredValue75);
                     break tryExitrecoveredValue71;
                     }
                     case 4: {
                     recoveredValue107 = (int)(recoveredValue76);
         recoveredValue108 = (int)(recoveredValue75);
                     break tryExitrecoveredValue70;
                     }
                     case 5: {
                     recoveredValue111 = (int)(recoveredValue76);
         recoveredValue112 = (int)(recoveredValue75);
                     break tryExitrecoveredValue72;
                     }
                     default: {
                     recoveredValue113 = (int)(recoveredValue76);
         recoveredValue114 = (int)(recoveredValue75);
                     break tryExitrecoveredValue73;
                     }
                  }
               } catch (java.lang.Exception recoveredValue87) {
                  int recoveredValue88 = recoveredValue66;
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue87));
                  int recoveredValue89 = recoveredValue50;
                  int recoveredValue90 = (int)(recoveredValue42);
                  int recoveredValue91 = (int)(recoveredValue88);
                  int recoveredValue92 = (int)(recoveredValue44);
                  int recoveredValue93 = (int)(recoveredValue45);
                  int recoveredValue94 = (int)(recoveredValue46);
                  int recoveredValue95 = (int)(recoveredValue47);
                  int recoveredValue96 = (int)(recoveredValue48);
                  int recoveredValue97 = (int)(recoveredValue89);
                  int recoveredValue98 = (int)(recoveredValue50);
                  int recoveredValue99 = (int)(recoveredValue51);
                  int recoveredValue100 = (int)(recoveredValue88);
                  recoveredValue42 = recoveredValue90;
                  recoveredValue43 = recoveredValue91;
                  recoveredValue44 = recoveredValue92;
                  recoveredValue45 = recoveredValue93;
                  recoveredValue46 = recoveredValue94;
                  recoveredValue47 = recoveredValue95;
                  recoveredValue48 = recoveredValue96;
                  recoveredValue49 = recoveredValue97;
                  recoveredValue50 = recoveredValue98;
                  recoveredValue51 = recoveredValue99;
                  recoveredValue52 = recoveredValue100;
                  continue looprecoveredValue53;
               }
               }
               int recoveredValue115 = recoveredValue50;
               int recoveredValue116 = (int)(recoveredValue42);
               int recoveredValue117 = (int)(recoveredValue113);
               int recoveredValue118 = (int)(recoveredValue44);
               int recoveredValue119 = (int)(recoveredValue45);
               int recoveredValue120 = (int)(recoveredValue46);
               int recoveredValue121 = (int)(recoveredValue47);
               int recoveredValue122 = (int)(recoveredValue48);
               int recoveredValue123 = (int)(recoveredValue115);
               int recoveredValue124 = (int)(recoveredValue50);
               int recoveredValue125 = (int)(recoveredValue51);
               int recoveredValue126 = (int)(recoveredValue113);
               recoveredValue42 = recoveredValue116;
               recoveredValue43 = recoveredValue117;
               recoveredValue44 = recoveredValue118;
               recoveredValue45 = recoveredValue119;
               recoveredValue46 = recoveredValue120;
               recoveredValue47 = recoveredValue121;
               recoveredValue48 = recoveredValue122;
               recoveredValue49 = recoveredValue123;
               recoveredValue50 = recoveredValue124;
               recoveredValue51 = recoveredValue125;
               recoveredValue52 = recoveredValue126;
               continue looprecoveredValue53;
         
               }
               int recoveredValue127 = (int)(recoveredValue42);
               int recoveredValue172;
               int recoveredValue173;
               int recoveredValue174;
               int recoveredValue175;
               int recoveredValue176;
               int recoveredValue177;
               int recoveredValue178;
               int recoveredValue179;
               int recoveredValue180;
               int recoveredValue181;
               int recoveredValue182;
               int recoveredValue183;
               int recoveredValue184;
               int recoveredValue185;
               int recoveredValue186;
               int recoveredValue187;
               int recoveredValue188;
               int recoveredValue189;
               int recoveredValue190;
               int recoveredValue191;
               int recoveredValue192;
               int recoveredValue193;
               int recoveredValue194;
               int recoveredValue195;
               int recoveredValue196;
               int recoveredValue197;
               int recoveredValue198;
               int recoveredValue199;
               tryExitrecoveredValue128: {
         tryExitrecoveredValue129: {
         tryExitrecoveredValue130: {
         tryExitrecoveredValue131: {
         tryExitrecoveredValue132: {
         tryExitrecoveredValue133: {
         tryExitrecoveredValue134: {
         tryExitrecoveredValue135: {
         tryExitrecoveredValue136: {
         tryExitrecoveredValue137: {
         try {
                  int recoveredValue138 = (recoveredValue112 & 65535);
                  int recoveredValue139 = (255 + recoveredValue42);
                  int recoveredValue140 = (recoveredValue138 & recoveredValue139);
                  int recoveredValue141 = recoveredValue140;
                  int recoveredValue142 = (recoveredValue112 & 65535);
                  int recoveredValue143 = (recoveredValue142 & 7936);
                  int recoveredValue144 = (recoveredValue143 >> 8);
                  byte recoveredValue145 = (byte)(recoveredValue144);
                  byte recoveredValue146 = recoveredValue145;
                  int recoveredValue147 = 0;
                  recoveredValue127 = (int)(recoveredValue147);
                  switch ((int)(recoveredValue146)) {
                     case 0: {
                     recoveredValue172 = (int)(recoveredValue147);
         recoveredValue173 = (int)(recoveredValue146);
         recoveredValue174 = (int)(recoveredValue141);
                     break tryExitrecoveredValue128;
                     }
                     case 1: case 2: {
                     recoveredValue175 = (int)(recoveredValue147);
         recoveredValue176 = (int)(recoveredValue146);
         recoveredValue177 = (int)(recoveredValue141);
                     break tryExitrecoveredValue129;
                     }
                     case 3: case 4: case 5: case 6: {
                     recoveredValue178 = (int)(recoveredValue147);
         recoveredValue179 = (int)(recoveredValue146);
         recoveredValue180 = (int)(recoveredValue141);
                     break tryExitrecoveredValue130;
                     }
                     case 7: case 8: {
                     recoveredValue181 = (int)(recoveredValue147);
         recoveredValue182 = (int)(recoveredValue146);
         recoveredValue183 = (int)(recoveredValue141);
                     break tryExitrecoveredValue131;
                     }
                     case 9: {
                     recoveredValue184 = (int)(recoveredValue147);
         recoveredValue185 = (int)(recoveredValue146);
         recoveredValue186 = (int)(recoveredValue141);
                     break tryExitrecoveredValue132;
                     }
                     case 10: {
                     recoveredValue187 = (int)(recoveredValue147);
         recoveredValue188 = (int)(recoveredValue146);
         recoveredValue189 = (int)(recoveredValue141);
                     break tryExitrecoveredValue133;
                     }
                     case 11: {
                     recoveredValue190 = (int)(recoveredValue147);
         recoveredValue191 = (int)(recoveredValue146);
         recoveredValue192 = (int)(recoveredValue141);
                     break tryExitrecoveredValue134;
                     }
                     case 12: case 13: case 14: case 15: case 16: case 17: case 18: case 19: case 20: {
                     recoveredValue193 = (int)(recoveredValue147);
         recoveredValue194 = (int)(recoveredValue146);
         recoveredValue195 = (int)(recoveredValue141);
                     break tryExitrecoveredValue135;
                     }
                     case 21: case 22: {
                     recoveredValue196 = (int)(recoveredValue147);
         recoveredValue197 = (int)(recoveredValue146);
         recoveredValue198 = (int)(recoveredValue141);
                     break tryExitrecoveredValue136;
                     }
                     default: {
                     recoveredValue199 = (int)(recoveredValue147);
                     break tryExitrecoveredValue137;
                     }
                  }
               } catch (java.lang.Exception recoveredValue158) {
                  int recoveredValue159 = recoveredValue127;
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue158));
                  int recoveredValue160 = recoveredValue50;
                  int recoveredValue161 = (int)(recoveredValue159);
                  int recoveredValue162 = (int)(recoveredValue111);
                  int recoveredValue163 = (int)(recoveredValue44);
                  int recoveredValue164 = (int)(recoveredValue45);
                  int recoveredValue165 = (int)(recoveredValue46);
                  int recoveredValue166 = (int)(recoveredValue47);
                  int recoveredValue167 = (int)(recoveredValue48);
                  int recoveredValue168 = (int)(recoveredValue160);
                  int recoveredValue169 = (int)(recoveredValue50);
                  int recoveredValue170 = (int)(recoveredValue51);
                  int recoveredValue171 = (int)(recoveredValue111);
                  recoveredValue42 = recoveredValue161;
                  recoveredValue43 = recoveredValue162;
                  recoveredValue44 = recoveredValue163;
                  recoveredValue45 = recoveredValue164;
                  recoveredValue46 = recoveredValue165;
                  recoveredValue47 = recoveredValue166;
                  recoveredValue48 = recoveredValue167;
                  recoveredValue49 = recoveredValue168;
                  recoveredValue50 = recoveredValue169;
                  recoveredValue51 = recoveredValue170;
                  recoveredValue52 = recoveredValue171;
                  continue looprecoveredValue53;
               }
               }
               int recoveredValue200 = recoveredValue50;
               int recoveredValue201 = (int)(recoveredValue199);
               int recoveredValue202 = (int)(recoveredValue111);
               int recoveredValue203 = (int)(recoveredValue44);
               int recoveredValue204 = (int)(recoveredValue45);
               int recoveredValue205 = (int)(recoveredValue46);
               int recoveredValue206 = (int)(recoveredValue47);
               int recoveredValue207 = (int)(recoveredValue48);
               int recoveredValue208 = (int)(recoveredValue200);
               int recoveredValue209 = (int)(recoveredValue50);
               int recoveredValue210 = (int)(recoveredValue51);
               int recoveredValue211 = (int)(recoveredValue111);
               recoveredValue42 = recoveredValue201;
               recoveredValue43 = recoveredValue202;
               recoveredValue44 = recoveredValue203;
               recoveredValue45 = recoveredValue204;
               recoveredValue46 = recoveredValue205;
               recoveredValue47 = recoveredValue206;
               recoveredValue48 = recoveredValue207;
               recoveredValue49 = recoveredValue208;
               recoveredValue50 = recoveredValue209;
               recoveredValue51 = recoveredValue210;
               recoveredValue52 = recoveredValue211;
               continue looprecoveredValue53;
         
               }
               int recoveredValue212 = recoveredValue49 + (1);
               int recoveredValue213 = recoveredValue50;
               int recoveredValue214 = (int)(recoveredValue196);
               int recoveredValue215 = (int)(recoveredValue111);
               int recoveredValue216 = (int)(recoveredValue44);
               int recoveredValue217 = (int)(recoveredValue45);
               int recoveredValue218 = (int)(recoveredValue46);
               int recoveredValue219 = (int)(recoveredValue47);
               int recoveredValue220 = (int)(recoveredValue48);
               int recoveredValue221 = (int)(recoveredValue213);
               int recoveredValue222 = (int)(recoveredValue50);
               int recoveredValue223 = (int)(recoveredValue51);
               int recoveredValue224 = (int)(recoveredValue111);
               recoveredValue42 = recoveredValue214;
               recoveredValue43 = recoveredValue215;
               recoveredValue44 = recoveredValue216;
               recoveredValue45 = recoveredValue217;
               recoveredValue46 = recoveredValue218;
               recoveredValue47 = recoveredValue219;
               recoveredValue48 = recoveredValue220;
               recoveredValue49 = recoveredValue221;
               recoveredValue50 = recoveredValue222;
               recoveredValue51 = recoveredValue223;
               recoveredValue52 = recoveredValue224;
               continue looprecoveredValue53;
         
               }
               int recoveredValue225 = recoveredValue50;
               int recoveredValue226 = (int)(recoveredValue193);
               int recoveredValue227 = (int)(recoveredValue111);
               int recoveredValue228 = (int)(recoveredValue44);
               int recoveredValue229 = (int)(recoveredValue45);
               int recoveredValue230 = (int)(recoveredValue46);
               int recoveredValue231 = (int)(recoveredValue47);
               int recoveredValue232 = (int)(recoveredValue48);
               int recoveredValue233 = (int)(recoveredValue225);
               int recoveredValue234 = (int)(recoveredValue50);
               int recoveredValue235 = (int)(recoveredValue51);
               int recoveredValue236 = (int)(recoveredValue111);
               recoveredValue42 = recoveredValue226;
               recoveredValue43 = recoveredValue227;
               recoveredValue44 = recoveredValue228;
               recoveredValue45 = recoveredValue229;
               recoveredValue46 = recoveredValue230;
               recoveredValue47 = recoveredValue231;
               recoveredValue48 = recoveredValue232;
               recoveredValue49 = recoveredValue233;
               recoveredValue50 = recoveredValue234;
               recoveredValue51 = recoveredValue235;
               recoveredValue52 = recoveredValue236;
               continue looprecoveredValue53;
         
               }
               int recoveredValue237 = 1;
               int recoveredValue238 = recoveredValue50;
               int recoveredValue239 = (int)(recoveredValue190);
               int recoveredValue240 = (int)(recoveredValue111);
               int recoveredValue241 = (int)(recoveredValue44);
               int recoveredValue242 = (int)(recoveredValue45);
               int recoveredValue243 = (int)(recoveredValue46);
               int recoveredValue244 = (int)(recoveredValue47);
               int recoveredValue245 = (int)(recoveredValue237);
               int recoveredValue246 = (int)(recoveredValue238);
               int recoveredValue247 = (int)(recoveredValue50);
               int recoveredValue248 = (int)(recoveredValue51);
               int recoveredValue249 = (int)(recoveredValue111);
               recoveredValue42 = recoveredValue239;
               recoveredValue43 = recoveredValue240;
               recoveredValue44 = recoveredValue241;
               recoveredValue45 = recoveredValue242;
               recoveredValue46 = recoveredValue243;
               recoveredValue47 = recoveredValue244;
               recoveredValue48 = recoveredValue245;
               recoveredValue49 = recoveredValue246;
               recoveredValue50 = recoveredValue247;
               recoveredValue51 = recoveredValue248;
               recoveredValue52 = recoveredValue249;
               continue looprecoveredValue53;
         
               }
               int recoveredValue250 = 1;
               int recoveredValue251 = recoveredValue50;
               int recoveredValue252 = (int)(recoveredValue187);
               int recoveredValue253 = (int)(recoveredValue111);
               int recoveredValue254 = (int)(recoveredValue44);
               int recoveredValue255 = (int)(recoveredValue45);
               int recoveredValue256 = (int)(recoveredValue46);
               int recoveredValue257 = (int)(recoveredValue250);
               int recoveredValue258 = (int)(recoveredValue48);
               int recoveredValue259 = (int)(recoveredValue251);
               int recoveredValue260 = (int)(recoveredValue50);
               int recoveredValue261 = (int)(recoveredValue51);
               int recoveredValue262 = (int)(recoveredValue111);
               recoveredValue42 = recoveredValue252;
               recoveredValue43 = recoveredValue253;
               recoveredValue44 = recoveredValue254;
               recoveredValue45 = recoveredValue255;
               recoveredValue46 = recoveredValue256;
               recoveredValue47 = recoveredValue257;
               recoveredValue48 = recoveredValue258;
               recoveredValue49 = recoveredValue259;
               recoveredValue50 = recoveredValue260;
               recoveredValue51 = recoveredValue261;
               recoveredValue52 = recoveredValue262;
               continue looprecoveredValue53;
         
               }
               int recoveredValue287;
               joinrecoveredValue263: {
         if (recoveredValue44 != 0) {
                  int recoveredValue264 = recoveredValue49 + (1);
                  recoveredValue287 = (int)(recoveredValue264);
                  break joinrecoveredValue263;
               } else {
                  tryExitrecoveredValue266: {
            tryExitrecoveredValue267: {
            try {
                     int recoveredValue268 = ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2528__u2519_();
                     if (recoveredValue268 != 0) {
                        
                        break tryExitrecoveredValue267;
                     } else {
                        
                        break tryExitrecoveredValue266;
                     }
                  } catch (java.lang.Exception recoveredValue271) {
                     com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue271));
                     int recoveredValue272 = recoveredValue50;
                     int recoveredValue273 = (int)(recoveredValue184);
                     int recoveredValue274 = (int)(recoveredValue111);
                     int recoveredValue275 = (int)(recoveredValue44);
                     int recoveredValue276 = (int)(recoveredValue45);
                     int recoveredValue277 = (int)(recoveredValue46);
                     int recoveredValue278 = (int)(recoveredValue47);
                     int recoveredValue279 = (int)(recoveredValue48);
                     int recoveredValue280 = (int)(recoveredValue272);
                     int recoveredValue281 = (int)(recoveredValue50);
                     int recoveredValue282 = (int)(recoveredValue51);
                     int recoveredValue283 = (int)(recoveredValue111);
                     recoveredValue42 = recoveredValue273;
                     recoveredValue43 = recoveredValue274;
                     recoveredValue44 = recoveredValue275;
                     recoveredValue45 = recoveredValue276;
                     recoveredValue46 = recoveredValue277;
                     recoveredValue47 = recoveredValue278;
                     recoveredValue48 = recoveredValue279;
                     recoveredValue49 = recoveredValue280;
                     recoveredValue50 = recoveredValue281;
                     recoveredValue51 = recoveredValue282;
                     recoveredValue52 = recoveredValue283;
                     continue looprecoveredValue53;
                  }
                  }
                  recoveredValue287 = (int)(recoveredValue49);
                  break joinrecoveredValue263;
            
                  }
                  int recoveredValue285 = recoveredValue49 + (1);
                  recoveredValue287 = (int)(recoveredValue285);
                  break joinrecoveredValue263;
               }
               }
               int recoveredValue288 = 0;
               int recoveredValue289 = 0;
               int recoveredValue290 = (int)(recoveredValue287);
               int recoveredValue291 = (int)(recoveredValue289);
               int recoveredValue292 = (int)(0);
               looprecoveredValue293: while (true) {
                  if (recoveredValue292 >= recoveredValue186) {
                     int recoveredValue294 = recoveredValue50;
                     int recoveredValue295 = (int)(recoveredValue184);
                     int recoveredValue296 = (int)(recoveredValue111);
                     int recoveredValue297 = (int)(recoveredValue288);
                     int recoveredValue298 = (int)(recoveredValue45);
                     int recoveredValue299 = (int)(recoveredValue46);
                     int recoveredValue300 = (int)(recoveredValue47);
                     int recoveredValue301 = (int)(recoveredValue48);
                     int recoveredValue302 = (int)(recoveredValue294);
                     int recoveredValue303 = (int)(recoveredValue50);
                     int recoveredValue304 = (int)(recoveredValue51);
                     int recoveredValue305 = (int)(recoveredValue111);
                     recoveredValue42 = recoveredValue295;
                     recoveredValue43 = recoveredValue296;
                     recoveredValue44 = recoveredValue297;
                     recoveredValue45 = recoveredValue298;
                     recoveredValue46 = recoveredValue299;
                     recoveredValue47 = recoveredValue300;
                     recoveredValue48 = recoveredValue301;
                     recoveredValue49 = recoveredValue302;
                     recoveredValue50 = recoveredValue303;
                     recoveredValue51 = recoveredValue304;
                     recoveredValue52 = recoveredValue305;
                     continue looprecoveredValue53;
                  } else {
                     int recoveredValue379;
                     int recoveredValue380;
                     int recoveredValue381;
                     tryExitrecoveredValue306: {
               try {
                        int recoveredValue307 = (recoveredValue290 - 1);
                        com.spire.presentation.packages.sprsuja recoveredValue308 = arg2[recoveredValue307];
                        com.spire.presentation.packages.sprsuja recoveredValue334 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)((arg2[((recoveredValue290 - 1))]))).spr_u2546__uFEFF__u2014_()) + ((((2.0F * (((((com.spire.presentation.packages.sprsuja)((arg2[recoveredValue290]))).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)((arg2[((recoveredValue290 - 1))]))).spr_u2546__uFEFF__u2014_()))))) / 3.0F))))), (float)((((((com.spire.presentation.packages.sprsuja)((arg2[((recoveredValue290 - 1))]))).spr_u3181_()) + ((((2.0F * (((((com.spire.presentation.packages.sprsuja)((arg2[recoveredValue290]))).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)((arg2[((recoveredValue290 - 1))]))).spr_u3181_()))))) / 3.0F))))));
                        com.spire.presentation.packages.sprsuja recoveredValue360 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)((arg2[((recoveredValue290 + 1))]))).spr_u2546__uFEFF__u2014_()) + ((((2.0F * (((((com.spire.presentation.packages.sprsuja)((arg2[recoveredValue290]))).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)((arg2[((recoveredValue290 + 1))]))).spr_u2546__uFEFF__u2014_()))))) / 3.0F))))), (float)((((((com.spire.presentation.packages.sprsuja)((arg2[((recoveredValue290 + 1))]))).spr_u3181_()) + ((((2.0F * (((((com.spire.presentation.packages.sprsuja)((arg2[recoveredValue290]))).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)((arg2[((recoveredValue290 + 1))]))).spr_u3181_()))))) / 3.0F))))));
                        int recoveredValue361 = (recoveredValue290 + 1);
                        int recoveredValue362 = recoveredValue290 + (2);
                        com.spire.presentation.packages.sprsuja recoveredValue363 = arg2[recoveredValue361];
                        ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2156__u2515_((com.spire.presentation.packages.sprsuja)(recoveredValue308), (com.spire.presentation.packages.sprsuja)(recoveredValue334), (com.spire.presentation.packages.sprsuja)(recoveredValue360), (com.spire.presentation.packages.sprsuja)(recoveredValue363));
                        int recoveredValue364 = recoveredValue291 + (2);
                        recoveredValue379 = (int)(recoveredValue362);
               recoveredValue380 = (int)(recoveredValue364);
               recoveredValue381 = (int)(recoveredValue364);
                        break tryExitrecoveredValue306;
                     } catch (java.lang.Exception recoveredValue366) {
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue366));
                        int recoveredValue367 = recoveredValue50;
                        int recoveredValue368 = (int)(recoveredValue184);
                        int recoveredValue369 = (int)(recoveredValue111);
                        int recoveredValue370 = (int)(recoveredValue288);
                        int recoveredValue371 = (int)(recoveredValue45);
                        int recoveredValue372 = (int)(recoveredValue46);
                        int recoveredValue373 = (int)(recoveredValue47);
                        int recoveredValue374 = (int)(recoveredValue48);
                        int recoveredValue375 = (int)(recoveredValue367);
                        int recoveredValue376 = (int)(recoveredValue50);
                        int recoveredValue377 = (int)(recoveredValue51);
                        int recoveredValue378 = (int)(recoveredValue111);
                        recoveredValue42 = recoveredValue368;
                        recoveredValue43 = recoveredValue369;
                        recoveredValue44 = recoveredValue370;
                        recoveredValue45 = recoveredValue371;
                        recoveredValue46 = recoveredValue372;
                        recoveredValue47 = recoveredValue373;
                        recoveredValue48 = recoveredValue374;
                        recoveredValue49 = recoveredValue375;
                        recoveredValue50 = recoveredValue376;
                        recoveredValue51 = recoveredValue377;
                        recoveredValue52 = recoveredValue378;
                        continue looprecoveredValue53;
                     }
                     }
                     int recoveredValue382 = (int)(recoveredValue379);
                     int recoveredValue383 = (int)(recoveredValue380);
                     int recoveredValue384 = (int)(recoveredValue381);
                     recoveredValue290 = recoveredValue382;
                     recoveredValue291 = recoveredValue383;
                     recoveredValue292 = recoveredValue384;
                     continue looprecoveredValue293;
                  }
               }
         
               }
               if (recoveredValue183 != 0) {
                  int recoveredValue409;
                  joinrecoveredValue385: {
            if (recoveredValue44 != 0) {
                     int recoveredValue386 = recoveredValue49 + (1);
                     recoveredValue409 = (int)(recoveredValue386);
                     break joinrecoveredValue385;
                  } else {
                     tryExitrecoveredValue388: {
               tryExitrecoveredValue389: {
               try {
                        int recoveredValue390 = ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2528__u2519_();
                        if (recoveredValue390 != 0) {
                           
                           break tryExitrecoveredValue389;
                        } else {
                           
                           break tryExitrecoveredValue388;
                        }
                     } catch (java.lang.Exception recoveredValue393) {
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue393));
                        int recoveredValue394 = recoveredValue50;
                        int recoveredValue395 = (int)(recoveredValue181);
                        int recoveredValue396 = (int)(recoveredValue111);
                        int recoveredValue397 = (int)(recoveredValue44);
                        int recoveredValue398 = (int)(recoveredValue45);
                        int recoveredValue399 = (int)(recoveredValue46);
                        int recoveredValue400 = (int)(recoveredValue47);
                        int recoveredValue401 = (int)(recoveredValue48);
                        int recoveredValue402 = (int)(recoveredValue394);
                        int recoveredValue403 = (int)(recoveredValue50);
                        int recoveredValue404 = (int)(recoveredValue51);
                        int recoveredValue405 = (int)(recoveredValue111);
                        recoveredValue42 = recoveredValue395;
                        recoveredValue43 = recoveredValue396;
                        recoveredValue44 = recoveredValue397;
                        recoveredValue45 = recoveredValue398;
                        recoveredValue46 = recoveredValue399;
                        recoveredValue47 = recoveredValue400;
                        recoveredValue48 = recoveredValue401;
                        recoveredValue49 = recoveredValue402;
                        recoveredValue50 = recoveredValue403;
                        recoveredValue51 = recoveredValue404;
                        recoveredValue52 = recoveredValue405;
                        continue looprecoveredValue53;
                     }
                     }
                     recoveredValue409 = (int)(recoveredValue49);
                     break joinrecoveredValue385;
               
                     }
                     int recoveredValue407 = recoveredValue49 + (1);
                     recoveredValue409 = (int)(recoveredValue407);
                     break joinrecoveredValue385;
                  }
                  }
                  int recoveredValue410 = (int)(recoveredValue44);
                  int recoveredValue411 = (int)(recoveredValue50);
                  int recoveredValue448;
                  int recoveredValue449;
                  int recoveredValue450;
                  int recoveredValue451;
                  tryExitrecoveredValue412: {
            tryExitrecoveredValue413: {
            try {
                     int recoveredValue414 = 0;
                     recoveredValue410 = (int)(recoveredValue414);
                     int recoveredValue415 = (recoveredValue409 + recoveredValue183);
                     int recoveredValue416 = recoveredValue415;
                     recoveredValue411 = (int)(recoveredValue416);
                     com.spire.presentation.packages.sprsuja recoveredValue417 = arg2[recoveredValue409];
                     float recoveredValue418 = ((com.spire.presentation.packages.sprsuja)(recoveredValue417)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue419 = (recoveredValue409 - 1);
                     com.spire.presentation.packages.sprsuja recoveredValue420 = arg2[recoveredValue419];
                     float recoveredValue421 = ((com.spire.presentation.packages.sprsuja)(recoveredValue420)).spr_u2546__uFEFF__u2014_();
                     float recoveredValue422 = (recoveredValue418 - recoveredValue421);
                     int recoveredValue423 = com.spire.presentation.packages.sprrgga.spr_u250E__u2042__uFEFF__u2014_((float)(recoveredValue422));
                     com.spire.presentation.packages.sprsuja recoveredValue424 = arg2[recoveredValue409];
                     float recoveredValue425 = ((com.spire.presentation.packages.sprsuja)(recoveredValue424)).spr_u3181_();
                     int recoveredValue426 = (recoveredValue409 - 1);
                     com.spire.presentation.packages.sprsuja recoveredValue427 = arg2[recoveredValue426];
                     float recoveredValue428 = ((com.spire.presentation.packages.sprsuja)(recoveredValue427)).spr_u3181_();
                     float recoveredValue429 = (recoveredValue425 - recoveredValue428);
                     int recoveredValue430 = com.spire.presentation.packages.sprrgga.spr_u250E__u2042__uFEFF__u2014_((float)(recoveredValue429));
                     if (recoveredValue423 != recoveredValue430) {
                        recoveredValue450 = (int)(recoveredValue414);
            recoveredValue451 = (int)(recoveredValue416);
                        break tryExitrecoveredValue413;
                     } else {
                        recoveredValue448 = (int)(recoveredValue414);
            recoveredValue449 = (int)(recoveredValue416);
                        break tryExitrecoveredValue412;
                     }
                  } catch (java.lang.Exception recoveredValue433) {
                     int recoveredValue434 = recoveredValue410;
                     int recoveredValue435 = recoveredValue411;
                     com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue433));
                     int recoveredValue436 = recoveredValue435;
                     int recoveredValue437 = (int)(recoveredValue181);
                     int recoveredValue438 = (int)(recoveredValue111);
                     int recoveredValue439 = (int)(recoveredValue434);
                     int recoveredValue440 = (int)(recoveredValue45);
                     int recoveredValue441 = (int)(recoveredValue46);
                     int recoveredValue442 = (int)(recoveredValue47);
                     int recoveredValue443 = (int)(recoveredValue48);
                     int recoveredValue444 = (int)(recoveredValue436);
                     int recoveredValue445 = (int)(recoveredValue435);
                     int recoveredValue446 = (int)(recoveredValue51);
                     int recoveredValue447 = (int)(recoveredValue111);
                     recoveredValue42 = recoveredValue437;
                     recoveredValue43 = recoveredValue438;
                     recoveredValue44 = recoveredValue439;
                     recoveredValue45 = recoveredValue440;
                     recoveredValue46 = recoveredValue441;
                     recoveredValue47 = recoveredValue442;
                     recoveredValue48 = recoveredValue443;
                     recoveredValue49 = recoveredValue444;
                     recoveredValue50 = recoveredValue445;
                     recoveredValue51 = recoveredValue446;
                     recoveredValue52 = recoveredValue447;
                     continue looprecoveredValue53;
                  }
                  }
                  int recoveredValue452 = 0;
                  int recoveredValue453 = 0;
                  int recoveredValue454 = (int)(recoveredValue409);
                  int recoveredValue455 = (int)(recoveredValue453);
                  int recoveredValue456 = (int)(0);
                  looprecoveredValue457: while (true) {
                     if (recoveredValue456 >= recoveredValue183) {
                        int recoveredValue458 = recoveredValue451;
                        int recoveredValue459 = (int)(recoveredValue181);
                        int recoveredValue460 = (int)(recoveredValue111);
                        int recoveredValue461 = (int)(recoveredValue450);
                        int recoveredValue462 = (int)(recoveredValue45);
                        int recoveredValue463 = (int)(recoveredValue46);
                        int recoveredValue464 = (int)(recoveredValue47);
                        int recoveredValue465 = (int)(recoveredValue48);
                        int recoveredValue466 = (int)(recoveredValue458);
                        int recoveredValue467 = (int)(recoveredValue451);
                        int recoveredValue468 = (int)(recoveredValue51);
                        int recoveredValue469 = (int)(recoveredValue111);
                        recoveredValue42 = recoveredValue459;
                        recoveredValue43 = recoveredValue460;
                        recoveredValue44 = recoveredValue461;
                        recoveredValue45 = recoveredValue462;
                        recoveredValue46 = recoveredValue463;
                        recoveredValue47 = recoveredValue464;
                        recoveredValue48 = recoveredValue465;
                        recoveredValue49 = recoveredValue466;
                        recoveredValue50 = recoveredValue467;
                        recoveredValue51 = recoveredValue468;
                        recoveredValue52 = recoveredValue469;
                        continue looprecoveredValue53;
                     } else {
                        com.spire.presentation.packages.sprsuja recoveredValue543;
                        com.spire.presentation.packages.sprsuja recoveredValue544;
                        float recoveredValue545;
                        float recoveredValue546;
                        int recoveredValue547;
                        tryExitrecoveredValue470: {
                  try {
                           int recoveredValue471 = (recoveredValue454 - 1);
                           com.spire.presentation.packages.sprsuja recoveredValue472 = arg2[recoveredValue471];
                           com.spire.presentation.packages.sprsuja recoveredValue473 = recoveredValue472;
                           com.spire.presentation.packages.sprsuja recoveredValue474 = arg2[recoveredValue454];
                           com.spire.presentation.packages.sprsuja recoveredValue475 = recoveredValue474;
                           float recoveredValue476 = ((com.spire.presentation.packages.sprsuja)(recoveredValue474)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue477 = ((com.spire.presentation.packages.sprsuja)(recoveredValue473)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue478 = (recoveredValue476 - recoveredValue477);
                           float recoveredValue479 = recoveredValue478;
                           float recoveredValue480 = ((com.spire.presentation.packages.sprsuja)(recoveredValue474)).spr_u3181_();
                           float recoveredValue481 = ((com.spire.presentation.packages.sprsuja)(recoveredValue473)).spr_u3181_();
                           float recoveredValue482 = (recoveredValue480 - recoveredValue481);
                           float recoveredValue483 = recoveredValue482;
                           int recoveredValue484 = com.spire.presentation.packages.sprrgga.spr_u250E__u2042__uFEFF__u2014_((float)(recoveredValue479));
                           int recoveredValue485 = com.spire.presentation.packages.sprrgga.spr_u250E__u2042__uFEFF__u2014_((float)(recoveredValue483));
                           int recoveredValue489;
                           joinrecoveredValue486: {
                     if (recoveredValue484 != recoveredValue485) {
                              recoveredValue489 = (int)(0);
                              break joinrecoveredValue486;
                           } else {
                              recoveredValue489 = (int)(1);
                              break joinrecoveredValue486;
                           }
                           }
                           int recoveredValue493;
                           joinrecoveredValue490: {
                     if (recoveredValue452 == recoveredValue489) {
                              recoveredValue493 = (int)(0);
                              break joinrecoveredValue490;
                           } else {
                              recoveredValue493 = (int)(1);
                              break joinrecoveredValue490;
                           }
                           }
                           int recoveredValue494 = recoveredValue493;
                           int recoveredValue503;
                           joinrecoveredValue495: {
                     if (recoveredValue182 != 7) {
                              recoveredValue503 = (int)(recoveredValue494);
                              break joinrecoveredValue495;
                           } else {
                              int recoveredValue500;
                              joinrecoveredValue497: {
                        if (recoveredValue494 != 0) {
                                 recoveredValue500 = (int)(0);
                                 break joinrecoveredValue497;
                              } else {
                                 recoveredValue500 = (int)(1);
                                 break joinrecoveredValue497;
                              }
                              }
                              int recoveredValue501 = recoveredValue500;
                              recoveredValue503 = (int)(recoveredValue501);
                              break joinrecoveredValue495;
                           }
                           }
                           if (recoveredValue503 == 0) {
                              com.spire.presentation.packages.sprsuja recoveredValue509 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue473)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue473)).spr_u3181_()) + ((recoveredValue483 / 2.0F))))));
                              com.spire.presentation.packages.sprsuja recoveredValue515 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue475)).spr_u2546__uFEFF__u2014_()) - ((recoveredValue479 / 2.0F))))), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue475)).spr_u3181_())));
                              ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2156__u2515_((com.spire.presentation.packages.sprsuja)(recoveredValue473), (com.spire.presentation.packages.sprsuja)(recoveredValue509), (com.spire.presentation.packages.sprsuja)(recoveredValue515), (com.spire.presentation.packages.sprsuja)(recoveredValue475));
                              recoveredValue543 = (com.spire.presentation.packages.sprsuja)(recoveredValue473);
                  recoveredValue544 = (com.spire.presentation.packages.sprsuja)(recoveredValue475);
                  recoveredValue545 = (float)(recoveredValue479);
                  recoveredValue546 = (float)(recoveredValue483);
                  recoveredValue547 = (int)(recoveredValue503);
                              break tryExitrecoveredValue470;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue522 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue473)).spr_u2546__uFEFF__u2014_()) + ((recoveredValue479 / 2.0F))))), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue473)).spr_u3181_())));
                              com.spire.presentation.packages.sprsuja recoveredValue528 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue475)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue475)).spr_u3181_()) - ((recoveredValue483 / 2.0F))))));
                              ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2156__u2515_((com.spire.presentation.packages.sprsuja)(recoveredValue473), (com.spire.presentation.packages.sprsuja)(recoveredValue522), (com.spire.presentation.packages.sprsuja)(recoveredValue528), (com.spire.presentation.packages.sprsuja)(recoveredValue475));
                              recoveredValue543 = (com.spire.presentation.packages.sprsuja)(recoveredValue473);
                  recoveredValue544 = (com.spire.presentation.packages.sprsuja)(recoveredValue475);
                  recoveredValue545 = (float)(recoveredValue479);
                  recoveredValue546 = (float)(recoveredValue483);
                  recoveredValue547 = (int)(recoveredValue503);
                              break tryExitrecoveredValue470;
                           }
                        } catch (java.lang.Exception recoveredValue530) {
                           com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue530));
                           int recoveredValue531 = recoveredValue451;
                           int recoveredValue532 = (int)(recoveredValue181);
                           int recoveredValue533 = (int)(recoveredValue111);
                           int recoveredValue534 = (int)(recoveredValue450);
                           int recoveredValue535 = (int)(recoveredValue45);
                           int recoveredValue536 = (int)(recoveredValue46);
                           int recoveredValue537 = (int)(recoveredValue47);
                           int recoveredValue538 = (int)(recoveredValue48);
                           int recoveredValue539 = (int)(recoveredValue531);
                           int recoveredValue540 = (int)(recoveredValue451);
                           int recoveredValue541 = (int)(recoveredValue51);
                           int recoveredValue542 = (int)(recoveredValue111);
                           recoveredValue42 = recoveredValue532;
                           recoveredValue43 = recoveredValue533;
                           recoveredValue44 = recoveredValue534;
                           recoveredValue45 = recoveredValue535;
                           recoveredValue46 = recoveredValue536;
                           recoveredValue47 = recoveredValue537;
                           recoveredValue48 = recoveredValue538;
                           recoveredValue49 = recoveredValue539;
                           recoveredValue50 = recoveredValue540;
                           recoveredValue51 = recoveredValue541;
                           recoveredValue52 = recoveredValue542;
                           continue looprecoveredValue53;
                        }
                        }
                        int recoveredValue548 = recoveredValue455 + (1);
                        int recoveredValue549 = recoveredValue454 + (1);
                        int recoveredValue550 = (int)(recoveredValue549);
                        int recoveredValue551 = (int)(recoveredValue548);
                        int recoveredValue552 = (int)(recoveredValue548);
                        recoveredValue454 = recoveredValue550;
                        recoveredValue455 = recoveredValue551;
                        recoveredValue456 = recoveredValue552;
                        continue looprecoveredValue457;
                     }
                  }
            
                  }
                  int recoveredValue553 = 1;
                  int recoveredValue554 = 0;
                  int recoveredValue555 = (int)(recoveredValue409);
                  int recoveredValue556 = (int)(recoveredValue554);
                  int recoveredValue557 = (int)(0);
                  looprecoveredValue558: while (true) {
                     if (recoveredValue557 >= recoveredValue183) {
                        int recoveredValue559 = recoveredValue449;
                        int recoveredValue560 = (int)(recoveredValue181);
                        int recoveredValue561 = (int)(recoveredValue111);
                        int recoveredValue562 = (int)(recoveredValue448);
                        int recoveredValue563 = (int)(recoveredValue45);
                        int recoveredValue564 = (int)(recoveredValue46);
                        int recoveredValue565 = (int)(recoveredValue47);
                        int recoveredValue566 = (int)(recoveredValue48);
                        int recoveredValue567 = (int)(recoveredValue559);
                        int recoveredValue568 = (int)(recoveredValue449);
                        int recoveredValue569 = (int)(recoveredValue51);
                        int recoveredValue570 = (int)(recoveredValue111);
                        recoveredValue42 = recoveredValue560;
                        recoveredValue43 = recoveredValue561;
                        recoveredValue44 = recoveredValue562;
                        recoveredValue45 = recoveredValue563;
                        recoveredValue46 = recoveredValue564;
                        recoveredValue47 = recoveredValue565;
                        recoveredValue48 = recoveredValue566;
                        recoveredValue49 = recoveredValue567;
                        recoveredValue50 = recoveredValue568;
                        recoveredValue51 = recoveredValue569;
                        recoveredValue52 = recoveredValue570;
                        continue looprecoveredValue53;
                     } else {
                        com.spire.presentation.packages.sprsuja recoveredValue644;
                        com.spire.presentation.packages.sprsuja recoveredValue645;
                        float recoveredValue646;
                        float recoveredValue647;
                        int recoveredValue648;
                        tryExitrecoveredValue571: {
                  try {
                           int recoveredValue572 = (recoveredValue555 - 1);
                           com.spire.presentation.packages.sprsuja recoveredValue573 = arg2[recoveredValue572];
                           com.spire.presentation.packages.sprsuja recoveredValue574 = recoveredValue573;
                           com.spire.presentation.packages.sprsuja recoveredValue575 = arg2[recoveredValue555];
                           com.spire.presentation.packages.sprsuja recoveredValue576 = recoveredValue575;
                           float recoveredValue577 = ((com.spire.presentation.packages.sprsuja)(recoveredValue575)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue578 = ((com.spire.presentation.packages.sprsuja)(recoveredValue574)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue579 = (recoveredValue577 - recoveredValue578);
                           float recoveredValue580 = recoveredValue579;
                           float recoveredValue581 = ((com.spire.presentation.packages.sprsuja)(recoveredValue575)).spr_u3181_();
                           float recoveredValue582 = ((com.spire.presentation.packages.sprsuja)(recoveredValue574)).spr_u3181_();
                           float recoveredValue583 = (recoveredValue581 - recoveredValue582);
                           float recoveredValue584 = recoveredValue583;
                           int recoveredValue585 = com.spire.presentation.packages.sprrgga.spr_u250E__u2042__uFEFF__u2014_((float)(recoveredValue580));
                           int recoveredValue586 = com.spire.presentation.packages.sprrgga.spr_u250E__u2042__uFEFF__u2014_((float)(recoveredValue584));
                           int recoveredValue590;
                           joinrecoveredValue587: {
                     if (recoveredValue585 != recoveredValue586) {
                              recoveredValue590 = (int)(0);
                              break joinrecoveredValue587;
                           } else {
                              recoveredValue590 = (int)(1);
                              break joinrecoveredValue587;
                           }
                           }
                           int recoveredValue594;
                           joinrecoveredValue591: {
                     if (recoveredValue553 == recoveredValue590) {
                              recoveredValue594 = (int)(0);
                              break joinrecoveredValue591;
                           } else {
                              recoveredValue594 = (int)(1);
                              break joinrecoveredValue591;
                           }
                           }
                           int recoveredValue595 = recoveredValue594;
                           int recoveredValue604;
                           joinrecoveredValue596: {
                     if (recoveredValue182 != 7) {
                              recoveredValue604 = (int)(recoveredValue595);
                              break joinrecoveredValue596;
                           } else {
                              int recoveredValue601;
                              joinrecoveredValue598: {
                        if (recoveredValue595 != 0) {
                                 recoveredValue601 = (int)(0);
                                 break joinrecoveredValue598;
                              } else {
                                 recoveredValue601 = (int)(1);
                                 break joinrecoveredValue598;
                              }
                              }
                              int recoveredValue602 = recoveredValue601;
                              recoveredValue604 = (int)(recoveredValue602);
                              break joinrecoveredValue596;
                           }
                           }
                           if (recoveredValue604 == 0) {
                              com.spire.presentation.packages.sprsuja recoveredValue610 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue574)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue574)).spr_u3181_()) + ((recoveredValue584 / 2.0F))))));
                              com.spire.presentation.packages.sprsuja recoveredValue616 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue576)).spr_u2546__uFEFF__u2014_()) - ((recoveredValue580 / 2.0F))))), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue576)).spr_u3181_())));
                              ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2156__u2515_((com.spire.presentation.packages.sprsuja)(recoveredValue574), (com.spire.presentation.packages.sprsuja)(recoveredValue610), (com.spire.presentation.packages.sprsuja)(recoveredValue616), (com.spire.presentation.packages.sprsuja)(recoveredValue576));
                              recoveredValue644 = (com.spire.presentation.packages.sprsuja)(recoveredValue574);
                  recoveredValue645 = (com.spire.presentation.packages.sprsuja)(recoveredValue576);
                  recoveredValue646 = (float)(recoveredValue580);
                  recoveredValue647 = (float)(recoveredValue584);
                  recoveredValue648 = (int)(recoveredValue604);
                              break tryExitrecoveredValue571;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue623 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue574)).spr_u2546__uFEFF__u2014_()) + ((recoveredValue580 / 2.0F))))), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue574)).spr_u3181_())));
                              com.spire.presentation.packages.sprsuja recoveredValue629 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue576)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue576)).spr_u3181_()) - ((recoveredValue584 / 2.0F))))));
                              ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2156__u2515_((com.spire.presentation.packages.sprsuja)(recoveredValue574), (com.spire.presentation.packages.sprsuja)(recoveredValue623), (com.spire.presentation.packages.sprsuja)(recoveredValue629), (com.spire.presentation.packages.sprsuja)(recoveredValue576));
                              recoveredValue644 = (com.spire.presentation.packages.sprsuja)(recoveredValue574);
                  recoveredValue645 = (com.spire.presentation.packages.sprsuja)(recoveredValue576);
                  recoveredValue646 = (float)(recoveredValue580);
                  recoveredValue647 = (float)(recoveredValue584);
                  recoveredValue648 = (int)(recoveredValue604);
                              break tryExitrecoveredValue571;
                           }
                        } catch (java.lang.Exception recoveredValue631) {
                           com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue631));
                           int recoveredValue632 = recoveredValue449;
                           int recoveredValue633 = (int)(recoveredValue181);
                           int recoveredValue634 = (int)(recoveredValue111);
                           int recoveredValue635 = (int)(recoveredValue448);
                           int recoveredValue636 = (int)(recoveredValue45);
                           int recoveredValue637 = (int)(recoveredValue46);
                           int recoveredValue638 = (int)(recoveredValue47);
                           int recoveredValue639 = (int)(recoveredValue48);
                           int recoveredValue640 = (int)(recoveredValue632);
                           int recoveredValue641 = (int)(recoveredValue449);
                           int recoveredValue642 = (int)(recoveredValue51);
                           int recoveredValue643 = (int)(recoveredValue111);
                           recoveredValue42 = recoveredValue633;
                           recoveredValue43 = recoveredValue634;
                           recoveredValue44 = recoveredValue635;
                           recoveredValue45 = recoveredValue636;
                           recoveredValue46 = recoveredValue637;
                           recoveredValue47 = recoveredValue638;
                           recoveredValue48 = recoveredValue639;
                           recoveredValue49 = recoveredValue640;
                           recoveredValue50 = recoveredValue641;
                           recoveredValue51 = recoveredValue642;
                           recoveredValue52 = recoveredValue643;
                           continue looprecoveredValue53;
                        }
                        }
                        int recoveredValue649 = recoveredValue556 + (1);
                        int recoveredValue650 = recoveredValue555 + (1);
                        int recoveredValue651 = (int)(recoveredValue650);
                        int recoveredValue652 = (int)(recoveredValue649);
                        int recoveredValue653 = (int)(recoveredValue649);
                        recoveredValue555 = recoveredValue651;
                        recoveredValue556 = recoveredValue652;
                        recoveredValue557 = recoveredValue653;
                        continue looprecoveredValue558;
                     }
                  }
               } else {
                  int recoveredValue654 = recoveredValue50;
                  int recoveredValue655 = (int)(recoveredValue181);
                  int recoveredValue656 = (int)(recoveredValue111);
                  int recoveredValue657 = (int)(recoveredValue44);
                  int recoveredValue658 = (int)(recoveredValue45);
                  int recoveredValue659 = (int)(recoveredValue46);
                  int recoveredValue660 = (int)(recoveredValue47);
                  int recoveredValue661 = (int)(recoveredValue48);
                  int recoveredValue662 = (int)(recoveredValue654);
                  int recoveredValue663 = (int)(recoveredValue50);
                  int recoveredValue664 = (int)(recoveredValue51);
                  int recoveredValue665 = (int)(recoveredValue111);
                  recoveredValue42 = recoveredValue655;
                  recoveredValue43 = recoveredValue656;
                  recoveredValue44 = recoveredValue657;
                  recoveredValue45 = recoveredValue658;
                  recoveredValue46 = recoveredValue659;
                  recoveredValue47 = recoveredValue660;
                  recoveredValue48 = recoveredValue661;
                  recoveredValue49 = recoveredValue662;
                  recoveredValue50 = recoveredValue663;
                  recoveredValue51 = recoveredValue664;
                  recoveredValue52 = recoveredValue665;
                  continue looprecoveredValue53;
               }
         
               }
               if (recoveredValue180 != 0) {
                  int recoveredValue666 = (recoveredValue49 + recoveredValue180);
                  int recoveredValue667 = recoveredValue666;
                  if (recoveredValue180 != 2) {
                     int recoveredValue668 = (int)(recoveredValue667);
                     int recoveredValue706;
                     int recoveredValue707;
                     tryExitrecoveredValue669: {
               try {
                        int recoveredValue670 = (recoveredValue180 % 4);
                        if (!(recoveredValue670 == 0)) {
                           java.lang.Exception recoveredValue680 = new java.lang.Exception((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmuaa.spr_u2156__u201C_((java.lang.String)(("w\u0016H\u0019R\u0011ZXZ\u0019J\u0019\u001e\u000b[\u001fS\u001dP\f"))))))))).append((java.lang.String)((java.lang.Integer.toString((int)(recoveredValue112)))))))).toString())));
                           throw recoveredValue680;
                        }
                        if (recoveredValue44 == 0) {
                           recoveredValue706 = (int)(recoveredValue49);
               recoveredValue707 = (int)(recoveredValue667);
                           break tryExitrecoveredValue669;
                        } else {
                           int recoveredValue682 = (recoveredValue179 & 255);
                           int recoveredValue683 = (recoveredValue682 & 1);
                           if (recoveredValue683 != 1) {
                              recoveredValue706 = (int)(recoveredValue49);
               recoveredValue707 = (int)(recoveredValue667);
                              break tryExitrecoveredValue669;
                           } else {
                              int recoveredValue685 = recoveredValue667 + (1);
                              recoveredValue668 = (int)(recoveredValue685);
                              int recoveredValue686 = recoveredValue49 + (1);
                              int recoveredValue687 = (recoveredValue686 - 1);
                              com.spire.presentation.packages.sprsuja recoveredValue688 = arg2[recoveredValue687];
                              int recoveredValue689 = (recoveredValue686 - 1);
                              com.spire.presentation.packages.sprsuja recoveredValue690 = arg2[recoveredValue689];
                              ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue688), (com.spire.presentation.packages.sprsuja)(recoveredValue690));
                              recoveredValue706 = (int)(recoveredValue686);
               recoveredValue707 = (int)(recoveredValue685);
                              break tryExitrecoveredValue669;
                           }
                        }
                     } catch (java.lang.Exception recoveredValue692) {
                        int recoveredValue693 = recoveredValue668;
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue692));
                        int recoveredValue694 = recoveredValue693;
                        int recoveredValue695 = (int)(recoveredValue178);
                        int recoveredValue696 = (int)(recoveredValue111);
                        int recoveredValue697 = (int)(recoveredValue44);
                        int recoveredValue698 = (int)(recoveredValue45);
                        int recoveredValue699 = (int)(recoveredValue46);
                        int recoveredValue700 = (int)(recoveredValue47);
                        int recoveredValue701 = (int)(recoveredValue48);
                        int recoveredValue702 = (int)(recoveredValue694);
                        int recoveredValue703 = (int)(recoveredValue693);
                        int recoveredValue704 = (int)(recoveredValue51);
                        int recoveredValue705 = (int)(recoveredValue111);
                        recoveredValue42 = recoveredValue695;
                        recoveredValue43 = recoveredValue696;
                        recoveredValue44 = recoveredValue697;
                        recoveredValue45 = recoveredValue698;
                        recoveredValue46 = recoveredValue699;
                        recoveredValue47 = recoveredValue700;
                        recoveredValue48 = recoveredValue701;
                        recoveredValue49 = recoveredValue702;
                        recoveredValue50 = recoveredValue703;
                        recoveredValue51 = recoveredValue704;
                        recoveredValue52 = recoveredValue705;
                        continue looprecoveredValue53;
                     }
                     }
                     int recoveredValue708 = 0;
                     int recoveredValue709 = (int)(recoveredValue706);
                     int recoveredValue710 = (int)(recoveredValue180);
                     int recoveredValue711 = (int)(recoveredValue180);
                     looprecoveredValue712: while (true) {
                        if (recoveredValue711 <= 0) {
                           int recoveredValue713 = recoveredValue707;
                           int recoveredValue714 = (int)(recoveredValue178);
                           int recoveredValue715 = (int)(recoveredValue111);
                           int recoveredValue716 = (int)(recoveredValue708);
                           int recoveredValue717 = (int)(recoveredValue45);
                           int recoveredValue718 = (int)(recoveredValue46);
                           int recoveredValue719 = (int)(recoveredValue47);
                           int recoveredValue720 = (int)(recoveredValue48);
                           int recoveredValue721 = (int)(recoveredValue713);
                           int recoveredValue722 = (int)(recoveredValue707);
                           int recoveredValue723 = (int)(recoveredValue51);
                           int recoveredValue724 = (int)(recoveredValue111);
                           recoveredValue42 = recoveredValue714;
                           recoveredValue43 = recoveredValue715;
                           recoveredValue44 = recoveredValue716;
                           recoveredValue45 = recoveredValue717;
                           recoveredValue46 = recoveredValue718;
                           recoveredValue47 = recoveredValue719;
                           recoveredValue48 = recoveredValue720;
                           recoveredValue49 = recoveredValue721;
                           recoveredValue50 = recoveredValue722;
                           recoveredValue51 = recoveredValue723;
                           recoveredValue52 = recoveredValue724;
                           continue looprecoveredValue53;
                        } else {
                           int recoveredValue819;
                           int recoveredValue820;
                           int recoveredValue821;
                           tryExitrecoveredValue725: {
                     try {
                              com.spire.presentation.packages.sprgeja recoveredValue743 = new com.spire.presentation.packages.sprgeja((float)((((com.spire.presentation.packages.sprsuja)((arg2[recoveredValue709]))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((arg2[recoveredValue709]))).spr_u3181_())), (float)((((((com.spire.presentation.packages.sprsuja)((arg2[((recoveredValue709 + 1))]))).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)((arg2[recoveredValue709]))).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)((arg2[((recoveredValue709 + 1))]))).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)((arg2[recoveredValue709]))).spr_u3181_())))));
                              com.spire.presentation.packages.sprgeja recoveredValue744 = recoveredValue743;
                              int recoveredValue745 = (recoveredValue709 + 2);
                              com.spire.presentation.packages.sprsuja recoveredValue746 = arg2[recoveredValue745];
                              com.spire.presentation.packages.sprsuja recoveredValue747 = recoveredValue746;
                              int recoveredValue748 = (recoveredValue709 + 3);
                              com.spire.presentation.packages.sprsuja recoveredValue749 = arg2[recoveredValue748];
                              com.spire.presentation.packages.sprsuja recoveredValue750 = recoveredValue749;
                              com.spire.presentation.packages.sprsuja recoveredValue760 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprgeja)(recoveredValue744)).spr_u2580__u2509_()) + (((((com.spire.presentation.packages.sprgeja)(recoveredValue744)).spr_u222B__u00AC_()) / 2.0F))))), (float)((((((com.spire.presentation.packages.sprgeja)(recoveredValue744)).spr_u250E__u250A_()) + (((((com.spire.presentation.packages.sprgeja)(recoveredValue744)).spr_u2525__uFEFF__u2014_()) / 2.0F))))));
                              com.spire.presentation.packages.sprsuja recoveredValue761 = recoveredValue760;
                              float recoveredValue762 = ((com.spire.presentation.packages.sprsuja)(recoveredValue747)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue763 = ((com.spire.presentation.packages.sprsuja)(recoveredValue761)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue764 = (recoveredValue762 - recoveredValue763);
                              float recoveredValue765 = recoveredValue764;
                              float recoveredValue766 = ((com.spire.presentation.packages.sprsuja)(recoveredValue747)).spr_u3181_();
                              float recoveredValue767 = ((com.spire.presentation.packages.sprsuja)(recoveredValue761)).spr_u3181_();
                              float recoveredValue768 = (recoveredValue766 - recoveredValue767);
                              float recoveredValue769 = recoveredValue768;
                              float recoveredValue770 = com.spire.presentation.packages.sprbjba.spr_u2529__u322F__u20E0_((float)(recoveredValue765), (float)(recoveredValue769));
                              float recoveredValue771 = recoveredValue770;
                              float recoveredValue772 = ((com.spire.presentation.packages.sprsuja)(recoveredValue750)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue773 = ((com.spire.presentation.packages.sprsuja)(recoveredValue761)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue774 = (recoveredValue772 - recoveredValue773);
                              float recoveredValue775 = recoveredValue774;
                              float recoveredValue776 = ((com.spire.presentation.packages.sprsuja)(recoveredValue750)).spr_u3181_();
                              float recoveredValue777 = ((com.spire.presentation.packages.sprsuja)(recoveredValue761)).spr_u3181_();
                              float recoveredValue778 = (recoveredValue776 - recoveredValue777);
                              float recoveredValue779 = recoveredValue778;
                              float recoveredValue780 = com.spire.presentation.packages.sprbjba.spr_u2529__u322F__u20E0_((float)(recoveredValue775), (float)(recoveredValue779));
                              float recoveredValue781 = recoveredValue780;
                              float recoveredValue782 = recoveredValue771;
                              float recoveredValue783 = (recoveredValue781 - recoveredValue771);
                              float recoveredValue784 = recoveredValue783;
                              int recoveredValue785 = (recoveredValue783 < 0.0F ? -1 : recoveredValue783 == 0.0F ? 0 : 1);
                              if (recoveredValue785 >= 0) {
                                 int recoveredValue786 = (recoveredValue179 & 255);
                                 if (recoveredValue786 >= 5) {
                                    int recoveredValue787 = recoveredValue709 + (4);
                                    ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u25A9__u2519_((com.spire.presentation.packages.sprgeja)(recoveredValue744), (float)(recoveredValue782), (float)(recoveredValue784));
                                    int recoveredValue788 = recoveredValue710 + (-4);
                                    recoveredValue819 = (int)(recoveredValue787);
                     recoveredValue820 = (int)(recoveredValue788);
                     recoveredValue821 = (int)(recoveredValue788);
                                    break tryExitrecoveredValue725;
                                 } else {
                                    float recoveredValue790 = (recoveredValue784 - 360.0F);
                                    float recoveredValue791 = recoveredValue790;
                                    int recoveredValue792 = recoveredValue709 + (4);
                                    ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u25A9__u2519_((com.spire.presentation.packages.sprgeja)(recoveredValue744), (float)(recoveredValue782), (float)(recoveredValue791));
                                    int recoveredValue793 = recoveredValue710 + (-4);
                                    recoveredValue819 = (int)(recoveredValue792);
                     recoveredValue820 = (int)(recoveredValue793);
                     recoveredValue821 = (int)(recoveredValue793);
                                    break tryExitrecoveredValue725;
                                 }
                              } else {
                                 float recoveredValue795 = (recoveredValue784 + 360.0F);
                                 float recoveredValue796 = recoveredValue795;
                                 int recoveredValue797 = (recoveredValue179 & 255);
                                 if (recoveredValue797 >= 5) {
                                    int recoveredValue798 = recoveredValue709 + (4);
                                    ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u25A9__u2519_((com.spire.presentation.packages.sprgeja)(recoveredValue744), (float)(recoveredValue782), (float)(recoveredValue796));
                                    int recoveredValue799 = recoveredValue710 + (-4);
                                    recoveredValue819 = (int)(recoveredValue798);
                     recoveredValue820 = (int)(recoveredValue799);
                     recoveredValue821 = (int)(recoveredValue799);
                                    break tryExitrecoveredValue725;
                                 } else {
                                    float recoveredValue801 = (recoveredValue796 - 360.0F);
                                    float recoveredValue802 = recoveredValue801;
                                    int recoveredValue803 = recoveredValue709 + (4);
                                    ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u25A9__u2519_((com.spire.presentation.packages.sprgeja)(recoveredValue744), (float)(recoveredValue782), (float)(recoveredValue802));
                                    int recoveredValue804 = recoveredValue710 + (-4);
                                    recoveredValue819 = (int)(recoveredValue803);
                     recoveredValue820 = (int)(recoveredValue804);
                     recoveredValue821 = (int)(recoveredValue804);
                                    break tryExitrecoveredValue725;
                                 }
                              }
                           } catch (java.lang.Exception recoveredValue806) {
                              com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue806));
                              int recoveredValue807 = recoveredValue707;
                              int recoveredValue808 = (int)(recoveredValue178);
                              int recoveredValue809 = (int)(recoveredValue111);
                              int recoveredValue810 = (int)(recoveredValue708);
                              int recoveredValue811 = (int)(recoveredValue45);
                              int recoveredValue812 = (int)(recoveredValue46);
                              int recoveredValue813 = (int)(recoveredValue47);
                              int recoveredValue814 = (int)(recoveredValue48);
                              int recoveredValue815 = (int)(recoveredValue807);
                              int recoveredValue816 = (int)(recoveredValue707);
                              int recoveredValue817 = (int)(recoveredValue51);
                              int recoveredValue818 = (int)(recoveredValue111);
                              recoveredValue42 = recoveredValue808;
                              recoveredValue43 = recoveredValue809;
                              recoveredValue44 = recoveredValue810;
                              recoveredValue45 = recoveredValue811;
                              recoveredValue46 = recoveredValue812;
                              recoveredValue47 = recoveredValue813;
                              recoveredValue48 = recoveredValue814;
                              recoveredValue49 = recoveredValue815;
                              recoveredValue50 = recoveredValue816;
                              recoveredValue51 = recoveredValue817;
                              recoveredValue52 = recoveredValue818;
                              continue looprecoveredValue53;
                           }
                           }
                           int recoveredValue822 = (int)(recoveredValue819);
                           int recoveredValue823 = (int)(recoveredValue820);
                           int recoveredValue824 = (int)(recoveredValue821);
                           recoveredValue709 = recoveredValue822;
                           recoveredValue710 = recoveredValue823;
                           recoveredValue711 = recoveredValue824;
                           continue looprecoveredValue712;
                        }
                     }
                  } else {
                     int recoveredValue853;
                     int recoveredValue854;
                     joinrecoveredValue825: {
               if (recoveredValue44 == 0) {
                        recoveredValue853 = (int)(recoveredValue49);
               recoveredValue854 = (int)(recoveredValue667);
                        break joinrecoveredValue825;
                     } else {
                        int recoveredValue827 = (int)(recoveredValue667);
                        int recoveredValue850;
                        int recoveredValue851;
                        tryExitrecoveredValue828: {
                  try {
                           int recoveredValue829 = recoveredValue667 + (1);
                           recoveredValue827 = (int)(recoveredValue829);
                           int recoveredValue830 = recoveredValue49 + (1);
                           int recoveredValue831 = (recoveredValue830 - 1);
                           com.spire.presentation.packages.sprsuja recoveredValue832 = arg2[recoveredValue831];
                           int recoveredValue833 = (recoveredValue830 - 1);
                           com.spire.presentation.packages.sprsuja recoveredValue834 = arg2[recoveredValue833];
                           ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue832), (com.spire.presentation.packages.sprsuja)(recoveredValue834));
                           recoveredValue850 = (int)(recoveredValue830);
                  recoveredValue851 = (int)(recoveredValue829);
                           break tryExitrecoveredValue828;
                        } catch (java.lang.Exception recoveredValue836) {
                           int recoveredValue837 = recoveredValue827;
                           com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue836));
                           int recoveredValue838 = recoveredValue837;
                           int recoveredValue839 = (int)(recoveredValue178);
                           int recoveredValue840 = (int)(recoveredValue111);
                           int recoveredValue841 = (int)(recoveredValue44);
                           int recoveredValue842 = (int)(recoveredValue45);
                           int recoveredValue843 = (int)(recoveredValue46);
                           int recoveredValue844 = (int)(recoveredValue47);
                           int recoveredValue845 = (int)(recoveredValue48);
                           int recoveredValue846 = (int)(recoveredValue838);
                           int recoveredValue847 = (int)(recoveredValue837);
                           int recoveredValue848 = (int)(recoveredValue51);
                           int recoveredValue849 = (int)(recoveredValue111);
                           recoveredValue42 = recoveredValue839;
                           recoveredValue43 = recoveredValue840;
                           recoveredValue44 = recoveredValue841;
                           recoveredValue45 = recoveredValue842;
                           recoveredValue46 = recoveredValue843;
                           recoveredValue47 = recoveredValue844;
                           recoveredValue48 = recoveredValue845;
                           recoveredValue49 = recoveredValue846;
                           recoveredValue50 = recoveredValue847;
                           recoveredValue51 = recoveredValue848;
                           recoveredValue52 = recoveredValue849;
                           continue looprecoveredValue53;
                        }
                        }
                        recoveredValue853 = (int)(recoveredValue850);
               recoveredValue854 = (int)(recoveredValue851);
                        break joinrecoveredValue825;
                     }
                     }
                     int recoveredValue855 = (int)(recoveredValue44);
                     int recoveredValue856 = (int)(recoveredValue46);
                     int recoveredValue882;
                     int recoveredValue883;
                     int recoveredValue884;
                     tryExitrecoveredValue857: {
               try {
                        int recoveredValue858 = 0;
                        recoveredValue855 = (int)(recoveredValue858);
                        com.spire.presentation.packages.sprsuja recoveredValue859 = arg2[recoveredValue853];
                        float recoveredValue860 = ((com.spire.presentation.packages.sprsuja)(recoveredValue859)).spr_u2546__uFEFF__u2014_();
                        com.spire.presentation.packages.sprsuja recoveredValue861 = arg2[recoveredValue853];
                        float recoveredValue862 = ((com.spire.presentation.packages.sprsuja)(recoveredValue861)).spr_u3181_();
                        int recoveredValue863 = (recoveredValue853 + 1);
                        com.spire.presentation.packages.sprsuja recoveredValue864 = arg2[recoveredValue863];
                        float recoveredValue865 = ((com.spire.presentation.packages.sprsuja)(recoveredValue864)).spr_u2546__uFEFF__u2014_();
                        com.spire.presentation.packages.sprsuja recoveredValue866 = arg2[recoveredValue853];
                        float recoveredValue867 = ((com.spire.presentation.packages.sprsuja)(recoveredValue866)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue868 = (recoveredValue865 - recoveredValue867);
                        int recoveredValue869 = (recoveredValue853 + 1);
                        com.spire.presentation.packages.sprsuja recoveredValue870 = arg2[recoveredValue869];
                        float recoveredValue871 = ((com.spire.presentation.packages.sprsuja)(recoveredValue870)).spr_u3181_();
                        com.spire.presentation.packages.sprsuja recoveredValue872 = arg2[recoveredValue853];
                        int recoveredValue873 = recoveredValue853 + (2);
                        float recoveredValue874 = ((com.spire.presentation.packages.sprsuja)(recoveredValue872)).spr_u3181_();
                        float recoveredValue875 = (recoveredValue871 - recoveredValue874);
                        ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2542__u2519_((float)(recoveredValue860), (float)(recoveredValue862), (float)(recoveredValue868), (float)(recoveredValue875));
                        int recoveredValue876 = 1;
                        recoveredValue856 = (int)(recoveredValue876);
                        recoveredValue882 = (int)(recoveredValue858);
               recoveredValue883 = (int)(recoveredValue876);
               recoveredValue884 = (int)(recoveredValue873);
                        break tryExitrecoveredValue857;
                     } catch (java.lang.Exception recoveredValue878) {
                        int recoveredValue879 = recoveredValue855;
                        int recoveredValue880 = recoveredValue856;
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue878));
                        recoveredValue882 = (int)(recoveredValue879);
               recoveredValue883 = (int)(recoveredValue880);
               recoveredValue884 = (int)(recoveredValue853);
                        break tryExitrecoveredValue857;
                     }
                     }
                     int recoveredValue885 = recoveredValue854;
                     int recoveredValue886 = (int)(recoveredValue178);
                     int recoveredValue887 = (int)(recoveredValue111);
                     int recoveredValue888 = (int)(recoveredValue882);
                     int recoveredValue889 = (int)(recoveredValue45);
                     int recoveredValue890 = (int)(recoveredValue883);
                     int recoveredValue891 = (int)(recoveredValue47);
                     int recoveredValue892 = (int)(recoveredValue48);
                     int recoveredValue893 = (int)(recoveredValue885);
                     int recoveredValue894 = (int)(recoveredValue854);
                     int recoveredValue895 = (int)(recoveredValue51);
                     int recoveredValue896 = (int)(recoveredValue111);
                     recoveredValue42 = recoveredValue886;
                     recoveredValue43 = recoveredValue887;
                     recoveredValue44 = recoveredValue888;
                     recoveredValue45 = recoveredValue889;
                     recoveredValue46 = recoveredValue890;
                     recoveredValue47 = recoveredValue891;
                     recoveredValue48 = recoveredValue892;
                     recoveredValue49 = recoveredValue893;
                     recoveredValue50 = recoveredValue894;
                     recoveredValue51 = recoveredValue895;
                     recoveredValue52 = recoveredValue896;
                     continue looprecoveredValue53;
                  }
               } else {
                  int recoveredValue897 = recoveredValue50;
                  int recoveredValue898 = (int)(recoveredValue178);
                  int recoveredValue899 = (int)(recoveredValue111);
                  int recoveredValue900 = (int)(recoveredValue44);
                  int recoveredValue901 = (int)(recoveredValue45);
                  int recoveredValue902 = (int)(recoveredValue46);
                  int recoveredValue903 = (int)(recoveredValue47);
                  int recoveredValue904 = (int)(recoveredValue48);
                  int recoveredValue905 = (int)(recoveredValue897);
                  int recoveredValue906 = (int)(recoveredValue50);
                  int recoveredValue907 = (int)(recoveredValue51);
                  int recoveredValue908 = (int)(recoveredValue111);
                  recoveredValue42 = recoveredValue898;
                  recoveredValue43 = recoveredValue899;
                  recoveredValue44 = recoveredValue900;
                  recoveredValue45 = recoveredValue901;
                  recoveredValue46 = recoveredValue902;
                  recoveredValue47 = recoveredValue903;
                  recoveredValue48 = recoveredValue904;
                  recoveredValue49 = recoveredValue905;
                  recoveredValue50 = recoveredValue906;
                  recoveredValue51 = recoveredValue907;
                  recoveredValue52 = recoveredValue908;
                  continue looprecoveredValue53;
               }
         
               }
               int recoveredValue909 = (recoveredValue49 + recoveredValue177);
               int recoveredValue910 = recoveredValue909;
               int recoveredValue911 = recoveredValue50;
               int recoveredValue912 = (int)(recoveredValue175);
               int recoveredValue913 = (int)(recoveredValue111);
               int recoveredValue914 = (int)(recoveredValue44);
               int recoveredValue915 = (int)(recoveredValue45);
               int recoveredValue916 = (int)(recoveredValue46);
               int recoveredValue917 = (int)(recoveredValue47);
               int recoveredValue918 = (int)(recoveredValue48);
               int recoveredValue919 = (int)(recoveredValue911);
               int recoveredValue920 = (int)(recoveredValue50);
               int recoveredValue921 = (int)(recoveredValue51);
               int recoveredValue922 = (int)(recoveredValue111);
               recoveredValue42 = recoveredValue912;
               recoveredValue43 = recoveredValue913;
               recoveredValue44 = recoveredValue914;
               recoveredValue45 = recoveredValue915;
               recoveredValue46 = recoveredValue916;
               recoveredValue47 = recoveredValue917;
               recoveredValue48 = recoveredValue918;
               recoveredValue49 = recoveredValue919;
               recoveredValue50 = recoveredValue920;
               recoveredValue51 = recoveredValue921;
               recoveredValue52 = recoveredValue922;
               continue looprecoveredValue53;
         
               }
               int recoveredValue923 = (int)(recoveredValue172);
               int recoveredValue924 = (int)(recoveredValue44);
               int recoveredValue925 = (int)(recoveredValue46);
               int recoveredValue926 = (int)(recoveredValue47);
               int recoveredValue927 = (int)(recoveredValue48);
               int recoveredValue928 = (int)(recoveredValue49);
               int recoveredValue929 = (int)(recoveredValue50);
               int recoveredValue930 = (int)(recoveredValue174);
               int recoveredValue931 = (int)(recoveredValue174);
               looprecoveredValue932: while (true) {
                  if (0 != 0) {
                     int recoveredValue933 = (int)(recoveredValue923);
                     int recoveredValue934 = (int)(recoveredValue924);
                     int recoveredValue935 = (int)(recoveredValue925);
                     int recoveredValue936 = (int)(recoveredValue926);
                     int recoveredValue937 = (int)(recoveredValue927);
                     int recoveredValue938 = (int)(recoveredValue928);
                     int recoveredValue939 = (int)(recoveredValue929);
                     int recoveredValue940 = (int)(recoveredValue930);
                     int recoveredValue941 = (int)(recoveredValue931);
                     recoveredValue923 = recoveredValue933;
                     recoveredValue924 = recoveredValue934;
                     recoveredValue925 = recoveredValue935;
                     recoveredValue926 = recoveredValue936;
                     recoveredValue927 = recoveredValue937;
                     recoveredValue928 = recoveredValue938;
                     recoveredValue929 = recoveredValue939;
                     recoveredValue930 = recoveredValue940;
                     recoveredValue931 = recoveredValue941;
                     continue looprecoveredValue932;
                  } else {
                     int recoveredValue942 = recoveredValue931;
                     int recoveredValue943 = recoveredValue929;
                     int recoveredValue944 = (int)(recoveredValue942);
                     int recoveredValue945 = (int)(recoveredValue111);
                     int recoveredValue946 = (int)(recoveredValue924);
                     int recoveredValue947 = (int)(recoveredValue45);
                     int recoveredValue948 = (int)(recoveredValue925);
                     int recoveredValue949 = (int)(recoveredValue926);
                     int recoveredValue950 = (int)(recoveredValue927);
                     int recoveredValue951 = (int)(recoveredValue943);
                     int recoveredValue952 = (int)(recoveredValue929);
                     int recoveredValue953 = (int)(recoveredValue51);
                     int recoveredValue954 = (int)(recoveredValue111);
                     recoveredValue42 = recoveredValue944;
                     recoveredValue43 = recoveredValue945;
                     recoveredValue44 = recoveredValue946;
                     recoveredValue45 = recoveredValue947;
                     recoveredValue46 = recoveredValue948;
                     recoveredValue47 = recoveredValue949;
                     recoveredValue48 = recoveredValue950;
                     recoveredValue49 = recoveredValue951;
                     recoveredValue50 = recoveredValue952;
                     recoveredValue51 = recoveredValue953;
                     recoveredValue52 = recoveredValue954;
                     continue looprecoveredValue53;
                  }
               }
         
         
               }
               int recoveredValue955 = (int)(recoveredValue46);
               int recoveredValue965;
               int recoveredValue966;
               tryExitrecoveredValue956: {
         tryExitrecoveredValue957: {
         try {
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2512__u2515_();
                  int recoveredValue958 = 1;
                  recoveredValue955 = (int)(recoveredValue958);
                  int recoveredValue959 = ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2528__u2519_();
                  if (recoveredValue959 <= 0) {
                     recoveredValue966 = (int)(recoveredValue958);
                     break tryExitrecoveredValue957;
                  } else {
                     recoveredValue965 = (int)(recoveredValue958);
                     break tryExitrecoveredValue956;
                  }
               } catch (java.lang.Exception recoveredValue962) {
                  int recoveredValue963 = recoveredValue955;
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue962));
                  recoveredValue966 = (int)(recoveredValue963);
                  break tryExitrecoveredValue957;
               }
               }
               int recoveredValue967 = recoveredValue50;
               int recoveredValue968 = (int)(recoveredValue42);
               int recoveredValue969 = (int)(recoveredValue109);
               int recoveredValue970 = (int)(recoveredValue44);
               int recoveredValue971 = (int)(recoveredValue45);
               int recoveredValue972 = (int)(recoveredValue966);
               int recoveredValue973 = (int)(recoveredValue47);
               int recoveredValue974 = (int)(recoveredValue48);
               int recoveredValue975 = (int)(recoveredValue967);
               int recoveredValue976 = (int)(recoveredValue50);
               int recoveredValue977 = (int)(recoveredValue51);
               int recoveredValue978 = (int)(recoveredValue109);
               recoveredValue42 = recoveredValue968;
               recoveredValue43 = recoveredValue969;
               recoveredValue44 = recoveredValue970;
               recoveredValue45 = recoveredValue971;
               recoveredValue46 = recoveredValue972;
               recoveredValue47 = recoveredValue973;
               recoveredValue48 = recoveredValue974;
               recoveredValue49 = recoveredValue975;
               recoveredValue50 = recoveredValue976;
               recoveredValue51 = recoveredValue977;
               recoveredValue52 = recoveredValue978;
               continue looprecoveredValue53;
         
               }
               int recoveredValue979 = 1;
               int recoveredValue980 = recoveredValue50;
               int recoveredValue981 = (int)(recoveredValue42);
               int recoveredValue982 = (int)(recoveredValue109);
               int recoveredValue983 = (int)(recoveredValue44);
               int recoveredValue984 = (int)(recoveredValue979);
               int recoveredValue985 = (int)(recoveredValue965);
               int recoveredValue986 = (int)(recoveredValue47);
               int recoveredValue987 = (int)(recoveredValue48);
               int recoveredValue988 = (int)(recoveredValue980);
               int recoveredValue989 = (int)(recoveredValue50);
               int recoveredValue990 = (int)(recoveredValue51);
               int recoveredValue991 = (int)(recoveredValue109);
               recoveredValue42 = recoveredValue981;
               recoveredValue43 = recoveredValue982;
               recoveredValue44 = recoveredValue983;
               recoveredValue45 = recoveredValue984;
               recoveredValue46 = recoveredValue985;
               recoveredValue47 = recoveredValue986;
               recoveredValue48 = recoveredValue987;
               recoveredValue49 = recoveredValue988;
               recoveredValue50 = recoveredValue989;
               recoveredValue51 = recoveredValue990;
               recoveredValue52 = recoveredValue991;
               continue looprecoveredValue53;
         
         
               }
               int recoveredValue992 = (int)(recoveredValue45);
               int recoveredValue993 = (int)(recoveredValue46);
               int recoveredValue1035;
               int recoveredValue1036;
               int recoveredValue1037;
               int recoveredValue1038;
               int recoveredValue1039;
               int recoveredValue1040;
               int recoveredValue1041;
               int recoveredValue1042;
               int recoveredValue1043;
               int recoveredValue1044;
               int recoveredValue1045;
               int recoveredValue1046;
               int recoveredValue1047;
               int recoveredValue1048;
               int recoveredValue1049;
               int recoveredValue1050;
               int recoveredValue1051;
               int recoveredValue1052;
               tryExitrecoveredValue994: {
         tryExitrecoveredValue995: {
         tryExitrecoveredValue996: {
         tryExitrecoveredValue997: {
         tryExitrecoveredValue998: {
         tryExitrecoveredValue999: {
         tryExitrecoveredValue1000: {
         tryExitrecoveredValue1001: {
         tryExitrecoveredValue1002: {
         try {
                  int recoveredValue1003 = ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2528__u2519_();
                  if (recoveredValue1003 != 0) {
                     int recoveredValue1016;
                     joinrecoveredValue1004: {
               if (recoveredValue46 != 0) {
                        recoveredValue1016 = (int)(recoveredValue46);
                        break joinrecoveredValue1004;
                     } else {
                        int recoveredValue1006 = ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2528__u2519_();
                        if (recoveredValue1006 <= 1) {
                           recoveredValue1016 = (int)(recoveredValue46);
                           break joinrecoveredValue1004;
                        } else {
                           com.spire.presentation.packages.sprsuja[] recoveredValue1008 = ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u258D__u2515_();
                           int recoveredValue1009 = ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2528__u2519_();
                           int recoveredValue1010 = (recoveredValue1009 - 1);
                           com.spire.presentation.packages.sprsuja recoveredValue1011 = recoveredValue1008[recoveredValue1010];
                           com.spire.presentation.packages.sprsuja recoveredValue1012 = arg2[recoveredValue51];
                           if (((java.lang.Object)(recoveredValue1011)) != ((java.lang.Object)(recoveredValue1012))) {
                              recoveredValue1016 = (int)(recoveredValue46);
                              break joinrecoveredValue1004;
                           } else {
                              int recoveredValue1014 = 1;
                              recoveredValue993 = (int)(recoveredValue1014);
                              ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2512__u2515_();
                              recoveredValue1016 = (int)(recoveredValue1014);
                              break joinrecoveredValue1004;
                           }
                        }
                     }
                     }
                     int recoveredValue1017 = (recoveredValue45 | recoveredValue1016);
                     int recoveredValue1018 = recoveredValue1017;
                     recoveredValue992 = (int)(recoveredValue1018);
                     if (recoveredValue47 != 0) {
                        recoveredValue1047 = (int)(recoveredValue1018);
         recoveredValue1048 = (int)(recoveredValue1016);
                        break tryExitrecoveredValue1000;
                     } else {
                        arg5[0] = ((1 & 1) != 0);
                        int recoveredValue1020 = (recoveredValue108 & 65535);
                        int recoveredValue1021 = (recoveredValue1020 & 15);
                        switch ((int)(recoveredValue1021)) {
                           case 0: default: {
                           com.spire.presentation.packages.sprshba recoveredValue1022 = com.spire.presentation.packages.sprshba.spr_u201C_;
                           ((java.lang.Object[])(arg3))[0] = recoveredValue1022;
                           recoveredValue1049 = (int)(recoveredValue1018);
         recoveredValue1050 = (int)(recoveredValue1016);
                           break tryExitrecoveredValue1001;
                           }
                           case 1: {
                           recoveredValue1035 = (int)(recoveredValue1018);
         recoveredValue1036 = (int)(recoveredValue1016);
                           break tryExitrecoveredValue994;
                           }
                           case 2: {
                           recoveredValue1037 = (int)(recoveredValue1018);
         recoveredValue1038 = (int)(recoveredValue1016);
                           break tryExitrecoveredValue995;
                           }
                           case 3: {
                           recoveredValue1039 = (int)(recoveredValue1018);
         recoveredValue1040 = (int)(recoveredValue1016);
                           break tryExitrecoveredValue996;
                           }
                           case 4: {
                           recoveredValue1041 = (int)(recoveredValue1018);
         recoveredValue1042 = (int)(recoveredValue1016);
                           break tryExitrecoveredValue997;
                           }
                           case 5: {
                           recoveredValue1043 = (int)(recoveredValue1018);
         recoveredValue1044 = (int)(recoveredValue1016);
                           break tryExitrecoveredValue998;
                           }
                           case 6: {
                           recoveredValue1045 = (int)(recoveredValue1018);
         recoveredValue1046 = (int)(recoveredValue1016);
                           break tryExitrecoveredValue999;
                           }
                        }
                     }
                  } else {
                     recoveredValue1051 = (int)(recoveredValue45);
         recoveredValue1052 = (int)(recoveredValue46);
                     break tryExitrecoveredValue1002;
                  }
               } catch (java.lang.Exception recoveredValue1031) {
                  int recoveredValue1032 = recoveredValue992;
                  int recoveredValue1033 = recoveredValue993;
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1031));
                  recoveredValue1051 = (int)(recoveredValue1032);
         recoveredValue1052 = (int)(recoveredValue1033);
                  break tryExitrecoveredValue1002;
               }
               }
               int recoveredValue1053 = recoveredValue50;
               int recoveredValue1054 = (int)(recoveredValue42);
               int recoveredValue1055 = (int)(recoveredValue107);
               int recoveredValue1056 = (int)(recoveredValue44);
               int recoveredValue1057 = (int)(recoveredValue1051);
               int recoveredValue1058 = (int)(recoveredValue1052);
               int recoveredValue1059 = (int)(recoveredValue47);
               int recoveredValue1060 = (int)(recoveredValue48);
               int recoveredValue1061 = (int)(recoveredValue1053);
               int recoveredValue1062 = (int)(recoveredValue50);
               int recoveredValue1063 = (int)(recoveredValue51);
               int recoveredValue1064 = (int)(recoveredValue107);
               recoveredValue42 = recoveredValue1054;
               recoveredValue43 = recoveredValue1055;
               recoveredValue44 = recoveredValue1056;
               recoveredValue45 = recoveredValue1057;
               recoveredValue46 = recoveredValue1058;
               recoveredValue47 = recoveredValue1059;
               recoveredValue48 = recoveredValue1060;
               recoveredValue49 = recoveredValue1061;
               recoveredValue50 = recoveredValue1062;
               recoveredValue51 = recoveredValue1063;
               recoveredValue52 = recoveredValue1064;
               continue looprecoveredValue53;
         
               }
               try {
                  int recoveredValue1065 = (recoveredValue108 & 65535);
                  int recoveredValue1066 = (recoveredValue1065 & 16);
                  joinrecoveredValue1067: {
            if (recoveredValue1066 != 0) {
                     com.spire.presentation.packages.sproiba recoveredValue1068 = com.spire.presentation.packages.sproiba.spr_u201D_;
                     ((java.lang.Object[])(arg4))[0] = recoveredValue1068;
                     
                     break joinrecoveredValue1067;
                  } else {
                     if (recoveredValue48 != 0) {
                        com.spire.presentation.packages.sproiba recoveredValue1070 = com.spire.presentation.packages.sproiba.spr_u201D_;
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1070;
                        
                        break joinrecoveredValue1067;
                     } else {
                        int recoveredValue1072 = (recoveredValue108 & 65535);
                        int recoveredValue1073 = (recoveredValue1072 & 32);
                        com.spire.presentation.packages.sproiba recoveredValue1079;
                        joinrecoveredValue1074: {
                  if (recoveredValue1073 == 0) {
                           com.spire.presentation.packages.sproiba recoveredValue1075 = com.spire.presentation.packages.sproiba.spr_u2031_;
                           recoveredValue1079 = (com.spire.presentation.packages.sproiba)(recoveredValue1075);
                           break joinrecoveredValue1074;
                        } else {
                           com.spire.presentation.packages.sproiba recoveredValue1077 = com.spire.presentation.packages.sproiba.spr_u2020_;
                           recoveredValue1079 = (com.spire.presentation.packages.sproiba)(recoveredValue1077);
                           break joinrecoveredValue1074;
                        }
                        }
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1079;
                        
                        break joinrecoveredValue1067;
                     }
                  }
                  }
                  int recoveredValue1081 = (recoveredValue108 & 65535);
                  int recoveredValue1082 = (recoveredValue1081 & 256);
                  int recoveredValue1086;
                  joinrecoveredValue1083: {
            if (recoveredValue1082 != 0) {
                     recoveredValue1086 = (int)(0);
                     break joinrecoveredValue1083;
                  } else {
                     recoveredValue1086 = (int)(1);
                     break joinrecoveredValue1083;
                  }
                  }
                  arg6[0] = ((recoveredValue1086 & 1) != 0);
                  com.spire.presentation.packages.sprghba recoveredValue1087 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1087)).spr_u201D_ = recoveredValue50;
                  com.spire.presentation.packages.sprghba recoveredValue1088 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1088)).spr_u2031_ = recoveredValue107;
                  return (com.spire.presentation.packages.sprdrja)(recoveredValue24);
               } catch (java.lang.Exception recoveredValue1089) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1089));
                  int recoveredValue1090 = recoveredValue50;
                  int recoveredValue1091 = (int)(recoveredValue42);
                  int recoveredValue1092 = (int)(recoveredValue107);
                  int recoveredValue1093 = (int)(recoveredValue44);
                  int recoveredValue1094 = (int)(recoveredValue1049);
                  int recoveredValue1095 = (int)(recoveredValue1050);
                  int recoveredValue1096 = (int)(recoveredValue47);
                  int recoveredValue1097 = (int)(recoveredValue48);
                  int recoveredValue1098 = (int)(recoveredValue1090);
                  int recoveredValue1099 = (int)(recoveredValue50);
                  int recoveredValue1100 = (int)(recoveredValue51);
                  int recoveredValue1101 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1091;
                  recoveredValue43 = recoveredValue1092;
                  recoveredValue44 = recoveredValue1093;
                  recoveredValue45 = recoveredValue1094;
                  recoveredValue46 = recoveredValue1095;
                  recoveredValue47 = recoveredValue1096;
                  recoveredValue48 = recoveredValue1097;
                  recoveredValue49 = recoveredValue1098;
                  recoveredValue50 = recoveredValue1099;
                  recoveredValue51 = recoveredValue1100;
                  recoveredValue52 = recoveredValue1101;
                  continue looprecoveredValue53;
               }
         
               }
               tryExitrecoveredValue1102: {
         try {
                  com.spire.presentation.packages.sprshba recoveredValue1103 = com.spire.presentation.packages.sprshba.spr_u2031_;
                  ((java.lang.Object[])(arg3))[0] = recoveredValue1103;
                  
                  break tryExitrecoveredValue1102;
               } catch (java.lang.Exception recoveredValue1105) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1105));
                  int recoveredValue1106 = recoveredValue50;
                  int recoveredValue1107 = (int)(recoveredValue42);
                  int recoveredValue1108 = (int)(recoveredValue107);
                  int recoveredValue1109 = (int)(recoveredValue44);
                  int recoveredValue1110 = (int)(recoveredValue1047);
                  int recoveredValue1111 = (int)(recoveredValue1048);
                  int recoveredValue1112 = (int)(recoveredValue47);
                  int recoveredValue1113 = (int)(recoveredValue48);
                  int recoveredValue1114 = (int)(recoveredValue1106);
                  int recoveredValue1115 = (int)(recoveredValue50);
                  int recoveredValue1116 = (int)(recoveredValue51);
                  int recoveredValue1117 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1107;
                  recoveredValue43 = recoveredValue1108;
                  recoveredValue44 = recoveredValue1109;
                  recoveredValue45 = recoveredValue1110;
                  recoveredValue46 = recoveredValue1111;
                  recoveredValue47 = recoveredValue1112;
                  recoveredValue48 = recoveredValue1113;
                  recoveredValue49 = recoveredValue1114;
                  recoveredValue50 = recoveredValue1115;
                  recoveredValue51 = recoveredValue1116;
                  recoveredValue52 = recoveredValue1117;
                  continue looprecoveredValue53;
               }
               }
               try {
                  int recoveredValue1118 = (recoveredValue108 & 65535);
                  int recoveredValue1119 = (recoveredValue1118 & 16);
                  joinrecoveredValue1120: {
            if (recoveredValue1119 != 0) {
                     com.spire.presentation.packages.sproiba recoveredValue1121 = com.spire.presentation.packages.sproiba.spr_u201D_;
                     ((java.lang.Object[])(arg4))[0] = recoveredValue1121;
                     
                     break joinrecoveredValue1120;
                  } else {
                     if (recoveredValue48 != 0) {
                        com.spire.presentation.packages.sproiba recoveredValue1123 = com.spire.presentation.packages.sproiba.spr_u201D_;
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1123;
                        
                        break joinrecoveredValue1120;
                     } else {
                        int recoveredValue1125 = (recoveredValue108 & 65535);
                        int recoveredValue1126 = (recoveredValue1125 & 32);
                        com.spire.presentation.packages.sproiba recoveredValue1132;
                        joinrecoveredValue1127: {
                  if (recoveredValue1126 == 0) {
                           com.spire.presentation.packages.sproiba recoveredValue1128 = com.spire.presentation.packages.sproiba.spr_u2031_;
                           recoveredValue1132 = (com.spire.presentation.packages.sproiba)(recoveredValue1128);
                           break joinrecoveredValue1127;
                        } else {
                           com.spire.presentation.packages.sproiba recoveredValue1130 = com.spire.presentation.packages.sproiba.spr_u2020_;
                           recoveredValue1132 = (com.spire.presentation.packages.sproiba)(recoveredValue1130);
                           break joinrecoveredValue1127;
                        }
                        }
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1132;
                        
                        break joinrecoveredValue1120;
                     }
                  }
                  }
                  int recoveredValue1134 = (recoveredValue108 & 65535);
                  int recoveredValue1135 = (recoveredValue1134 & 256);
                  int recoveredValue1139;
                  joinrecoveredValue1136: {
            if (recoveredValue1135 != 0) {
                     recoveredValue1139 = (int)(0);
                     break joinrecoveredValue1136;
                  } else {
                     recoveredValue1139 = (int)(1);
                     break joinrecoveredValue1136;
                  }
                  }
                  arg6[0] = ((recoveredValue1139 & 1) != 0);
                  com.spire.presentation.packages.sprghba recoveredValue1140 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1140)).spr_u201D_ = recoveredValue50;
                  com.spire.presentation.packages.sprghba recoveredValue1141 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1141)).spr_u2031_ = recoveredValue107;
                  return (com.spire.presentation.packages.sprdrja)(recoveredValue24);
               } catch (java.lang.Exception recoveredValue1142) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1142));
                  int recoveredValue1143 = recoveredValue50;
                  int recoveredValue1144 = (int)(recoveredValue42);
                  int recoveredValue1145 = (int)(recoveredValue107);
                  int recoveredValue1146 = (int)(recoveredValue44);
                  int recoveredValue1147 = (int)(recoveredValue1047);
                  int recoveredValue1148 = (int)(recoveredValue1048);
                  int recoveredValue1149 = (int)(recoveredValue47);
                  int recoveredValue1150 = (int)(recoveredValue48);
                  int recoveredValue1151 = (int)(recoveredValue1143);
                  int recoveredValue1152 = (int)(recoveredValue50);
                  int recoveredValue1153 = (int)(recoveredValue51);
                  int recoveredValue1154 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1144;
                  recoveredValue43 = recoveredValue1145;
                  recoveredValue44 = recoveredValue1146;
                  recoveredValue45 = recoveredValue1147;
                  recoveredValue46 = recoveredValue1148;
                  recoveredValue47 = recoveredValue1149;
                  recoveredValue48 = recoveredValue1150;
                  recoveredValue49 = recoveredValue1151;
                  recoveredValue50 = recoveredValue1152;
                  recoveredValue51 = recoveredValue1153;
                  recoveredValue52 = recoveredValue1154;
                  continue looprecoveredValue53;
               }
         
               }
               tryExitrecoveredValue1155: {
         try {
                  com.spire.presentation.packages.sprshba recoveredValue1156 = com.spire.presentation.packages.sprshba.spr_u2026_;
                  ((java.lang.Object[])(arg3))[0] = recoveredValue1156;
                  
                  break tryExitrecoveredValue1155;
               } catch (java.lang.Exception recoveredValue1158) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1158));
                  int recoveredValue1159 = recoveredValue50;
                  int recoveredValue1160 = (int)(recoveredValue42);
                  int recoveredValue1161 = (int)(recoveredValue107);
                  int recoveredValue1162 = (int)(recoveredValue44);
                  int recoveredValue1163 = (int)(recoveredValue1045);
                  int recoveredValue1164 = (int)(recoveredValue1046);
                  int recoveredValue1165 = (int)(recoveredValue47);
                  int recoveredValue1166 = (int)(recoveredValue48);
                  int recoveredValue1167 = (int)(recoveredValue1159);
                  int recoveredValue1168 = (int)(recoveredValue50);
                  int recoveredValue1169 = (int)(recoveredValue51);
                  int recoveredValue1170 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1160;
                  recoveredValue43 = recoveredValue1161;
                  recoveredValue44 = recoveredValue1162;
                  recoveredValue45 = recoveredValue1163;
                  recoveredValue46 = recoveredValue1164;
                  recoveredValue47 = recoveredValue1165;
                  recoveredValue48 = recoveredValue1166;
                  recoveredValue49 = recoveredValue1167;
                  recoveredValue50 = recoveredValue1168;
                  recoveredValue51 = recoveredValue1169;
                  recoveredValue52 = recoveredValue1170;
                  continue looprecoveredValue53;
               }
               }
               try {
                  int recoveredValue1171 = (recoveredValue108 & 65535);
                  int recoveredValue1172 = (recoveredValue1171 & 16);
                  joinrecoveredValue1173: {
            if (recoveredValue1172 != 0) {
                     com.spire.presentation.packages.sproiba recoveredValue1174 = com.spire.presentation.packages.sproiba.spr_u201D_;
                     ((java.lang.Object[])(arg4))[0] = recoveredValue1174;
                     
                     break joinrecoveredValue1173;
                  } else {
                     if (recoveredValue48 != 0) {
                        com.spire.presentation.packages.sproiba recoveredValue1176 = com.spire.presentation.packages.sproiba.spr_u201D_;
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1176;
                        
                        break joinrecoveredValue1173;
                     } else {
                        int recoveredValue1178 = (recoveredValue108 & 65535);
                        int recoveredValue1179 = (recoveredValue1178 & 32);
                        com.spire.presentation.packages.sproiba recoveredValue1185;
                        joinrecoveredValue1180: {
                  if (recoveredValue1179 == 0) {
                           com.spire.presentation.packages.sproiba recoveredValue1181 = com.spire.presentation.packages.sproiba.spr_u2031_;
                           recoveredValue1185 = (com.spire.presentation.packages.sproiba)(recoveredValue1181);
                           break joinrecoveredValue1180;
                        } else {
                           com.spire.presentation.packages.sproiba recoveredValue1183 = com.spire.presentation.packages.sproiba.spr_u2020_;
                           recoveredValue1185 = (com.spire.presentation.packages.sproiba)(recoveredValue1183);
                           break joinrecoveredValue1180;
                        }
                        }
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1185;
                        
                        break joinrecoveredValue1173;
                     }
                  }
                  }
                  int recoveredValue1187 = (recoveredValue108 & 65535);
                  int recoveredValue1188 = (recoveredValue1187 & 256);
                  int recoveredValue1192;
                  joinrecoveredValue1189: {
            if (recoveredValue1188 != 0) {
                     recoveredValue1192 = (int)(0);
                     break joinrecoveredValue1189;
                  } else {
                     recoveredValue1192 = (int)(1);
                     break joinrecoveredValue1189;
                  }
                  }
                  arg6[0] = ((recoveredValue1192 & 1) != 0);
                  com.spire.presentation.packages.sprghba recoveredValue1193 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1193)).spr_u201D_ = recoveredValue50;
                  com.spire.presentation.packages.sprghba recoveredValue1194 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1194)).spr_u2031_ = recoveredValue107;
                  return (com.spire.presentation.packages.sprdrja)(recoveredValue24);
               } catch (java.lang.Exception recoveredValue1195) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1195));
                  int recoveredValue1196 = recoveredValue50;
                  int recoveredValue1197 = (int)(recoveredValue42);
                  int recoveredValue1198 = (int)(recoveredValue107);
                  int recoveredValue1199 = (int)(recoveredValue44);
                  int recoveredValue1200 = (int)(recoveredValue1045);
                  int recoveredValue1201 = (int)(recoveredValue1046);
                  int recoveredValue1202 = (int)(recoveredValue47);
                  int recoveredValue1203 = (int)(recoveredValue48);
                  int recoveredValue1204 = (int)(recoveredValue1196);
                  int recoveredValue1205 = (int)(recoveredValue50);
                  int recoveredValue1206 = (int)(recoveredValue51);
                  int recoveredValue1207 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1197;
                  recoveredValue43 = recoveredValue1198;
                  recoveredValue44 = recoveredValue1199;
                  recoveredValue45 = recoveredValue1200;
                  recoveredValue46 = recoveredValue1201;
                  recoveredValue47 = recoveredValue1202;
                  recoveredValue48 = recoveredValue1203;
                  recoveredValue49 = recoveredValue1204;
                  recoveredValue50 = recoveredValue1205;
                  recoveredValue51 = recoveredValue1206;
                  recoveredValue52 = recoveredValue1207;
                  continue looprecoveredValue53;
               }
         
               }
               tryExitrecoveredValue1208: {
         try {
                  com.spire.presentation.packages.sprshba recoveredValue1209 = com.spire.presentation.packages.sprshba.spr_u2018_;
                  ((java.lang.Object[])(arg3))[0] = recoveredValue1209;
                  
                  break tryExitrecoveredValue1208;
               } catch (java.lang.Exception recoveredValue1211) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1211));
                  int recoveredValue1212 = recoveredValue50;
                  int recoveredValue1213 = (int)(recoveredValue42);
                  int recoveredValue1214 = (int)(recoveredValue107);
                  int recoveredValue1215 = (int)(recoveredValue44);
                  int recoveredValue1216 = (int)(recoveredValue1043);
                  int recoveredValue1217 = (int)(recoveredValue1044);
                  int recoveredValue1218 = (int)(recoveredValue47);
                  int recoveredValue1219 = (int)(recoveredValue48);
                  int recoveredValue1220 = (int)(recoveredValue1212);
                  int recoveredValue1221 = (int)(recoveredValue50);
                  int recoveredValue1222 = (int)(recoveredValue51);
                  int recoveredValue1223 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1213;
                  recoveredValue43 = recoveredValue1214;
                  recoveredValue44 = recoveredValue1215;
                  recoveredValue45 = recoveredValue1216;
                  recoveredValue46 = recoveredValue1217;
                  recoveredValue47 = recoveredValue1218;
                  recoveredValue48 = recoveredValue1219;
                  recoveredValue49 = recoveredValue1220;
                  recoveredValue50 = recoveredValue1221;
                  recoveredValue51 = recoveredValue1222;
                  recoveredValue52 = recoveredValue1223;
                  continue looprecoveredValue53;
               }
               }
               try {
                  int recoveredValue1224 = (recoveredValue108 & 65535);
                  int recoveredValue1225 = (recoveredValue1224 & 16);
                  joinrecoveredValue1226: {
            if (recoveredValue1225 != 0) {
                     com.spire.presentation.packages.sproiba recoveredValue1227 = com.spire.presentation.packages.sproiba.spr_u201D_;
                     ((java.lang.Object[])(arg4))[0] = recoveredValue1227;
                     
                     break joinrecoveredValue1226;
                  } else {
                     if (recoveredValue48 != 0) {
                        com.spire.presentation.packages.sproiba recoveredValue1229 = com.spire.presentation.packages.sproiba.spr_u201D_;
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1229;
                        
                        break joinrecoveredValue1226;
                     } else {
                        int recoveredValue1231 = (recoveredValue108 & 65535);
                        int recoveredValue1232 = (recoveredValue1231 & 32);
                        com.spire.presentation.packages.sproiba recoveredValue1238;
                        joinrecoveredValue1233: {
                  if (recoveredValue1232 == 0) {
                           com.spire.presentation.packages.sproiba recoveredValue1234 = com.spire.presentation.packages.sproiba.spr_u2031_;
                           recoveredValue1238 = (com.spire.presentation.packages.sproiba)(recoveredValue1234);
                           break joinrecoveredValue1233;
                        } else {
                           com.spire.presentation.packages.sproiba recoveredValue1236 = com.spire.presentation.packages.sproiba.spr_u2020_;
                           recoveredValue1238 = (com.spire.presentation.packages.sproiba)(recoveredValue1236);
                           break joinrecoveredValue1233;
                        }
                        }
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1238;
                        
                        break joinrecoveredValue1226;
                     }
                  }
                  }
                  int recoveredValue1240 = (recoveredValue108 & 65535);
                  int recoveredValue1241 = (recoveredValue1240 & 256);
                  int recoveredValue1245;
                  joinrecoveredValue1242: {
            if (recoveredValue1241 != 0) {
                     recoveredValue1245 = (int)(0);
                     break joinrecoveredValue1242;
                  } else {
                     recoveredValue1245 = (int)(1);
                     break joinrecoveredValue1242;
                  }
                  }
                  arg6[0] = ((recoveredValue1245 & 1) != 0);
                  com.spire.presentation.packages.sprghba recoveredValue1246 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1246)).spr_u201D_ = recoveredValue50;
                  com.spire.presentation.packages.sprghba recoveredValue1247 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1247)).spr_u2031_ = recoveredValue107;
                  return (com.spire.presentation.packages.sprdrja)(recoveredValue24);
               } catch (java.lang.Exception recoveredValue1248) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1248));
                  int recoveredValue1249 = recoveredValue50;
                  int recoveredValue1250 = (int)(recoveredValue42);
                  int recoveredValue1251 = (int)(recoveredValue107);
                  int recoveredValue1252 = (int)(recoveredValue44);
                  int recoveredValue1253 = (int)(recoveredValue1043);
                  int recoveredValue1254 = (int)(recoveredValue1044);
                  int recoveredValue1255 = (int)(recoveredValue47);
                  int recoveredValue1256 = (int)(recoveredValue48);
                  int recoveredValue1257 = (int)(recoveredValue1249);
                  int recoveredValue1258 = (int)(recoveredValue50);
                  int recoveredValue1259 = (int)(recoveredValue51);
                  int recoveredValue1260 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1250;
                  recoveredValue43 = recoveredValue1251;
                  recoveredValue44 = recoveredValue1252;
                  recoveredValue45 = recoveredValue1253;
                  recoveredValue46 = recoveredValue1254;
                  recoveredValue47 = recoveredValue1255;
                  recoveredValue48 = recoveredValue1256;
                  recoveredValue49 = recoveredValue1257;
                  recoveredValue50 = recoveredValue1258;
                  recoveredValue51 = recoveredValue1259;
                  recoveredValue52 = recoveredValue1260;
                  continue looprecoveredValue53;
               }
         
               }
               tryExitrecoveredValue1261: {
         try {
                  com.spire.presentation.packages.sprshba recoveredValue1262 = com.spire.presentation.packages.sprshba.spr_u201C_;
                  ((java.lang.Object[])(arg3))[0] = recoveredValue1262;
                  
                  break tryExitrecoveredValue1261;
               } catch (java.lang.Exception recoveredValue1264) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1264));
                  int recoveredValue1265 = recoveredValue50;
                  int recoveredValue1266 = (int)(recoveredValue42);
                  int recoveredValue1267 = (int)(recoveredValue107);
                  int recoveredValue1268 = (int)(recoveredValue44);
                  int recoveredValue1269 = (int)(recoveredValue1041);
                  int recoveredValue1270 = (int)(recoveredValue1042);
                  int recoveredValue1271 = (int)(recoveredValue47);
                  int recoveredValue1272 = (int)(recoveredValue48);
                  int recoveredValue1273 = (int)(recoveredValue1265);
                  int recoveredValue1274 = (int)(recoveredValue50);
                  int recoveredValue1275 = (int)(recoveredValue51);
                  int recoveredValue1276 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1266;
                  recoveredValue43 = recoveredValue1267;
                  recoveredValue44 = recoveredValue1268;
                  recoveredValue45 = recoveredValue1269;
                  recoveredValue46 = recoveredValue1270;
                  recoveredValue47 = recoveredValue1271;
                  recoveredValue48 = recoveredValue1272;
                  recoveredValue49 = recoveredValue1273;
                  recoveredValue50 = recoveredValue1274;
                  recoveredValue51 = recoveredValue1275;
                  recoveredValue52 = recoveredValue1276;
                  continue looprecoveredValue53;
               }
               }
               try {
                  int recoveredValue1277 = (recoveredValue108 & 65535);
                  int recoveredValue1278 = (recoveredValue1277 & 16);
                  joinrecoveredValue1279: {
            if (recoveredValue1278 != 0) {
                     com.spire.presentation.packages.sproiba recoveredValue1280 = com.spire.presentation.packages.sproiba.spr_u201D_;
                     ((java.lang.Object[])(arg4))[0] = recoveredValue1280;
                     
                     break joinrecoveredValue1279;
                  } else {
                     if (recoveredValue48 != 0) {
                        com.spire.presentation.packages.sproiba recoveredValue1282 = com.spire.presentation.packages.sproiba.spr_u201D_;
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1282;
                        
                        break joinrecoveredValue1279;
                     } else {
                        int recoveredValue1284 = (recoveredValue108 & 65535);
                        int recoveredValue1285 = (recoveredValue1284 & 32);
                        com.spire.presentation.packages.sproiba recoveredValue1291;
                        joinrecoveredValue1286: {
                  if (recoveredValue1285 == 0) {
                           com.spire.presentation.packages.sproiba recoveredValue1287 = com.spire.presentation.packages.sproiba.spr_u2031_;
                           recoveredValue1291 = (com.spire.presentation.packages.sproiba)(recoveredValue1287);
                           break joinrecoveredValue1286;
                        } else {
                           com.spire.presentation.packages.sproiba recoveredValue1289 = com.spire.presentation.packages.sproiba.spr_u2020_;
                           recoveredValue1291 = (com.spire.presentation.packages.sproiba)(recoveredValue1289);
                           break joinrecoveredValue1286;
                        }
                        }
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1291;
                        
                        break joinrecoveredValue1279;
                     }
                  }
                  }
                  int recoveredValue1293 = (recoveredValue108 & 65535);
                  int recoveredValue1294 = (recoveredValue1293 & 256);
                  int recoveredValue1298;
                  joinrecoveredValue1295: {
            if (recoveredValue1294 != 0) {
                     recoveredValue1298 = (int)(0);
                     break joinrecoveredValue1295;
                  } else {
                     recoveredValue1298 = (int)(1);
                     break joinrecoveredValue1295;
                  }
                  }
                  arg6[0] = ((recoveredValue1298 & 1) != 0);
                  com.spire.presentation.packages.sprghba recoveredValue1299 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1299)).spr_u201D_ = recoveredValue50;
                  com.spire.presentation.packages.sprghba recoveredValue1300 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1300)).spr_u2031_ = recoveredValue107;
                  return (com.spire.presentation.packages.sprdrja)(recoveredValue24);
               } catch (java.lang.Exception recoveredValue1301) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1301));
                  int recoveredValue1302 = recoveredValue50;
                  int recoveredValue1303 = (int)(recoveredValue42);
                  int recoveredValue1304 = (int)(recoveredValue107);
                  int recoveredValue1305 = (int)(recoveredValue44);
                  int recoveredValue1306 = (int)(recoveredValue1041);
                  int recoveredValue1307 = (int)(recoveredValue1042);
                  int recoveredValue1308 = (int)(recoveredValue47);
                  int recoveredValue1309 = (int)(recoveredValue48);
                  int recoveredValue1310 = (int)(recoveredValue1302);
                  int recoveredValue1311 = (int)(recoveredValue50);
                  int recoveredValue1312 = (int)(recoveredValue51);
                  int recoveredValue1313 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1303;
                  recoveredValue43 = recoveredValue1304;
                  recoveredValue44 = recoveredValue1305;
                  recoveredValue45 = recoveredValue1306;
                  recoveredValue46 = recoveredValue1307;
                  recoveredValue47 = recoveredValue1308;
                  recoveredValue48 = recoveredValue1309;
                  recoveredValue49 = recoveredValue1310;
                  recoveredValue50 = recoveredValue1311;
                  recoveredValue51 = recoveredValue1312;
                  recoveredValue52 = recoveredValue1313;
                  continue looprecoveredValue53;
               }
         
               }
               tryExitrecoveredValue1314: {
         try {
                  com.spire.presentation.packages.sprshba recoveredValue1315 = com.spire.presentation.packages.sprshba.spr_u2031_;
                  ((java.lang.Object[])(arg3))[0] = recoveredValue1315;
                  
                  break tryExitrecoveredValue1314;
               } catch (java.lang.Exception recoveredValue1317) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1317));
                  int recoveredValue1318 = recoveredValue50;
                  int recoveredValue1319 = (int)(recoveredValue42);
                  int recoveredValue1320 = (int)(recoveredValue107);
                  int recoveredValue1321 = (int)(recoveredValue44);
                  int recoveredValue1322 = (int)(recoveredValue1039);
                  int recoveredValue1323 = (int)(recoveredValue1040);
                  int recoveredValue1324 = (int)(recoveredValue47);
                  int recoveredValue1325 = (int)(recoveredValue48);
                  int recoveredValue1326 = (int)(recoveredValue1318);
                  int recoveredValue1327 = (int)(recoveredValue50);
                  int recoveredValue1328 = (int)(recoveredValue51);
                  int recoveredValue1329 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1319;
                  recoveredValue43 = recoveredValue1320;
                  recoveredValue44 = recoveredValue1321;
                  recoveredValue45 = recoveredValue1322;
                  recoveredValue46 = recoveredValue1323;
                  recoveredValue47 = recoveredValue1324;
                  recoveredValue48 = recoveredValue1325;
                  recoveredValue49 = recoveredValue1326;
                  recoveredValue50 = recoveredValue1327;
                  recoveredValue51 = recoveredValue1328;
                  recoveredValue52 = recoveredValue1329;
                  continue looprecoveredValue53;
               }
               }
               try {
                  int recoveredValue1330 = (recoveredValue108 & 65535);
                  int recoveredValue1331 = (recoveredValue1330 & 16);
                  joinrecoveredValue1332: {
            if (recoveredValue1331 != 0) {
                     com.spire.presentation.packages.sproiba recoveredValue1333 = com.spire.presentation.packages.sproiba.spr_u201D_;
                     ((java.lang.Object[])(arg4))[0] = recoveredValue1333;
                     
                     break joinrecoveredValue1332;
                  } else {
                     if (recoveredValue48 != 0) {
                        com.spire.presentation.packages.sproiba recoveredValue1335 = com.spire.presentation.packages.sproiba.spr_u201D_;
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1335;
                        
                        break joinrecoveredValue1332;
                     } else {
                        int recoveredValue1337 = (recoveredValue108 & 65535);
                        int recoveredValue1338 = (recoveredValue1337 & 32);
                        com.spire.presentation.packages.sproiba recoveredValue1344;
                        joinrecoveredValue1339: {
                  if (recoveredValue1338 == 0) {
                           com.spire.presentation.packages.sproiba recoveredValue1340 = com.spire.presentation.packages.sproiba.spr_u2031_;
                           recoveredValue1344 = (com.spire.presentation.packages.sproiba)(recoveredValue1340);
                           break joinrecoveredValue1339;
                        } else {
                           com.spire.presentation.packages.sproiba recoveredValue1342 = com.spire.presentation.packages.sproiba.spr_u2020_;
                           recoveredValue1344 = (com.spire.presentation.packages.sproiba)(recoveredValue1342);
                           break joinrecoveredValue1339;
                        }
                        }
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1344;
                        
                        break joinrecoveredValue1332;
                     }
                  }
                  }
                  int recoveredValue1346 = (recoveredValue108 & 65535);
                  int recoveredValue1347 = (recoveredValue1346 & 256);
                  int recoveredValue1351;
                  joinrecoveredValue1348: {
            if (recoveredValue1347 != 0) {
                     recoveredValue1351 = (int)(0);
                     break joinrecoveredValue1348;
                  } else {
                     recoveredValue1351 = (int)(1);
                     break joinrecoveredValue1348;
                  }
                  }
                  arg6[0] = ((recoveredValue1351 & 1) != 0);
                  com.spire.presentation.packages.sprghba recoveredValue1352 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1352)).spr_u201D_ = recoveredValue50;
                  com.spire.presentation.packages.sprghba recoveredValue1353 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1353)).spr_u2031_ = recoveredValue107;
                  return (com.spire.presentation.packages.sprdrja)(recoveredValue24);
               } catch (java.lang.Exception recoveredValue1354) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1354));
                  int recoveredValue1355 = recoveredValue50;
                  int recoveredValue1356 = (int)(recoveredValue42);
                  int recoveredValue1357 = (int)(recoveredValue107);
                  int recoveredValue1358 = (int)(recoveredValue44);
                  int recoveredValue1359 = (int)(recoveredValue1039);
                  int recoveredValue1360 = (int)(recoveredValue1040);
                  int recoveredValue1361 = (int)(recoveredValue47);
                  int recoveredValue1362 = (int)(recoveredValue48);
                  int recoveredValue1363 = (int)(recoveredValue1355);
                  int recoveredValue1364 = (int)(recoveredValue50);
                  int recoveredValue1365 = (int)(recoveredValue51);
                  int recoveredValue1366 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1356;
                  recoveredValue43 = recoveredValue1357;
                  recoveredValue44 = recoveredValue1358;
                  recoveredValue45 = recoveredValue1359;
                  recoveredValue46 = recoveredValue1360;
                  recoveredValue47 = recoveredValue1361;
                  recoveredValue48 = recoveredValue1362;
                  recoveredValue49 = recoveredValue1363;
                  recoveredValue50 = recoveredValue1364;
                  recoveredValue51 = recoveredValue1365;
                  recoveredValue52 = recoveredValue1366;
                  continue looprecoveredValue53;
               }
         
               }
               tryExitrecoveredValue1367: {
         try {
                  com.spire.presentation.packages.sprshba recoveredValue1368 = com.spire.presentation.packages.sprshba.spr_u00B6_;
                  ((java.lang.Object[])(arg3))[0] = recoveredValue1368;
                  
                  break tryExitrecoveredValue1367;
               } catch (java.lang.Exception recoveredValue1370) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1370));
                  int recoveredValue1371 = recoveredValue50;
                  int recoveredValue1372 = (int)(recoveredValue42);
                  int recoveredValue1373 = (int)(recoveredValue107);
                  int recoveredValue1374 = (int)(recoveredValue44);
                  int recoveredValue1375 = (int)(recoveredValue1037);
                  int recoveredValue1376 = (int)(recoveredValue1038);
                  int recoveredValue1377 = (int)(recoveredValue47);
                  int recoveredValue1378 = (int)(recoveredValue48);
                  int recoveredValue1379 = (int)(recoveredValue1371);
                  int recoveredValue1380 = (int)(recoveredValue50);
                  int recoveredValue1381 = (int)(recoveredValue51);
                  int recoveredValue1382 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1372;
                  recoveredValue43 = recoveredValue1373;
                  recoveredValue44 = recoveredValue1374;
                  recoveredValue45 = recoveredValue1375;
                  recoveredValue46 = recoveredValue1376;
                  recoveredValue47 = recoveredValue1377;
                  recoveredValue48 = recoveredValue1378;
                  recoveredValue49 = recoveredValue1379;
                  recoveredValue50 = recoveredValue1380;
                  recoveredValue51 = recoveredValue1381;
                  recoveredValue52 = recoveredValue1382;
                  continue looprecoveredValue53;
               }
               }
               try {
                  int recoveredValue1383 = (recoveredValue108 & 65535);
                  int recoveredValue1384 = (recoveredValue1383 & 16);
                  joinrecoveredValue1385: {
            if (recoveredValue1384 != 0) {
                     com.spire.presentation.packages.sproiba recoveredValue1386 = com.spire.presentation.packages.sproiba.spr_u201D_;
                     ((java.lang.Object[])(arg4))[0] = recoveredValue1386;
                     
                     break joinrecoveredValue1385;
                  } else {
                     if (recoveredValue48 != 0) {
                        com.spire.presentation.packages.sproiba recoveredValue1388 = com.spire.presentation.packages.sproiba.spr_u201D_;
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1388;
                        
                        break joinrecoveredValue1385;
                     } else {
                        int recoveredValue1390 = (recoveredValue108 & 65535);
                        int recoveredValue1391 = (recoveredValue1390 & 32);
                        com.spire.presentation.packages.sproiba recoveredValue1397;
                        joinrecoveredValue1392: {
                  if (recoveredValue1391 == 0) {
                           com.spire.presentation.packages.sproiba recoveredValue1393 = com.spire.presentation.packages.sproiba.spr_u2031_;
                           recoveredValue1397 = (com.spire.presentation.packages.sproiba)(recoveredValue1393);
                           break joinrecoveredValue1392;
                        } else {
                           com.spire.presentation.packages.sproiba recoveredValue1395 = com.spire.presentation.packages.sproiba.spr_u2020_;
                           recoveredValue1397 = (com.spire.presentation.packages.sproiba)(recoveredValue1395);
                           break joinrecoveredValue1392;
                        }
                        }
                        ((java.lang.Object[])(arg4))[0] = recoveredValue1397;
                        
                        break joinrecoveredValue1385;
                     }
                  }
                  }
                  int recoveredValue1399 = (recoveredValue108 & 65535);
                  int recoveredValue1400 = (recoveredValue1399 & 256);
                  int recoveredValue1404;
                  joinrecoveredValue1401: {
            if (recoveredValue1400 != 0) {
                     recoveredValue1404 = (int)(0);
                     break joinrecoveredValue1401;
                  } else {
                     recoveredValue1404 = (int)(1);
                     break joinrecoveredValue1401;
                  }
                  }
                  arg6[0] = ((recoveredValue1404 & 1) != 0);
                  com.spire.presentation.packages.sprghba recoveredValue1405 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1405)).spr_u201D_ = recoveredValue50;
                  com.spire.presentation.packages.sprghba recoveredValue1406 = arg0[0];
                  ((com.spire.presentation.packages.sprghba)(recoveredValue1406)).spr_u2031_ = recoveredValue107;
                  return (com.spire.presentation.packages.sprdrja)(recoveredValue24);
               } catch (java.lang.Exception recoveredValue1407) {
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1407));
                  int recoveredValue1408 = recoveredValue50;
                  int recoveredValue1409 = (int)(recoveredValue42);
                  int recoveredValue1410 = (int)(recoveredValue107);
                  int recoveredValue1411 = (int)(recoveredValue44);
                  int recoveredValue1412 = (int)(recoveredValue1037);
                  int recoveredValue1413 = (int)(recoveredValue1038);
                  int recoveredValue1414 = (int)(recoveredValue47);
                  int recoveredValue1415 = (int)(recoveredValue48);
                  int recoveredValue1416 = (int)(recoveredValue1408);
                  int recoveredValue1417 = (int)(recoveredValue50);
                  int recoveredValue1418 = (int)(recoveredValue51);
                  int recoveredValue1419 = (int)(recoveredValue107);
                  recoveredValue42 = recoveredValue1409;
                  recoveredValue43 = recoveredValue1410;
                  recoveredValue44 = recoveredValue1411;
                  recoveredValue45 = recoveredValue1412;
                  recoveredValue46 = recoveredValue1413;
                  recoveredValue47 = recoveredValue1414;
                  recoveredValue48 = recoveredValue1415;
                  recoveredValue49 = recoveredValue1416;
                  recoveredValue50 = recoveredValue1417;
                  recoveredValue51 = recoveredValue1418;
                  recoveredValue52 = recoveredValue1419;
                  continue looprecoveredValue53;
               }
         
               }
               com.spire.presentation.packages.sprshba[] recoveredValue1420 = (com.spire.presentation.packages.sprshba[])(arg3);
               looprecoveredValue1421: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprshba[] recoveredValue1422 = (com.spire.presentation.packages.sprshba[])(recoveredValue1420);
                     recoveredValue1420 = recoveredValue1422;
                     continue looprecoveredValue1421;
                  } else {
                     tryExitrecoveredValue1423: {
               try {
                        com.spire.presentation.packages.sprshba recoveredValue1424 = com.spire.presentation.packages.sprshba.spr_u203C_;
                        ((java.lang.Object[])(recoveredValue1420))[0] = recoveredValue1424;
                        
                        break tryExitrecoveredValue1423;
                     } catch (java.lang.Exception recoveredValue1426) {
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1426));
                        int recoveredValue1427 = recoveredValue50;
                        int recoveredValue1428 = (int)(recoveredValue42);
                        int recoveredValue1429 = (int)(recoveredValue107);
                        int recoveredValue1430 = (int)(recoveredValue44);
                        int recoveredValue1431 = (int)(recoveredValue1035);
                        int recoveredValue1432 = (int)(recoveredValue1036);
                        int recoveredValue1433 = (int)(recoveredValue47);
                        int recoveredValue1434 = (int)(recoveredValue48);
                        int recoveredValue1435 = (int)(recoveredValue1427);
                        int recoveredValue1436 = (int)(recoveredValue50);
                        int recoveredValue1437 = (int)(recoveredValue51);
                        int recoveredValue1438 = (int)(recoveredValue107);
                        recoveredValue42 = recoveredValue1428;
                        recoveredValue43 = recoveredValue1429;
                        recoveredValue44 = recoveredValue1430;
                        recoveredValue45 = recoveredValue1431;
                        recoveredValue46 = recoveredValue1432;
                        recoveredValue47 = recoveredValue1433;
                        recoveredValue48 = recoveredValue1434;
                        recoveredValue49 = recoveredValue1435;
                        recoveredValue50 = recoveredValue1436;
                        recoveredValue51 = recoveredValue1437;
                        recoveredValue52 = recoveredValue1438;
                        continue looprecoveredValue53;
                     }
                     }
                     try {
                        int recoveredValue1439 = (recoveredValue108 & 65535);
                        int recoveredValue1440 = (recoveredValue1439 & 16);
                        joinrecoveredValue1441: {
                  if (recoveredValue1440 != 0) {
                           com.spire.presentation.packages.sproiba recoveredValue1442 = com.spire.presentation.packages.sproiba.spr_u201D_;
                           ((java.lang.Object[])(arg4))[0] = recoveredValue1442;
                           
                           break joinrecoveredValue1441;
                        } else {
                           if (recoveredValue48 != 0) {
                              com.spire.presentation.packages.sproiba recoveredValue1444 = com.spire.presentation.packages.sproiba.spr_u201D_;
                              ((java.lang.Object[])(arg4))[0] = recoveredValue1444;
                              
                              break joinrecoveredValue1441;
                           } else {
                              int recoveredValue1446 = (recoveredValue108 & 65535);
                              int recoveredValue1447 = (recoveredValue1446 & 32);
                              com.spire.presentation.packages.sproiba recoveredValue1453;
                              joinrecoveredValue1448: {
                        if (recoveredValue1447 == 0) {
                                 com.spire.presentation.packages.sproiba recoveredValue1449 = com.spire.presentation.packages.sproiba.spr_u2031_;
                                 recoveredValue1453 = (com.spire.presentation.packages.sproiba)(recoveredValue1449);
                                 break joinrecoveredValue1448;
                              } else {
                                 com.spire.presentation.packages.sproiba recoveredValue1451 = com.spire.presentation.packages.sproiba.spr_u2020_;
                                 recoveredValue1453 = (com.spire.presentation.packages.sproiba)(recoveredValue1451);
                                 break joinrecoveredValue1448;
                              }
                              }
                              ((java.lang.Object[])(arg4))[0] = recoveredValue1453;
                              
                              break joinrecoveredValue1441;
                           }
                        }
                        }
                        int recoveredValue1455 = (recoveredValue108 & 65535);
                        int recoveredValue1456 = (recoveredValue1455 & 256);
                        int recoveredValue1460;
                        joinrecoveredValue1457: {
                  if (recoveredValue1456 != 0) {
                           recoveredValue1460 = (int)(0);
                           break joinrecoveredValue1457;
                        } else {
                           recoveredValue1460 = (int)(1);
                           break joinrecoveredValue1457;
                        }
                        }
                        arg6[0] = ((recoveredValue1460 & 1) != 0);
                        com.spire.presentation.packages.sprghba recoveredValue1461 = arg0[0];
                        ((com.spire.presentation.packages.sprghba)(recoveredValue1461)).spr_u201D_ = recoveredValue50;
                        com.spire.presentation.packages.sprghba recoveredValue1462 = arg0[0];
                        ((com.spire.presentation.packages.sprghba)(recoveredValue1462)).spr_u2031_ = recoveredValue107;
                        return (com.spire.presentation.packages.sprdrja)(recoveredValue24);
                     } catch (java.lang.Exception recoveredValue1463) {
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1463));
                        int recoveredValue1464 = recoveredValue50;
                        int recoveredValue1465 = (int)(recoveredValue42);
                        int recoveredValue1466 = (int)(recoveredValue107);
                        int recoveredValue1467 = (int)(recoveredValue44);
                        int recoveredValue1468 = (int)(recoveredValue1035);
                        int recoveredValue1469 = (int)(recoveredValue1036);
                        int recoveredValue1470 = (int)(recoveredValue47);
                        int recoveredValue1471 = (int)(recoveredValue48);
                        int recoveredValue1472 = (int)(recoveredValue1464);
                        int recoveredValue1473 = (int)(recoveredValue50);
                        int recoveredValue1474 = (int)(recoveredValue51);
                        int recoveredValue1475 = (int)(recoveredValue107);
                        recoveredValue42 = recoveredValue1465;
                        recoveredValue43 = recoveredValue1466;
                        recoveredValue44 = recoveredValue1467;
                        recoveredValue45 = recoveredValue1468;
                        recoveredValue46 = recoveredValue1469;
                        recoveredValue47 = recoveredValue1470;
                        recoveredValue48 = recoveredValue1471;
                        recoveredValue49 = recoveredValue1472;
                        recoveredValue50 = recoveredValue1473;
                        recoveredValue51 = recoveredValue1474;
                        recoveredValue52 = recoveredValue1475;
                        continue looprecoveredValue53;
                     }
                  }
               }
         
         
               }
               int recoveredValue1480;
               joinrecoveredValue1476: {
         if (recoveredValue44 == 0) {
                  recoveredValue1480 = (int)(recoveredValue50);
                  break joinrecoveredValue1476;
               } else {
                  int recoveredValue1478 = recoveredValue50 + (1);
                  recoveredValue1480 = (int)(recoveredValue1478);
                  break joinrecoveredValue1476;
               }
               }
               int recoveredValue1481 = (int)(recoveredValue44);
               int recoveredValue1482 = (int)(recoveredValue45);
               int recoveredValue1483 = (int)(recoveredValue46);
               int recoveredValue1484 = (int)(recoveredValue51);
               int recoveredValue1498;
               int recoveredValue1499;
               int recoveredValue1500;
               int recoveredValue1501;
               tryExitrecoveredValue1485: {
         try {
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u00B6__u2519_();
                  int recoveredValue1486 = (recoveredValue45 | recoveredValue46);
                  int recoveredValue1487 = recoveredValue1486;
                  recoveredValue1482 = (int)(recoveredValue1487);
                  int recoveredValue1488 = 0;
                  recoveredValue1483 = (int)(recoveredValue1488);
                  int recoveredValue1489 = recoveredValue49;
                  recoveredValue1484 = (int)(recoveredValue1489);
                  int recoveredValue1490 = 1;
                  recoveredValue1481 = (int)(recoveredValue1490);
                  recoveredValue1498 = (int)(recoveredValue1490);
         recoveredValue1499 = (int)(recoveredValue1487);
         recoveredValue1500 = (int)(recoveredValue1488);
         recoveredValue1501 = (int)(recoveredValue1489);
                  break tryExitrecoveredValue1485;
               } catch (java.lang.Exception recoveredValue1492) {
                  int recoveredValue1493 = recoveredValue1481;
                  int recoveredValue1494 = recoveredValue1482;
                  int recoveredValue1495 = recoveredValue1483;
                  int recoveredValue1496 = recoveredValue1484;
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1492));
                  recoveredValue1498 = (int)(recoveredValue1493);
         recoveredValue1499 = (int)(recoveredValue1494);
         recoveredValue1500 = (int)(recoveredValue1495);
         recoveredValue1501 = (int)(recoveredValue1496);
                  break tryExitrecoveredValue1485;
               }
               }
               int recoveredValue1502 = recoveredValue1480;
               int recoveredValue1503 = (int)(recoveredValue42);
               int recoveredValue1504 = (int)(recoveredValue105);
               int recoveredValue1505 = (int)(recoveredValue1498);
               int recoveredValue1506 = (int)(recoveredValue1499);
               int recoveredValue1507 = (int)(recoveredValue1500);
               int recoveredValue1508 = (int)(recoveredValue47);
               int recoveredValue1509 = (int)(recoveredValue48);
               int recoveredValue1510 = (int)(recoveredValue1502);
               int recoveredValue1511 = (int)(recoveredValue1480);
               int recoveredValue1512 = (int)(recoveredValue1501);
               int recoveredValue1513 = (int)(recoveredValue105);
               recoveredValue42 = recoveredValue1503;
               recoveredValue43 = recoveredValue1504;
               recoveredValue44 = recoveredValue1505;
               recoveredValue45 = recoveredValue1506;
               recoveredValue46 = recoveredValue1507;
               recoveredValue47 = recoveredValue1508;
               recoveredValue48 = recoveredValue1509;
               recoveredValue49 = recoveredValue1510;
               recoveredValue50 = recoveredValue1511;
               recoveredValue51 = recoveredValue1512;
               recoveredValue52 = recoveredValue1513;
               continue looprecoveredValue53;
         
               }
               int recoveredValue1514 = (int)(recoveredValue44);
               int recoveredValue1515 = (int)(recoveredValue50);
               int recoveredValue1554;
               int recoveredValue1555;
               int recoveredValue1556;
               tryExitrecoveredValue1516: {
         try {
                  int recoveredValue1517 = (recoveredValue104 & 65535);
                  int recoveredValue1518 = (recoveredValue1517 & 4095);
                  int recoveredValue1519 = recoveredValue1518;
                  int recoveredValue1527;
                  joinrecoveredValue1520: {
            if (recoveredValue44 != 0) {
                     int recoveredValue1521 = recoveredValue49 + (1);
                     recoveredValue1527 = (int)(recoveredValue1521);
                     break joinrecoveredValue1520;
                  } else {
                     int recoveredValue1523 = ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2528__u2519_();
                     if (recoveredValue1523 != 0) {
                        recoveredValue1527 = (int)(recoveredValue49);
                        break joinrecoveredValue1520;
                     } else {
                        int recoveredValue1525 = recoveredValue49 + (1);
                        recoveredValue1527 = (int)(recoveredValue1525);
                        break joinrecoveredValue1520;
                     }
                  }
                  }
                  int recoveredValue1528 = 0;
                  recoveredValue1514 = (int)(recoveredValue1528);
                  int recoveredValue1529 = (recoveredValue1519 * 3);
                  int recoveredValue1530 = (recoveredValue1527 + recoveredValue1529);
                  int recoveredValue1531 = recoveredValue1530;
                  recoveredValue1515 = (int)(recoveredValue1531);
                  int recoveredValue1532 = 0;
                  int recoveredValue1533 = (int)(recoveredValue1527);
                  int recoveredValue1534 = (int)(recoveredValue1532);
                  int recoveredValue1535 = (int)(0);
                  looprecoveredValue1536: while (true) {
                     if (recoveredValue1535 >= recoveredValue1519) {
                        recoveredValue1554 = (int)(recoveredValue1528);
         recoveredValue1555 = (int)(recoveredValue1533);
         recoveredValue1556 = (int)(recoveredValue1531);
                        break tryExitrecoveredValue1516;
                     } else {
                        int recoveredValue1538 = (recoveredValue1533 - 1);
                        com.spire.presentation.packages.sprsuja recoveredValue1539 = arg2[recoveredValue1538];
                        com.spire.presentation.packages.sprsuja recoveredValue1540 = arg2[recoveredValue1533];
                        int recoveredValue1541 = (recoveredValue1533 + 1);
                        com.spire.presentation.packages.sprsuja recoveredValue1542 = arg2[recoveredValue1541];
                        int recoveredValue1543 = (recoveredValue1533 + 2);
                        int recoveredValue1544 = recoveredValue1533 + (3);
                        com.spire.presentation.packages.sprsuja recoveredValue1545 = arg2[recoveredValue1543];
                        ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2156__u2515_((com.spire.presentation.packages.sprsuja)(recoveredValue1539), (com.spire.presentation.packages.sprsuja)(recoveredValue1540), (com.spire.presentation.packages.sprsuja)(recoveredValue1542), (com.spire.presentation.packages.sprsuja)(recoveredValue1545));
                        int recoveredValue1546 = recoveredValue1534 + (1);
                        int recoveredValue1547 = (int)(recoveredValue1544);
                        int recoveredValue1548 = (int)(recoveredValue1546);
                        int recoveredValue1549 = (int)(recoveredValue1546);
                        recoveredValue1533 = recoveredValue1547;
                        recoveredValue1534 = recoveredValue1548;
                        recoveredValue1535 = recoveredValue1549;
                        continue looprecoveredValue1536;
                     }
                  }
               } catch (java.lang.Exception recoveredValue1550) {
                  int recoveredValue1551 = recoveredValue1514;
                  int recoveredValue1552 = recoveredValue1515;
                  com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1550));
                  recoveredValue1554 = (int)(recoveredValue1551);
         recoveredValue1555 = (int)(recoveredValue49);
         recoveredValue1556 = (int)(recoveredValue1552);
                  break tryExitrecoveredValue1516;
               }
               }
               int recoveredValue1557 = recoveredValue1556;
               int recoveredValue1558 = (int)(recoveredValue42);
               int recoveredValue1559 = (int)(recoveredValue103);
               int recoveredValue1560 = (int)(recoveredValue1554);
               int recoveredValue1561 = (int)(recoveredValue45);
               int recoveredValue1562 = (int)(recoveredValue46);
               int recoveredValue1563 = (int)(recoveredValue47);
               int recoveredValue1564 = (int)(recoveredValue48);
               int recoveredValue1565 = (int)(recoveredValue1557);
               int recoveredValue1566 = (int)(recoveredValue1556);
               int recoveredValue1567 = (int)(recoveredValue51);
               int recoveredValue1568 = (int)(recoveredValue103);
               recoveredValue42 = recoveredValue1558;
               recoveredValue43 = recoveredValue1559;
               recoveredValue44 = recoveredValue1560;
               recoveredValue45 = recoveredValue1561;
               recoveredValue46 = recoveredValue1562;
               recoveredValue47 = recoveredValue1563;
               recoveredValue48 = recoveredValue1564;
               recoveredValue49 = recoveredValue1565;
               recoveredValue50 = recoveredValue1566;
               recoveredValue51 = recoveredValue1567;
               recoveredValue52 = recoveredValue1568;
               continue looprecoveredValue53;
         
               }
               int recoveredValue1569 = (int)(recoveredValue44);
               int recoveredValue1570 = (int)(recoveredValue45);
               int recoveredValue1571 = (int)(recoveredValue46);
               int recoveredValue1572 = (int)(recoveredValue49);
               int recoveredValue1573 = (int)(recoveredValue50);
               int recoveredValue1574 = (int)(recoveredValue51);
               int recoveredValue1575 = (int)(recoveredValue102);
               looprecoveredValue1576: while (true) {
                  if (0 != 0) {
                     int recoveredValue1577 = (int)(recoveredValue1569);
                     int recoveredValue1578 = (int)(recoveredValue1570);
                     int recoveredValue1579 = (int)(recoveredValue1571);
                     int recoveredValue1580 = (int)(recoveredValue1572);
                     int recoveredValue1581 = (int)(recoveredValue1573);
                     int recoveredValue1582 = (int)(recoveredValue1574);
                     int recoveredValue1583 = (int)(recoveredValue1575);
                     recoveredValue1569 = recoveredValue1577;
                     recoveredValue1570 = recoveredValue1578;
                     recoveredValue1571 = recoveredValue1579;
                     recoveredValue1572 = recoveredValue1580;
                     recoveredValue1573 = recoveredValue1581;
                     recoveredValue1574 = recoveredValue1582;
                     recoveredValue1575 = recoveredValue1583;
                     continue looprecoveredValue1576;
                  } else {
                     int recoveredValue1584 = (int)(recoveredValue1569);
                     int recoveredValue1585 = (int)(recoveredValue1573);
                     int recoveredValue1619;
                     int recoveredValue1620;
                     int recoveredValue1621;
                     tryExitrecoveredValue1586: {
               try {
                        int recoveredValue1587 = (recoveredValue1575 & 65535);
                        int recoveredValue1588 = (recoveredValue1587 & 4095);
                        int recoveredValue1589 = recoveredValue1588;
                        int recoveredValue1597;
                        joinrecoveredValue1590: {
                  if (recoveredValue1569 != 0) {
                           int recoveredValue1591 = recoveredValue1572 + (1);
                           recoveredValue1597 = (int)(recoveredValue1591);
                           break joinrecoveredValue1590;
                        } else {
                           int recoveredValue1593 = ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2528__u2519_();
                           if (recoveredValue1593 != 0) {
                              recoveredValue1597 = (int)(recoveredValue1572);
                              break joinrecoveredValue1590;
                           } else {
                              int recoveredValue1595 = recoveredValue1572 + (1);
                              recoveredValue1597 = (int)(recoveredValue1595);
                              break joinrecoveredValue1590;
                           }
                        }
                        }
                        int recoveredValue1598 = 0;
                        recoveredValue1584 = (int)(recoveredValue1598);
                        int recoveredValue1599 = (recoveredValue1597 + recoveredValue1589);
                        int recoveredValue1600 = recoveredValue1599;
                        recoveredValue1585 = (int)(recoveredValue1600);
                        int recoveredValue1601 = 0;
                        int recoveredValue1602 = (int)(recoveredValue1597);
                        int recoveredValue1603 = (int)(recoveredValue1601);
                        int recoveredValue1604 = (int)(0);
                        looprecoveredValue1605: while (true) {
                           if (recoveredValue1604 >= recoveredValue1589) {
                              recoveredValue1619 = (int)(recoveredValue1598);
               recoveredValue1620 = (int)(recoveredValue1602);
               recoveredValue1621 = (int)(recoveredValue1600);
                              break tryExitrecoveredValue1586;
                           } else {
                              int recoveredValue1607 = (recoveredValue1602 - 1);
                              com.spire.presentation.packages.sprsuja recoveredValue1608 = arg2[recoveredValue1607];
                              int recoveredValue1609 = recoveredValue1602 + (1);
                              com.spire.presentation.packages.sprsuja recoveredValue1610 = arg2[recoveredValue1602];
                              ((com.spire.presentation.packages.sprdrja)(recoveredValue24)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue1608), (com.spire.presentation.packages.sprsuja)(recoveredValue1610));
                              int recoveredValue1611 = recoveredValue1603 + (1);
                              int recoveredValue1612 = (int)(recoveredValue1609);
                              int recoveredValue1613 = (int)(recoveredValue1611);
                              int recoveredValue1614 = (int)(recoveredValue1611);
                              recoveredValue1602 = recoveredValue1612;
                              recoveredValue1603 = recoveredValue1613;
                              recoveredValue1604 = recoveredValue1614;
                              continue looprecoveredValue1605;
                           }
                        }
                     } catch (java.lang.Exception recoveredValue1615) {
                        int recoveredValue1616 = recoveredValue1584;
                        int recoveredValue1617 = recoveredValue1585;
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1615));
                        recoveredValue1619 = (int)(recoveredValue1616);
               recoveredValue1620 = (int)(recoveredValue1572);
               recoveredValue1621 = (int)(recoveredValue1617);
                        break tryExitrecoveredValue1586;
                     }
                     }
                     int recoveredValue1622 = recoveredValue1621;
                     int recoveredValue1623 = (int)(recoveredValue42);
                     int recoveredValue1624 = (int)(recoveredValue101);
                     int recoveredValue1625 = (int)(recoveredValue1619);
                     int recoveredValue1626 = (int)(recoveredValue1570);
                     int recoveredValue1627 = (int)(recoveredValue1571);
                     int recoveredValue1628 = (int)(recoveredValue47);
                     int recoveredValue1629 = (int)(recoveredValue48);
                     int recoveredValue1630 = (int)(recoveredValue1622);
                     int recoveredValue1631 = (int)(recoveredValue1621);
                     int recoveredValue1632 = (int)(recoveredValue1574);
                     int recoveredValue1633 = (int)(recoveredValue101);
                     recoveredValue42 = recoveredValue1623;
                     recoveredValue43 = recoveredValue1624;
                     recoveredValue44 = recoveredValue1625;
                     recoveredValue45 = recoveredValue1626;
                     recoveredValue46 = recoveredValue1627;
                     recoveredValue47 = recoveredValue1628;
                     recoveredValue48 = recoveredValue1629;
                     recoveredValue49 = recoveredValue1630;
                     recoveredValue50 = recoveredValue1631;
                     recoveredValue51 = recoveredValue1632;
                     recoveredValue52 = recoveredValue1633;
                     continue looprecoveredValue53;
                  }
               }
            }
         }
      }
   }


    private static /* synthetic */ float spr_u3004__u322C__u20DD_(float value, byte geometryRef, float width, float height, int templateWidth, int templateHeight) {
        if (width > height) {
            float a = height / width;
            if ((geometryRef & 0xFF & (sprihba.spr_u2020_.spr_u2540_() & 0xFF)) != 0) {
                value = (geometryRef & 0xFF & (sprihba.spr_u2026_.spr_u2540_() & 0xFF)) == 0 ? (value *= a) : (value - 10800.0f) * a + 10800.0f;
            } else if ((geometryRef & 0xFF & (sprihba.spr_u2026_.spr_u2540_() & 0xFF)) != 0) {
                value = (float)templateWidth - ((float)templateWidth - value) * a;
            }
        } else {
            float a = width / height;
            if ((geometryRef & 0xFF & (sprihba.spr_u201C_.spr_u2540_() & 0xFF)) != 0) {
                float f = value;
                if ((geometryRef & 0xFF & (sprihba.spr_u2018_.spr_u2540_() & 0xFF)) == 0) {
                    value = f * a;
                    return value;
                }
                value = (f - 10800.0f) * a + 10800.0f;
                return value;
            }
            if ((geometryRef & 0xFF & (sprihba.spr_u2018_.spr_u2540_() & 0xFF)) != 0) {
                value = (float)templateHeight - ((float)templateHeight - value) * a;
            }
        }
        return value;
    }
}
