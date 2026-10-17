package com.spire.presentation.packages;


import com.spire.presentation.packages.sprpjz;
import com.spire.presentation.packages.spruhj;
import java.util.Arrays;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

public class sprwzp implements Closeable, Flushable {
   private boolean spr_u00AE_;
   private boolean spr_u00A9_;
   private String spr_u2019_;
   private int[] spr_u00B6_;
   private static final String[] spr_u201C_;
   private final Writer spr_u2018_;
   private String spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private String spr_u201D_;
   private static final String[] spr_u2031_;

   public boolean spr_u2157__u2532_/* $VF was: spr⅗┲ */() {
      return this.spr_u2026_;
   }

   public final boolean spr_u21C7__u2532_/* $VF was: spr⇇┲ */() {
      return this.spr_u00A9_;
   }

   public sprwzp spr_u2019__u2532_/* $VF was: spr’┲ */(Number number) throws IOException {
      if (number == null) {
         return this.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         this.spr_u2513__u2532_/* $VF was: spr┓┲ */();
         String s = number.toString();
         if (this.spr_u2026_ || !s.equals("-Infinity") && !s.equals("Infinity") && !s.equals("NaN")) {
            this.spr_u2588__u2532_/* $VF was: spr█┲ */();
            this.spr_u2018_.append(s);
            return this;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "x\r[\u001dD\u0011UX@\u0019Z\rS\u000b\u0016\u0015C\u000bBXT\u001d\u0016\u001e_\u0016_\fST\u0016\u001aC\f\u0016\u000fW\u000b\u0016"
                     )
                  )
                  .append(number)
                  .toString()
            );
         }
      }
   }

   public sprwzp(Writer writer) {
      int[] aint = new int[32];
      boolean flag = true;
      this.spr_u00B6_ = aint;
      this.spr_u203C_ = 0;
      this.spr_u00B6__u2522_/* $VF was: spr¶┢ */(6);
      this.spr_u2019_ = ":";
      this.spr_u00A9_ = true;
      if (writer == null) {
         throw new NullPointerException(spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0013.Fg[z\b/\n6"));
      }

      this.spr_u2018_ = writer;
   }

   public sprwzp spr_u2444__u2531_/* $VF was: spr⑄┱ */() throws IOException {
      return this.spr_u233C__u2531_/* $VF was: spr⌼┱ */(1, 2, ']');
   }

   public sprwzp spr_u2533__u2532_/* $VF was: spr┳┲ */(boolean i) throws IOException {
      this.spr_u2513__u2532_/* $VF was: spr┓┲ */();
      this.spr_u2588__u2532_/* $VF was: spr█┲ */();
      this.spr_u2018_.write(i ? "true" : "false");
      return this;
   }

   public sprwzp spr_u2521__u2532_/* $VF was: spr┡┲ */(long i) throws IOException {
      this.spr_u2513__u2532_/* $VF was: spr┓┲ */();
      this.spr_u2588__u2532_/* $VF was: spr█┲ */();
      this.spr_u2018_.write(Long.toString(i));
      return this;
   }

   public final void spr_u25A6__u2532_/* $VF was: spr▦┲ */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   public sprwzp spr_u2021__u2531_/* $VF was: spr‡┱ */(String s) throws IOException {
      if (s == null) {
         return this.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      }

      this.spr_u2513__u2532_/* $VF was: spr┓┲ */();
      this.spr_u2588__u2532_/* $VF was: spr█┲ */();
      this.spr_u2018_.append(s);
      return this;
   }

   public final void spr_u2023__u2532_/* $VF was: spr‣┲ */(boolean i) {
      this.spr_u00AE_ = (boolean)i;
   }

   public sprwzp spr_u2541__u2532_/* $VF was: spr╁┲ */(Boolean obool) throws IOException {
      if (obool == null) {
         return this.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      }

      this.spr_u2513__u2532_/* $VF was: spr┓┲ */();
      this.spr_u2588__u2532_/* $VF was: spr█┲ */();
      this.spr_u2018_.write(obool ? "true" : "false");
      return this;
   }

   public final void spr_u2102__u2533_/* $VF was: sprℂ┳ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public sprwzp spr_u252D__u2532_/* $VF was: spr┭┲ */() throws IOException {
      this.spr_u2513__u2532_/* $VF was: spr┓┲ */();
      return this.spr_u2511__u2532_/* $VF was: spr┑┲ */(3, '{');
   }

   public sprwzp spr_u215D__u2532_/* $VF was: spr⅝┲ */(double d0) throws IOException {
      this.spr_u2513__u2532_/* $VF was: spr┓┲ */();
      if (this.spr_u2026_ || !Double.isNaN(d0) && !Double.isInfinite(d0)) {
         this.spr_u2588__u2532_/* $VF was: spr█┲ */();
         this.spr_u2018_.append(Double.toString(d0));
         return this;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "x\r[\u001dD\u0011UX@\u0019Z\rS\u000b\u0016\u0015C\u000bBXT\u001d\u0016\u001e_\u0016_\fST\u0016\u001aC\f\u0016\u000fW\u000b\u0016"
                  )
               )
               .append(d0)
               .toString()
         );
      }
   }

   public final boolean spr_u2517__u2532_/* $VF was: spr┗┲ */() {
      return this.spr_u00AE_;
   }

   public sprwzp spr_u2526__u232E_/* $VF was: spr┦⌮ */() throws IOException {
      sprwzp sprwzp;
      if (this.spr_u201D_ != null) {
         if (!this.spr_u00A9_) {
            this.spr_u201D_ = null;
            return this;
         }

         sprwzp = this;
         this.spr_u2513__u2532_/* $VF was: spr┓┲ */();
      } else {
         sprwzp = this;
      }

      sprwzp.spr_u2588__u2532_/* $VF was: spr█┲ */();
      this.spr_u2018_.write("null");
      return this;
   }

   public sprwzp spr_u2554__u2532_/* $VF was: spr╔┲ */() throws IOException {
      this.spr_u2513__u2532_/* $VF was: spr┓┲ */();
      return this.spr_u2511__u2532_/* $VF was: spr┑┲ */(1, '[');
   }

   public sprwzp spr_u2019__u2531_/* $VF was: spr’┱ */(String s) throws IOException {
      if (s == null) {
         return this.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      }

      this.spr_u2513__u2532_/* $VF was: spr┓┲ */();
      this.spr_u2588__u2532_/* $VF was: spr█┲ */();
      this.spr_u2580__u2532_/* $VF was: spr▀┲ */(s);
      return this;
   }

   @Override
   public void flush() throws IOException {
      if (this.spr_u203C_ == 0) {
         throw new IllegalStateException(spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u00155\b\r\u00143\u0012?\u0014z\u000f)F9\n5\u0015?\u0002t"));
      }

      this.spr_u2018_.flush();
   }

   @Override
   public void close() throws IOException {
      this.spr_u2018_.close();
      int i = this.spr_u203C_;
      if (this.spr_u203C_ <= 1 && (i != 1 || this.spr_u00B6_[i - 1] == 7)) {
         this.spr_u203C_ = 0;
      } else {
         throw new IOException(sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0016U\u0017[\bZ\u001dB\u001d\u0016\u001cY\u001bC\u0015S\u0016B"));
      }
   }

   public sprwzp spr_u2102__u2532_/* $VF was: sprℂ┲ */() throws IOException {
      return this.spr_u233C__u2531_/* $VF was: spr⌼┱ */(3, 5, '}');
   }

   public final void spr_u2022__u2532_/* $VF was: spr•┲ */(String s) {
      if (s.length() == 0) {
         this.spr_u2020_ = null;
         this.spr_u2019_ = ":";
      } else {
         this.spr_u2020_ = s;
         this.spr_u2019_ = ": ";
      }
   }

   public sprwzp spr_u2109__u2532_/* $VF was: spr℉┲ */(String s) throws IOException {
      if (s == null) {
         throw new NullPointerException(spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b;\u000b?Fg[z\b/\n6"));
      }

      if (this.spr_u201D_ != null) {
         throw new IllegalStateException();
      }

      if (this.spr_u203C_ == 0) {
         throw new IllegalStateException(sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u000bY\u0016a\n_\fS\n\u0016\u0011EXU\u0014Y\u000bS\u001c\u0018"));
      }

      this.spr_u201D_ = s;
      return this;
   }

   static {
      String[] astring = new String[128];
      boolean flag = true;
      spr_u201C_ = astring;

      int i;
      for (int j = i = 0; j <= 31; j = i) {
         astring = spr_u201C_;
         int k = i;
         String s = spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(":/CjR\"");
         Object[] aobject = new Object[1];
         boolean flag1 = true;
         aobject[0] = i;
         String s1 = String.format(s, aobject);
         i++;
         astring[k] = s1;
      }

      spr_u201C_[34] = sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0014");
      spr_u201C_[92] = spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0006");
      spr_u201C_[9] = sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$B");
      spr_u201C_[8] = spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(":8");
      spr_u201C_[10] = sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$X");
      spr_u201C_[13] = spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(":(");
      spr_u201C_[12] = sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$P");
      spr_u2031_ = (String[])spr_u201C_.clone();
      spr_u2031_[60] = spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(":/VjU9");
      spr_u2031_[62] = sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$CH\u0006KS");
      spr_u2031_[38] = spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(":/VjTl");
      spr_u2031_[61] = sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$CH\u0006KR");
      spr_u2031_[39] = spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(":/VjTm");
   }

   private void spr_u2513__u2532_() throws IOException {
      if (this.spr_u201D_ != null) {
         this.spr_u233A__u2532_();
         this.spr_u2580__u2532_(this.spr_u201D_);
         this.spr_u201D_ = null;
      }

   }

   private void spr_u2588__u2532_() throws IOException {
      switch (this.spr_u2579__u2506_()) {
         case 1:

            this.spr_u2514__u2532_(2);
            this.spr_u253D__u2532_();
            return;
         case 2:
            this.spr_u2018_.append(',');
            this.spr_u253D__u2532_();
            return;
         case 3:
         case 5:
         default:
            throw new IllegalStateException(sprpjz.spr_u2156__u201C_("6S\u000bB\u0011X\u001f\u0016\bD\u0017T\u0014S\u0015\u0018"));
         case 4:
            this.spr_u2018_.append(this.spr_u2019_);
            this.spr_u2514__u2532_(5);
            return;
         case 7:
            if (!this.spr_u2026_) {
               throw new IllegalStateException(spruhj.spr_u2156__u201C_(",\t)\u0014F7\u0013)\u0012z\u000e;\u0010?F5\b6\u001fz\t4\u0003z\u00125\u0016w\n?\u0010?\nz\u0010;\n/\u0003t"));
            }
         case 6:
            this.spr_u2514__u2532_(7);
      }
   }

   private void spr_u2514__u2532_(int arg0) {
      this.spr_u00B6_[this.spr_u203C_ - 1] = arg0;
   }

   private sprwzp spr_u233C__u2531_(int arg0, int arg1, char arg2) throws IOException {
      int var4;
      if ((var4 = this.spr_u2579__u2506_()) != arg1 && var4 != arg0) {
         throw new IllegalStateException(sprpjz.spr_u2156__u201C_("6S\u000bB\u0011X\u001f\u0016\bD\u0017T\u0014S\u0015\u0018"));
      } else if (this.spr_u201D_ != null) {
         throw new IllegalStateException((new StringBuilder()).insert(0, spruhj.spr_u2156__u201C_("\u001e\u00074\u00016\u000f4\u0001z\b;\u000b?\\z")).append(this.spr_u201D_).toString());
      } else {
         --this.spr_u203C_;
         if (var4 == arg1) {
            this.spr_u253D__u2532_();
         }

         this.spr_u2018_.write(arg2);
         return this;
      }
   }

   private sprwzp spr_u2511__u2532_(int arg0, char arg1) throws IOException {
      this.spr_u2588__u2532_();
      this.spr_u00B6__u2522_(arg0);
      this.spr_u2018_.write(arg1);
      return this;
   }

   private void spr_u2580__u2532_(String arg0) throws IOException {
      String[] var2 = this.spr_u00AE_ ? spr_u2031_ : spr_u201C_;
      this.spr_u2018_.write(34);
      int var3 = 0;
      int var4 = arg0.length();

      int var5;
      for(int var10000 = var5 = 0; var10000 < var4; var10000 = var5) {
         label50: {
            String var7;
            label42: {
               char var6;
               if ((var6 = arg0.charAt(var5)) < 128) {
                  if ((var7 = var2[var6]) == null) {
                     break label50;
                  }
               } else {
                  if (var6 == 8232) {
                     var7 = spruhj.spr_u2156__u201C_(":/TjTb");
                     var10000 = var3;
                     break label42;
                  }

                  if (var6 != 8233) {
                     break label50;
                  }

                  var7 = sprpjz.spr_u2156__u201C_("$CJ\u0006J\u000f");
               }

               var10000 = var3;
            }

            if (var10000 < var5) {
               this.spr_u2018_.write(arg0, var3, var5 - var3);
            }

            this.spr_u2018_.write(var7);
            var3 = var5 + 1;
         }

         ++var5;
      }

      if (var3 < var4) {
         this.spr_u2018_.write(arg0, var3, var4 - var3);
      }

      this.spr_u2018_.write(34);
   }

   private void spr_u253D__u2532_() throws IOException {
      if (this.spr_u2020_ != null) {
         this.spr_u2018_.write(10);
         int var1 = 1;
         int var2 = this.spr_u203C_;

         for(int var10000 = var1; var10000 < var2; var10000 = var1) {
            ++var1;
            this.spr_u2018_.write(this.spr_u2020_);
         }

      }
   }

   private /* synthetic */ void spr_u00B6__u2522_(int arg0) {
        sprwzp sprwzp2 = this;
        if (sprwzp2.spr_u203C_ == sprwzp2.spr_u00B6_.length) {
            this.spr_u00B6_ = Arrays.copyOf(this.spr_u00B6_, this.spr_u203C_ * 2);
        }
        this.spr_u00B6_[this.spr_u203C_++] = arg0;
    }

   private /* synthetic */ int spr_u2579__u2506_() {
        if (this.spr_u203C_ == 0) {
            throw new IllegalStateException(spruhj.spr_u2156__u201C_((String)"\u0010\u00155\b\r\u00143\u0012?\u0014z\u000f)F9\n5\u0015?\u0002t"));
        }
        sprwzp sprwzp2 = this;
        return sprwzp2.spr_u00B6_[sprwzp2.spr_u203C_ - 1];
    }

   private void spr_u233A__u2532_() throws java.io.IOException {
      int recoveredValue0 = this.spr_u2579__u2506_();
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != 5) {
         if (!(recoveredValue1 == 3)) {
            java.lang.IllegalStateException recoveredValue5 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprpjz.spr_u2156__u201C_((java.lang.String)(("6S\u000bB\u0011X\u001f\u0016\bD\u0017T\u0014S\u0015\u0018"))))));
            throw recoveredValue5;
         }
         this.spr_u253D__u2532_();
         this.spr_u2514__u2532_((int)(4));
         return;
      } else {
         java.io.Writer recoveredValue6 = ((com.spire.presentation.packages.sprwzp)(this)).spr_u2018_;
         ((java.io.Writer)(recoveredValue6)).write((int)(44));
         this.spr_u253D__u2532_();
         this.spr_u2514__u2532_((int)(4));
         return;
      }
   }
}
