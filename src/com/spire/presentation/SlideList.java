package com.spire.presentation;

import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprdgca;
import com.spire.presentation.packages.sprigca;
import com.spire.presentation.packages.sprmzba;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprhyda;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.sprpeca;
import com.spire.presentation.packages.sprmica;
import com.spire.presentation.packages.sprjkca;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.collections.CommentAuthorCollection;
import com.spire.presentation.ICommentAuthor;
import com.spire.presentation.Comment;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpch;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprwmca;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprzlca;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

public class SlideList {
   public sprwvn spr_u2026_ = new sprwvn();
   public sprwvn spr_u203C_;
   public static sprnwba[] spr_u201D_;
   private sprrbca spr_u2031_;

   public ISlide[] toArray(int startIndex, int count) {
      if (startIndex >= 0 && count >= 0 && startIndex + count <= this.getCount()) {
         sprnwba[] var10000 = new sprnwba[count];
         boolean var10002 = true;
         sprnwba[] a = var10000;

         int ax;
         for (int var5 = ax = 0; var5 < count; var5 = ax) {
            int var10001 = ax;
            sprnwba var6 = (sprnwba)this.spr_u2026_.get(ax + startIndex);
            ax++;
            a[var10001] = var6;
         }

         return a;
      } else {
         throw new IllegalArgumentException(sprpch.spr_u2156__u201C_("]>e\"mlc\"n)rle>*?f%n)yli#\u007f\"~b\u0007FZ-x-g)~)xld-g)0ly8k>~\u0005d(o4"));
      }
   }

   public int spr_u2505__u3004_/* $VF was: spr_u2505__u3004_*/(sprnwba value) {
      int a = sprovja.spr_u2122__u2446__uFEFF__u2014_(this.spr_u2026_, value);
      this.spr_u2031_.spr_u2593__u2154_().spr_u258D__u2153_(a, value);
      this.spr_u233C__u3004_();
      return a;
   }

   public void insert(int index, ISlide slide) throws Exception {
      this.spr_u2506__u3004_(index, this.spr_u2512__u3004_(spresca.spr_u2527__u2158_(slide, sprnwba.class)));
   }

   public void spr_u2539__u3004_/* $VF was: spr_u2539__u3004_*/(int index, sprnwba slide) {
      if (index < 0 || index >= this.getCount()) {
         try {
            throw new DocumentEditException(sprhyda.spr_u2156__u201C_("\u0019\u00074\f(I\"\b>\u000e5G"));
         } catch (DocumentEditException var10) {
            var10.printStackTrace();
         }
      }

      if (slide.spr_u222F__u2026_() != this.spr_u2031_) {
         try {
            throw new DocumentEditException(sprpch.spr_u2156__u201C_("N%l*o>o\"i)*<x)y)d8k8c#db"));
         } catch (DocumentEditException var9) {
            var9.printStackTrace();
         }
      }

      int a;
      if ((a = this.spr_u2026_.indexOf(slide)) < 0) {
         try {
            throw new DocumentEditException(sprhyda.spr_u2156__u201C_("\u0003\u00059\r5I>\u0006$I6\u0006%\u00074G"));
         } catch (DocumentEditException var8) {
            var8.printStackTrace();
         }
      }

      if (index != a) {
         synchronized (this.spr_u2026_) {
            int ax;
            if (index < a) {
               for (int var12 = ax = a; var12 > index; var12 = ax) {
                  int var14 = ax;
                  this.spr_u2026_.set(ax--, this.spr_u2026_.get(var14 - 1));
               }
            } else {
               for (int var10000 = ax = a; var10000 < index; var10000 = ax) {
                  int var10003 = ax;
                  this.spr_u2026_.set(ax++, this.spr_u2026_.get(var10003 + 1));
               }
            }

            this.spr_u2026_.set(index, slide);
         }

         this.spr_u233C__u3004_();
      }
   }

   public int indexOf(ISlide slide) {
      return this.spr_u2026_.indexOf(spresca.spr_u2527__u2158_(slide, sprnwba.class));
   }

   static {
      sprnwba[] var10000 = new sprnwba[0];
      boolean var10002 = true;
      spr_u201D_ = var10000;
   }

   public void spr_u2506__u3004_/* $VF was: spr_u2506__u3004_*/(int index, sprnwba value) {
      this.spr_u2026_.add(index, value);
      this.spr_u2031_.spr_u2593__u2154_().spr_u258D__u2153_(index, value);
      this.spr_u233C__u3004_();
   }

