package com.spire.presentation.packages;


import java.util.Arrays;import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map.Entry;

public final class sprajq extends sprndq {
   private String[] spr_u2018_;
   private Object[] spr_u2020_;
   private int[] spr_u2026_;
   private static final Reader spr_u203C_ = new sprefq();
   private static final Object spr_u201D_ = new Object();
   private int spr_u2031_;

   @Override
   public boolean spr_u2505__u00AC_/* $VF was: spr┅¬ */() throws IOException {
      sprijq sprijq;
      return (sprijq = this.spr_u2579__u2506_/* $VF was: spr╹┆ */()) != sprijq.spr_u2019_ && sprijq != sprijq.spr_u2020_;
   }

   public void spr_u2030__u2532_/* $VF was: spr‰┲ */() throws IOException {
      this.spr_u00AC__u2531_/* $VF was: spr¬┱ */(sprijq.spr_u2018_);
      Entry entry = (Entry)((Iterator)this.spr_u25A5__u2532_/* $VF was: spr▥┲ */()).next();
      this.spr_u252A__u2522_/* $VF was: spr┪┢ */(entry.getValue());
      this.spr_u252A__u2522_/* $VF was: spr┪┢ */(new sprpcq((String)entry.getKey()));
   }

   @Override
   public boolean spr_u215B__u2532_/* $VF was: spr⅛┲ */() throws IOException {
      this.spr_u00AC__u2531_/* $VF was: spr¬┱ */(sprijq.spr_u201C_);
      boolean flag = ((sprpcq)this.spr_u322B__u20E1__u2533_/* $VF was: spr㈫⃡┳ */()).spr_u25A2__u2531_/* $VF was: spr▢┱ */();
      if (this.spr_u2031_ > 0) {
         this.spr_u2026_[this.spr_u2031_ - 1]++;
      }

      return flag;
   }

   @Override
   public void spr_u258B__u2532_/* $VF was: spr▋┲ */() throws IOException {
      this.spr_u00AC__u2531_/* $VF was: spr¬┱ */(sprijq.spr_u00AE_);
      this.spr_u322B__u20E1__u2533_/* $VF was: spr㈫⃡┳ */();
      if (this.spr_u2031_ > 0) {
         this.spr_u2026_[this.spr_u2031_ - 1]++;
      }
   }

   @Override
   public double spr_u2532__u2532_/* $VF was: spr┲┲ */() throws IOException {
      sprijq sprijq;
      if ((sprijq = this.spr_u2579__u2506_/* $VF was: spr╹┆ */()) != sprijq.spr_u00B6_ && sprijq != sprijq.spr_u2026_) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("?#\n>\u0019/\u001f?Z"))
               .append(sprijq.spr_u00B6_)
               .append(sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rBXT\rWLS\r"))
               .append(sprijq)
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }

      double d0 = ((sprpcq)this.spr_u25A5__u2532_/* $VF was: spr▥┲ */()).spr_u2528__u2531_/* $VF was: spr┨┱ */();
      if (this.spr_u2157__u2532_/* $VF was: spr⅗┲ */() || !Double.isNaN(d0) && !Double.isInfinite(d0)) {
         this.spr_u322B__u20E1__u2533_/* $VF was: spr㈫⃡┳ */();
         if (this.spr_u2031_ > 0) {
            this.spr_u2026_[this.spr_u2031_ - 1]++;
         }

         return d0;
      } else {
         throw new NumberFormatException(
            new StringBuilder()
               .insert(0, sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b5\u0015Z=\u0015)\u00182\u001e(Z\u0015\u001b\u0015Z:\u0014?Z2\u0014=\u00135\u0013/\u0013>\taZ"))
               .append(d0)
               .toString()
         );
      }
   }

   @Override
   public void spr_u252D__u2532_/* $VF was: spr┭┲ */() throws IOException {
      this.spr_u00AC__u2531_/* $VF was: spr¬┱ */(sprijq.spr_u2031_);
      spruzp spruzp = (spruzp)this.spr_u25A5__u2532_/* $VF was: spr▥┲ */();
      this.spr_u252A__u2522_/* $VF was: spr┪┢ */(spruzp.spr_u254B__u2530_/* $VF was: spr╋┰ */().iterator());
   }

   @Override
   public void spr_u2444__u2531_/* $VF was: spr⑄┱ */() throws IOException {
      this.spr_u00AC__u2531_/* $VF was: spr¬┱ */(sprijq.spr_u2020_);
      this.spr_u322B__u20E1__u2533_/* $VF was: spr㈫⃡┳ */();
      this.spr_u322B__u20E1__u2533_/* $VF was: spr㈫⃡┳ */();
      if (this.spr_u2031_ > 0) {
         this.spr_u2026_[this.spr_u2031_ - 1]++;
      }
   }

   @Override
   public void close() throws IOException {
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = spr_u201D_;
      this.spr_u2020_ = aobject;
      this.spr_u2031_ = 1;
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName();
   }

   