   public void spr_u25CF__u3004_/* $VF was: spr_u25CF__u3004_*/(int index, sprzlca layout) throws Exception {
      this.spr_u2506__u3004_(index, this.spr_u257C__u3004_(layout));
   }

   public ISlide insert(int index, ILayout template) throws Exception {
      this.spr_u25CF__u3004_(index, (sprzlca)template);
      return this.get(index);
   }

   public ISlide insert(int index, SlideLayoutType templateType) throws Exception {
      if (this.spr_u2031_.spr_u224C__u2155_().getCount() <= 0) {
         return null;
      } else {
         sprzlca a = null;
         Iterator ax = this.spr_u2031_.spr_u224C__u2155_().iterator();

         sprzlca var10000;
         while (true) {
            if (ax.hasNext()) {
               sprzlca axx;
               if ((axx = (sprzlca)ax.next()).getLayoutType() != templateType) {
                  continue;
               }

               var10000 = a = axx;
               break;
            }

            var10000 = a;
            break;
         }

         if (var10000 == null) {
            return null;
         } else {
            ISlide var6 = this.spr_u257C__u3004_(a);
            this.spr_u2506__u3004_(index, spresca.spr_u2527__u2158_(var6, sprnwba.class));
            return var6;
         }
      }
   }

   public void insert(int index, ISlide slide, ILayout layout) throws Exception {
      this.spr_u2506__u3004_(index, this.spr_u2500__u3004_(spresca.spr_u2527__u2158_(slide, sprnwba.class), spresca.spr_u2527__u2158_(layout, sprzlca.class)));
   }

   public ISlide append(ILayout template) throws Exception {
      int a = this.spr_u254B__u3004_((sprzlca)template);
      return this.get(a);
   }

   public ISlide insert(int index) throws Exception {
      return this.spr_u2031_.spr_u224C__u2155_().getCount() <= 0 ? null : this.insert(index, SlideLayoutType.BLANK);
   }

   public int getCount() {
      return this.spr_u2026_.size();
   }

   public int append(ISlide slide) throws Exception {
      int var10000 = this.spr_u2505__u3004_(this.spr_u2512__u3004_(spresca.spr_u2527__u2158_(slide, sprnwba.class)));
      this.spr_u252F__u3004_(slide);
      return var10000;
   }

   public int append(ISlide slide, ILayout layout) throws Exception {
      return this.spr_u2505__u3004_(this.spr_u2500__u3004_(spresca.spr_u2527__u2158_(slide, sprnwba.class), spresca.spr_u2527__u2158_(layout, sprzlca.class)));
   }

   public void removeAt(int index) {
      sprnwba a = (sprnwba)this.spr_u2026_.get(index);
      this.spr_u2031_.spr_u258D__u2154_(a);
      this.spr_u2031_.spr_u252C__u2154_(a.getNotesSlide());
      this.spr_u2026_.remove(index);
      this.spr_u2031_.spr_u2593__u2154_().spr_u2516__u2153_(a);
      this.spr_u233C__u3004_();
   }

   public sprtca iterator() {
      return this.spr_u2026_.iterator();
   }

   public void Move(int newIndex, int OldIndex) throws DocumentEditException {
      if (OldIndex >= 0 && OldIndex < this.getCount()) {
         sprnwba a = (sprnwba)this.spr_u2026_.get(OldIndex);
         this.spr_u2539__u3004_(newIndex, a);
         this.spr_u2031_.spr_u2593__u2154_().spr_u251F__u2153_(newIndex, a);
      } else {
         throw new DocumentEditException(sprpch.spr_u2156__u201C_("\u0003f(C\"n)rlx-d+ob"));
      }
   }

   public ISlide[] toArray() {
      return (sprnwba[])sprovja.spr_u2509__u2444__uFEFF__u2014_((ArrayList)sprwvn.spr_u233C__u2510_(this.spr_u2026_), sprnwba.class);
   }

   public ISlide get(int index) {
      return (ISlide)this.spr_u2026_.get(index);
   }

   public void spr_u224C__u3004_/* $VF was: spr_u224C__u3004_*/(int index, sprnwba... slides) throws DocumentEditException {
      if (index < 0 || index > this.getCount() - slides.length) {
         throw new DocumentEditException(
            sprhyda.spr_u2156__u201C_(
               " >\r5\u0011p\u0004%\u001a$I<\b)I'\u0000$\u00019\u0007p2`G~*?\u001c>\u001dpDp\u001a<\u00004\f#G\u001c\f>\u000e$\u0001\rI\"\b>\u000e5G"
            )
         );
      } else if (slides.length != 0) {
         spralq a = new spralq(slides.length);

         int ax;
         for (int var10000 = ax = 0; var10000 < slides.length; var10000 = ax) {
            if (slides[ax].spr_u222F__u2026_() != this.spr_u2031_) {
               throw new DocumentEditException(sprpch.spr_u2156__u201C_("N%l*o>o\"i)*<x)y)d8k8c#db"));
            }

            if (a.containsKey(slides[ax])) {
               throw new DocumentEditException(
                  new StringBuilder()
                     .insert(0, sprhyda.spr_u2156__u201C_("\u0013\b>I>\u0006$I\"\f=\u0006&\fp\u001a<\u00004\fjI"))
                     .append(slides[ax].getSlideNumber())
                     .toString()
               );
            }

            a.put(slides[ax], slides[ax++]);
         }

         ax = this.spr_u2026_.size();
         int axx = 0;
         int[] var23 = new int[slides.length];
         boolean var10002 = true;
         int[] axxx = var23;

         int axxxx;
         for (int var24 = axxxx = 0; var24 < ax; var24 = ++axxxx) {
            if (a.containsKey(this.spr_u2026_.get(axxxx))) {
               axxx[axx++] = axxxx;
            }
         }

         if (axx < slides.length) {
            throw new DocumentEditException(sprpch.spr_u2156__u201C_("Y c(old#~ll#\u007f\"nb"));
         } else {
            synchronized (this.spr_u2026_) {
               int axxxxx;
               int var25 = axxxxx = 0;
               int var27;

               while (true) {
                  if (var25 >= axxx.length - 1) {
                     var27 = index;
                     break;
                  }

                  int axxxxxx = axxx[axxxxx] - axxxxx;
                  int axxxxxxx;
                  if ((axxxxxxx = axxx[axxxxx + 1] - axxxxx - 2) >= index) {
                     axxxxxxx = index - 1;
                  }

                  int axxxxxxxx;
                  for (int var26 = axxxxxxxx = axxxxxx; var26 <= axxxxxxx; var26 = axxxxxxxx) {
                     int var32 = axxxxxxxx;
                     int var35 = axxxxxxxx + axxxxx + 1;
                     axxxxxxxx++;
                     this.spr_u2026_.set(var32, slides[var35]);
                  }

                  if (axxxxxxx == index - 1) {
                     var27 = index;
                     break;
                  }

                  var25 = ++axxxxx;
               }

               axxxxx = var27 + slides.length - 1;
               int axxxxxxxxx = 0;
               int axxxxxxxxxx = axxx.length - 1;

               for (int var28 = axxxxxxxxx; var28 < axxx.length - 1; axxxxxxxxxx--) {
                  int var22 = axxx[axxxxxxxxxx] + axxxxxxxxx;
                  int axxxxxxxxxxx;
                  if ((axxxxxxxxxxx = axxx[axxxxxxxxxx - 1] + axxxxxxxxx + 2) <= axxxxx) {
                     axxxxxxxxxxx = axxxxx + 1;
                  }

                  int axxxxxxxxxxxx;
                  for (int var29 = axxxxxxxxxxxx = var22; var29 >= axxxxxxxxxxx; var29 = axxxxxxxxxxxx) {
                     int var33 = axxxxxxxxxxxx;
                     int var36 = axxxxxxxxxxxx - axxxxxxxxx - 1;
                     axxxxxxxxxxxx--;
                     this.spr_u2026_.set(var33, slides[var36]);
                  }

                  if (axxxxxxxxxxx == axxxxx + 1) {
                     break;
                  }

                  var28 = ++axxxxxxxxx;
               }

               for (int var30 = axxxxxxxxx = 0; var30 < slides.length; var30 = axxxxxxxxx) {
                  this.spr_u2026_.set(index + axxxxxxxxx, slides[axxxxxxxxx++]);
               }
            }

            this.spr_u233C__u3004_();
         }
      }
   }

   public void insert(int index, ISlide slide, IMasterSlide master) throws Exception {
      this.spr_u2506__u3004_(index, this.spr_u201D__u3004_(spresca.spr_u2527__u2158_(slide, sprnwba.class), spresca.spr_u2527__u2158_(master, sprwmca.class)));
   }