   @Override
   public sprijq spr_u2579__u2506_/* $VF was: spr╹┆ */() throws IOException {
      if (this.spr_u2031_ == 0) {
         return sprijq.spr_u203C_;
      }

      Object object;
      if ((object = this.spr_u25A5__u2532_/* $VF was: spr▥┲ */()) instanceof Iterator) {
         boolean flag = this.spr_u2020_[this.spr_u2031_ - 2] instanceof spruzp;
         Iterator iterator;
         if ((iterator = (Iterator)object).hasNext()) {
            if (flag) {
               return sprijq.spr_u2018_;
            }

            this.spr_u252A__u2522_/* $VF was: spr┪┢ */(iterator.next());
            return this.spr_u2579__u2506_/* $VF was: spr╹┆ */();
         } else {
            return flag ? sprijq.spr_u2019_ : sprijq.spr_u2020_;
         }
      } else {
         if (object instanceof spruzp) {
            return sprijq.spr_u2031_;
         }

         if (object instanceof sprcjq) {
            return sprijq.spr_u201D_;
         }

         if (object instanceof sprpcq) {
            sprpcq sprpcq;
            if ((sprpcq = (sprpcq)object).spr_u2476__u2530_/* $VF was: spr⑶┰ */()) {
               return sprijq.spr_u2026_;
            } else if (sprpcq.spr_u2551__u2531_/* $VF was: spr║┱ */()) {
               return sprijq.spr_u201C_;
            } else if (sprpcq.spr_u246B__u252A_/* $VF was: spr⑫┪ */()) {
               return sprijq.spr_u00B6_;
            } else {
               throw new AssertionError();
            }
         } else if (object instanceof sprqiq) {
            return sprijq.spr_u00AE_;
         } else if (object == spr_u201D_) {
            throw new IllegalStateException(sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\t4\u0014\t\u001f:\u001e>\b{\u0013(Z8\u00164\t>\u001e"));
         } else {
            throw new AssertionError();
         }
      }
   }

   @Override
   public String spr_u322F__u20E0__u2533_/* $VF was: spr㈯⃠┳ */() throws IOException {
      this.spr_u00AC__u2531_/* $VF was: spr¬┱ */(sprijq.spr_u2018_);
      Entry entry;
      String s;
      String s1 = s = (String)(entry = (Entry)((Iterator)this.spr_u25A5__u2532_/* $VF was: spr▥┲ */()).next()).getKey();
      this.spr_u2018_[this.spr_u2031_ - 1] = s;
      this.spr_u252A__u2522_/* $VF was: spr┪┢ */(entry.getValue());
      return s1;
   }

   @Override
   public long spr_u224C__u2531_/* $VF was: spr≌┱ */() throws IOException {
      sprijq sprijq;
      if ((sprijq = this.spr_u2579__u2506_/* $VF was: spr╹┆ */()) != sprijq.spr_u00B6_ && sprijq != sprijq.spr_u2026_) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("hX]ENTHD\r"))
               .append(sprijq.spr_u00B6_)
               .append(sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z9\u000f/Z,\u001b(Z"))
               .append(sprijq)
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }

      long i = ((sprpcq)this.spr_u25A5__u2532_/* $VF was: spr▥┲ */()).spr_u252F__u2530_/* $VF was: spr┯┰ */();
      this.spr_u322B__u20E1__u2533_/* $VF was: spr㈫⃡┳ */();
      if (this.spr_u2031_ > 0) {
         this.spr_u2026_[this.spr_u2031_ - 1]++;
      }

      return i;
   }

   @Override
   public void spr_u2102__u2532_/* $VF was: sprℂ┲ */() throws IOException {
      this.spr_u00AC__u2531_/* $VF was: spr¬┱ */(sprijq.spr_u2019_);
      this.spr_u322B__u20E1__u2533_/* $VF was: spr㈫⃡┳ */();
      this.spr_u322B__u20E1__u2533_/* $VF was: spr㈫⃡┳ */();
      if (this.spr_u2031_ > 0) {
         this.spr_u2026_[this.spr_u2031_ - 1]++;
      }
   }

   @Override
   public int spr_uFE3B__u2532_/* $VF was: spr︻┲ */() throws IOException {
      sprijq sprijq;
      if ((sprijq = this.spr_u2579__u2506_/* $VF was: spr╹┆ */()) != sprijq.spr_u00B6_ && sprijq != sprijq.spr_u2026_) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("hX]ENTHD\r"))
               .append(sprijq.spr_u00B6_)
               .append(sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z9\u000f/Z,\u001b(Z"))
               .append(sprijq)
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }

      int i = ((sprpcq)this.spr_u25A5__u2532_/* $VF was: spr▥┲ */()).spr_u2508__u2530_/* $VF was: spr┈┰ */();
      this.spr_u322B__u20E1__u2533_/* $VF was: spr㈫⃡┳ */();
      if (this.spr_u2031_ > 0) {
         this.spr_u2026_[this.spr_u2031_ - 1]++;
      }

      return i;
   }

   @Override
   public String spr_u233C__u224B_/* $VF was: spr⌼≋ */() {
      StringBuilder stringbuilder = new StringBuilder().append('$');

      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = ++i) {
         if (this.spr_u2020_[i] instanceof sprcjq) {
            if (this.spr_u2020_[++i] instanceof Iterator) {
               stringbuilder.append('[').append(this.spr_u2026_[i]).append(']');
            }
         } else if (this.spr_u2020_[i] instanceof spruzp) {
            if (this.spr_u2020_[++i] instanceof Iterator) {
               stringbuilder.append('.');
               if (this.spr_u2018_[i] != null) {
                  stringbuilder.append(this.spr_u2018_[i]);
               }
            }
         }
      }

      return stringbuilder.toString();
   }

   @Override
   public void spr_u2554__u2532_/* $VF was: spr╔┲ */() throws IOException {
      this.spr_u00AC__u2531_/* $VF was: spr¬┱ */(sprijq.spr_u201D_);
      sprcjq sprcjq = (sprcjq)this.spr_u25A5__u2532_/* $VF was: spr▥┲ */();
      this.spr_u252A__u2522_/* $VF was: spr┪┢ */(sprcjq.iterator());
      this.spr_u2026_[this.spr_u2031_ - 1] = 0;
   }

   @Override
   public void spr_u2122__u2532_/* $VF was: spr™┲ */() throws IOException {
      sprajq sprajq;
      if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u2018_) {
         this.spr_u322F__u20E0__u2533_/* $VF was: spr㈯⃠┳ */();
         sprajq = this;
         this.spr_u2018_[this.spr_u2031_ - 2] = "null";
      } else {
         this.spr_u322B__u20E1__u2533_/* $VF was: spr㈫⃡┳ */();
         if (this.spr_u2031_ > 0) {
            this.spr_u2018_[this.spr_u2031_ - 1] = "null";
         }

         sprajq = this;
      }

      if (sprajq.spr_u2031_ > 0) {
         this.spr_u2026_[this.spr_u2031_ - 1]++;
      }
   }

   @Override
   public String spr_u222E__u2532_/* $VF was: spr∮┲ */() throws IOException {
      sprijq sprijq;
      if ((sprijq = this.spr_u2579__u2506_/* $VF was: spr╹┆ */()) != sprijq.spr_u2026_ && sprijq != sprijq.spr_u00B6_) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("hX]ENTHD\r"))
               .append(sprijq.spr_u2026_)
               .append(sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z9\u000f/Z,\u001b(Z"))
               .append(sprijq)
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }

      String s = ((sprpcq)this.spr_u322B__u20E1__u2533_/* $VF was: spr㈫⃡┳ */()).spr_u246B__u2531_/* $VF was: spr⑫┱ */();
      if (this.spr_u2031_ > 0) {
         this.spr_u2026_[this.spr_u2031_ - 1]++;
      }

      return s;
   }

   private Object spr_u322B__u20E1__u2533_() {
      Object var10000 = this.spr_u2020_[--this.spr_u2031_];
      this.spr_u2020_[this.spr_u2031_] = null;
      return var10000;
   }

   private void spr_u00AC__u2531_(sprijq arg0) throws IOException {
      if (this.spr_u2579__u2506_() != arg0) {
         throw new IllegalStateException((new StringBuilder()).insert(0, sprory.spr_u2156__u201C_("hX]ENTHD\r")).append(arg0).append(sprlik.spr_u2156__u201C_("Z9\u000f/Z,\u001b(Z")).append(this.spr_u2579__u2506_()).append(this.spr_u2159__u2532_()).toString());
      }
   }

   private Object spr_u25A5__u2532_() {
      return this.spr_u2020_[this.spr_u2031_ - 1];
   }

   private void spr_u252A__u2522_(Object arg0) {
      if (this.spr_u2031_ == this.spr_u2020_.length) {
         int var2 = this.spr_u2031_ * 2;
         this.spr_u2020_ = Arrays.copyOf(this.spr_u2020_, var2);
         this.spr_u2026_ = Arrays.copyOf(this.spr_u2026_, var2);
         this.spr_u2018_ = (String[])Arrays.copyOf(this.spr_u2018_, var2);
      }

      this.spr_u2020_[this.spr_u2031_++] = arg0;
   }


   public sprajq(com.spire.presentation.packages.sprrbq arg0) {
      java.io.Reader recoveredValue0 = com.spire.presentation.packages.sprajq.spr_u203C_;
      super((java.io.Reader)(recoveredValue0));
      java.lang.Object[] recoveredValue1 = new java.lang.Object[32];
      this.spr_u2020_ = recoveredValue1;
      this.spr_u2031_ = 0;
      java.lang.String[] recoveredValue2 = new java.lang.String[32];
      this.spr_u2018_ = recoveredValue2;
      int[] recoveredValue3 = new int[32];
      this.spr_u2026_ = recoveredValue3;
      this.spr_u252A__u2522_((java.lang.Object)(arg0));
      return;
   }
}