   public int spr_u254B__u3004_/* $VF was: spr_u254B__u3004_*/(sprzlca layout) throws Exception {
      return this.spr_u2505__u3004_(this.spr_u257C__u3004_(layout));
   }

   public void spr_u222D_/* $VF was: spr_u222D_*/() {
      this.spr_u2026_.clear();
   }

   public ISlide append() throws Exception {
      if (this.spr_u2031_.spr_u224C__u2155_().getCount() <= 0) {
         return null;
      } else {
         Object a;
         if ((a = this.append(SlideLayoutType.BLANK)) == null) {
            a = this.spr_u257C__u3004_((sprzlca)this.spr_u2031_.spr_u224C__u2155_().get(0));
            this.spr_u2505__u3004_(spresca.spr_u2527__u2158_(a, sprnwba.class));
         }

         return (ISlide)a;
      }
   }

   public int append(ISlide slide, IMasterSlide master) throws Exception {
      return this.spr_u2505__u3004_(this.spr_u201D__u3004_(spresca.spr_u2527__u2158_(slide, sprnwba.class), spresca.spr_u2527__u2158_(master, sprwmca.class)));
   }

   private sprnwba spr_u257C__u3004_(sprzlca layout) throws Exception {
      if (layout == null) {
         throw new NullPointerException("layout");
      }
      if (layout.spr_u222F__u2026_() != this.spr_u2031_) {
         throw new DocumentEditException(sprhyda.spr_u2156__u201C_("%1\u0010?\u001c$I6\u001b?\u0004p\u0006$\u00015\u001bp\u0019\"\f#\f>\u001d1\u001d9\u0006>I#\u00195\n9\u000f9\f4G"));
      }
      sprnwba slide = this.spr_u2031_.spr_u2449__u2155_();
      slide.setLayout(layout);
      return slide;
   }

    private /* synthetic */ sprnwba spr_u2512__u3004_(sprnwba slide) throws Exception {
        sprrbca sprrbca2 = this.spr_u2031_;
        synchronized (sprrbca2) {
            sprwmca a;
            block9: {
                if (slide.spr_u222F__u2026_() != this.spr_u2031_) break block9;
                sprnwba a2 = (sprnwba)this.spr_u2031_.spr_u2551__u2154_((ActiveSlide)slide);
                if (slide.getNotesSlide() != null) {
                    sprnwba sprnwba2 = a2;
                    sprnwba2.spr_u21C7__u2153_((NotesSlide)this.spr_u2031_.spr_u2551__u2154_((ActiveSlide)sprnwba2.getNotesSlide()));
                    sprnwba sprnwba3 = slide;
                    sprovja.spr_u2122__u2446__uFEFF__u2014_((sprwvn)this.spr_u2031_.spr_u06E9_, (Object)a2.getNotesSlide());
                    a2.getNotesSlide().spr_u201D_ = sprnwba3.getNotesSlide().spr_u201D_;
                    if (sprnwba3 != sprnwba3.getNotesSlide().spr_u2020_) {
                        slide.getNotesSlide().spr_u2020_ = slide;
                    }
                }
                a2.spr_u00A7_.clear();
                if (slide.spr_u00A7_.size() > 0) {
                    int a3;
                    Comment[] commentArray = slide.getComments("");
                    sprjgga.spr_u232E__u2042__uFEFF__u2014_(commentArray, (Comparator)sprpeca.spr_u2031_);
                    int n = a3 = 0;
                    while (n < commentArray.length) {
                        Comment comment = commentArray[a3];
                        comment.spr_u2555__u2509_().getCommentsList().spr_u21C6__u3020_(comment.getText(), a2, comment.spr_u25A6_(), comment.spr_u2121__u2157_());
                        n = ++a3;
                    }
                }
                a2.spr_u2030_ = null;
                return a2;
            }
            WeakReference a6 = (WeakReference)this.spr_u2031_.spr_u222B__uFEFF__u2014_.get((Object)slide.spr_u250D__u2153_().spr_u2585__u2153_().spr_u2583__u2153_());
            sprwmca sprwmca2 = a = a6 == null ? null : (sprwmca)spresca.spr_u2527__u2158_(a6.get(), sprwmca.class);
            if (a == null) {
                SlideList slideList = this;
                int a7 = slideList.spr_u2031_.spr_u2511__u322E__u20DE_().appendSlide((IMasterSlide)slide.spr_u250D__u2153_().spr_u2585__u2153_());
                a = (sprwmca)spresca.spr_u2527__u2158_((Object)slideList.spr_u2031_.spr_u2511__u322E__u20DE_().get(a7), sprwmca.class);
                this.spr_u2031_.spr_u222B__uFEFF__u2014_.put((Object)slide.spr_u250D__u2153_().spr_u2585__u2153_().spr_u2583__u2153_(), new WeakReference<sprwmca>(a));
            }
            return this.spr_u201D__u3004_(slide, a);
        }
    }

    private /* synthetic */ sprnwba spr_u2500__u3004_(sprnwba slide, sprzlca layout) throws Exception {
        sprnwba sprnwba2;
        Object[] a;
        sprnwba a2;
        if (layout.spr_u222F__u2026_() != this.spr_u2031_) {
            sprzlca[] layoutReference = new sprzlca[] { layout };
            SlideList slideList = this;
            sprwmca copiedMaster = slideList.spr_u2031_.spr_u2511__u322E__u20DE_().spr_u215E__u2109_(layout.spr_u2585__u2153_(), layoutReference);
            layout = layoutReference[0];
            slideList.spr_u2031_.spr_u2511__u322E__u20DE_().spr_u25A2__u2109_(copiedMaster);
            if (slideList.spr_u2031_.spr_u2539__u2589_().spr_u201C_ < slide.getPresentation().getSlideSize().spr_u201C_) {
                this.spr_u2031_.spr_u2539__u2589_().spr_u201C_ = slide.getPresentation().getSlideSize().spr_u201C_;
            }
            if (this.spr_u2031_.spr_u2539__u2589_().spr_u203C_ < slide.getPresentation().getSlideSize().spr_u203C_) {
                this.spr_u2031_.spr_u2539__u2589_().spr_u203C_ = slide.getPresentation().getSlideSize().spr_u203C_;
            }
        }
        if (slide.spr_u222F__u2026_() == this.spr_u2031_) {
            a2 = (sprnwba)this.spr_u2031_.spr_u2551__u2154_((ActiveSlide)slide);
            sprnwba2 = slide;
        } else {
            a2 = (sprnwba)this.spr_u2031_.spr_u2511__u2155_((ActiveSlide)slide);
            sprnwba2 = slide;
        }
        if (sprnwba2.getNotesSlide() != null) {
            sprnwba sprnwba4;
            NotesSlide notesCopy;
            if (slide.spr_u222F__u2026_() == this.spr_u2031_) {
                notesCopy = (NotesSlide)this.spr_u2031_.spr_u2551__u2154_((ActiveSlide)slide.getNotesSlide());
                sprnwba4 = a2;
                notesCopy.spr_u201D_ = slide.getNotesSlide().spr_u201D_;
            } else {
                notesCopy = (NotesSlide)this.spr_u2031_.spr_u2511__u2155_((ActiveSlide)slide.getNotesSlide());
                if (this.spr_u2031_.spr_u253C__u2154_() == null && slide.getNotesSlide().spr_u201D_ != null) {
                    this.spr_u2031_.spr_u2447_ = (sprmica)this.spr_u2031_.spr_u2511__u2155_((ActiveSlide)slide.getNotesSlide().spr_u201D_);
                }
                notesCopy.spr_u201D_ = this.spr_u2031_.spr_u253C__u2154_();
                sprnwba4 = a2;
            }
            sprnwba4.spr_u21C7__u2153_(notesCopy);
            sprovja.spr_u2122__u2446__uFEFF__u2014_((sprwvn)this.spr_u2031_.spr_u06E9_, (Object)a2.getNotesSlide());
        }
        a2.spr_u00A7_.clear();
        if (slide.spr_u00A7_.size() > 0) {
            sprnwba sprnwba5 = slide;
            a = sprnwba5.getComments("");
            sprjgga.spr_u232E__u2042__uFEFF__u2014_((Object[])a, (Comparator)sprpeca.spr_u2031_);
            if (sprnwba5.spr_u222F__u2026_() == this.spr_u2031_) {
                int a3;
                int n = a3 = 0;
                while (n < a.length) {
                    Object a4 = a[a3];
                    ((Comment)a4).spr_u2555__u2509_().getCommentsList().spr_u21C6__u3020_(((Comment)a4).getText(), a2, ((Comment)a4).spr_u25A6_(), ((Comment)a4).spr_u2121__u2157_());
                    n = ++a3;
                }
            } else {
                int a5;
                spralq a6 = new spralq();
                int n = a5 = 0;
                while (n < a.length) {
                    Object a7;
                    Object a8 = a[a5];
                    CommentAuthorCollection a9 = slide.spr_u222F__u2026_().spr_u2530__u2155_();
                    CommentAuthorCollection a10 = this.spr_u2031_.spr_u2530__u2155_();
                    ICommentAuthor a11 = ((Comment)a8).spr_u2555__u2509_();
                    ICommentAuthor a12 = (ICommentAuthor)a6.get((Object)a11);
                    if (a12 == null) {
                        spralq spralq2;
                        a7 = a10.findByNameAndInitials(a11.getName(), a11.getInitials());
                        if (((ICommentAuthor[])a7).length > 0) {
                            a12 = ((ICommentAuthor[])a7)[((ICommentAuthor[])a7).length - 1];
                            spralq2 = a6;
                        } else if (((Comment)a8).spr_u00B6_) {
                            sprjkca a13;
                            sprjkca sprjkca2 = a13 = (sprjkca)a11;
                            a12 = new sprjkca(this.spr_u2031_, a13.spr_u2019_, a13.getName(), a13.getInitials(), sprjkca2.spr_u2018_, sprjkca2.spr_u203C_);
                            spralq2 = a6;
                            a10.spr_u201D_.add((Object)a12);
                        } else {
                            a12 = a10.addAuthor(a11.getName(), a11.getInitials());
                            spralq2 = a6;
                        }
                        spralq2.put((Object)((Comment)a8).spr_u2555__u2509_(), (Object)a12);
                    }
                    if (((Comment)a8).spr_u00B6_) {
                        Object object = a8;
                        a7 = new Comment(((Comment)a8).spr_u00AC_, a12, ((Comment)a8).spr_u201D_, (ISlide)a2, ((Comment)a8).spr_u2121__u2157_(), ((Comment)object).spr_u2021_, ((Comment)object).spr_uFE3B_);
                        Object object2 = a8;
                        Object object3 = a7;
                        Object object4 = a8;
                        ((Comment)a7).spr_u2031_ = ((Comment)object4).spr_u2031_;
                        ((Comment)object3).spr_u2046_ = ((Comment)object4).spr_u2046_;
                        ((Comment)object3).spr_u203B_ = ((Comment)a8).spr_u203B_;
                        ((Comment)a7).spr_u2026_ = ((Comment)object2).spr_u2026_;
                        ((Comment)a7).spr_u252B__u2157_(((Comment)object2).spr_u25A6_());
                        ((Comment)a7).spr_u00AE_ = ((Comment)a8).spr_u00AE_;
                        a12.getCommentsList().spr_u2501__u3020_((Comment)a7);
                        a2.spr_u00A7_.add(a7);
                    } else {
                        a12.getCommentsList().spr_u21C6__u3020_(((Comment)a8).getText(), a2, ((Comment)a8).spr_u25A6_(), ((Comment)a8).spr_u2121__u2157_());
                    }
                    n = ++a5;
                }
                int n2 = a5 = 0;
                while (n2 < slide.spr_u222F__u2026_().spr_u251B_.size()) {
                    a2.spr_u222F__u2026_().spr_u251B_.spr_u201D_.add((Object)slide.spr_u222F__u2026_().spr_u251B_.get(a5++));
                    n2 = a5;
                }
            }
        }
        a2.spr_u2030_ = null;
        a2.spr_u3020__u3028_(layout);
        a2.spr_u257E__u2153_();
        if (slide.spr_u222F__u2026_() != this.spr_u2031_) {
            sprnwba sprnwba6 = a2;
            sprnwba6.spr_uFEFF__u2014__u2153_((ActiveSlide)slide);
            sprnwba6.spr_u2540__u2153_(slide.spr_u222F__u2026_().spr_u2509_);
        }
        return a2;
    }

   private sprnwba spr_u201D__u3004_(sprnwba slide, sprwmca master) throws Exception {
      if (master.spr_u222F__u2026_() != this.spr_u2031_) {
         throw new DocumentEditException(sprhyda.spr_u2156__u201C_("\u001d\b#\u001d5\u001bp\u0004%\u001a$I2\f<\u0006>\u000ep\u001d?I$\b\"\u000e5\u001dp\u0019\"\f#\f>\u001d1\u001d9\u0006>G"));
      }

      sprzlca sourceLayout = slide.spr_u250D__u2153_();
      sprwmca sourceMaster = sourceLayout.spr_u2585__u2153_();
      int layoutIndex = 0;
      while (layoutIndex < sourceMaster.spr_u2018_.getCount() && sourceLayout != sourceMaster.spr_u2018_.get(layoutIndex)) {
         layoutIndex++;
      }

      sprzlca targetLayout = null;
      if (layoutIndex < sourceMaster.spr_u2018_.getCount()
            && layoutIndex < master.spr_u2018_.getCount()
            && master.spr_u2018_.get(layoutIndex).getLayoutType() == sourceLayout.getLayoutType()) {
         targetLayout = (sprzlca)master.spr_u2018_.get(layoutIndex);
      } else {
         layoutIndex = 0;
         while (layoutIndex < master.spr_u2018_.getCount()) {
            if (sourceLayout.getLayoutType() == master.spr_u2018_.get(layoutIndex).getLayoutType()) {
               targetLayout = (sprzlca)master.spr_u2018_.get(layoutIndex);
            }
            layoutIndex++;
         }
      }

      if (targetLayout == null) {
         if (master.spr_u2018_.getCount() == 0) {
            throw new DocumentEditException("");
         }
         Object[] args = new Object[] { sourceLayout.getLayoutType() };
         throw new AppException(sprraia.spr_u215C__u2031__uFEFF__u2014_(
               sprpch.spr_u2156__u201C_("(7:1(lf-s#\u007f8*8s<old#~ll#\u007f\"nb"), args));
      }
      return this.spr_u2500__u3004_(slide, targetLayout);
   }

   private void spr_u252F__u3004_(ISlide slide) {
      Iterator iterator = slide.getShapes().iterator();
      while (iterator.hasNext()) {
         Shape shape = (Shape)iterator.next();
         if (!(shape instanceof sprdgca)) {
            continue;
         }
         sprdgca diagram = spresca.spr_u2527__u2158_(shape, sprdgca.class);
         if (diagram.spr_u00A7_ == null) {
            continue;
         }
         Iterator registeredIterator = this.spr_u2031_.spr_u233B_.spr_u2031_.iterator();
         while (registeredIterator.hasNext()) {
            sprigca registered = (sprigca)registeredIterator.next();
            if (registered.spr_u2031_ != null && registered.spr_u2031_.equals(diagram.spr_u00A7_.spr_u2031_)) {
               return;
            }
         }
         sprigca copy = sprigca.spr_u252C__u3028_(diagram.spr_u00A7_, this.spr_u2031_.spr_u233B_);
         this.spr_u2031_.spr_u233B_.spr_u2019_.spr_u2545__u00AC_(copy.spr_u2031_, copy);
         this.spr_u2031_.spr_u233B_.spr_u2031_.add(copy);
      }
   }

   public void remove(ISlide value) {
      int a;
      for (int var10000 = a = 0; var10000 < this.spr_u2026_.size(); var10000 = ++a) {
         if (value == this.spr_u2026_.get(a)) {
            this.removeAt(a);
            this.spr_u233C__u3004_();
            return;
         }
      }
   }

   public SlideList(sprrbca parent) {
      this.spr_u2031_ = parent;
   }

   public ISlide append(SlideLayoutType templateType) throws Exception {
      if (this.spr_u2031_.spr_u224C__u2155_().getCount() <= 0) {
         return null;
      } else {
         sprzlca a = null;
         Iterator ax = this.spr_u2031_.spr_u224C__u2155_().iterator();

         sprzlca var10000;
         while (true) {
            if (ax.hasNext()) {
               sprzlca axx;
               if ((axx = (sprzlca)ax.next()).getLayoutType() != templateType) {
                  continue;
               }

               var10000 = a = axx;
               break;
            }

            var10000 = a;
            break;
         }

         if (var10000 == null) {
            return null;
         } else {
            sprnwba var5;
            this.spr_u2505__u3004_(spresca.spr_u2527__u2158_(var5 = this.spr_u257C__u3004_(a), sprnwba.class));
            return var5;
         }
      }
   }


   private /* synthetic */ void spr_u233C__u3004_() {
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u253D__u2154_().spr_u253C__u2156_();
      }
   }
}
