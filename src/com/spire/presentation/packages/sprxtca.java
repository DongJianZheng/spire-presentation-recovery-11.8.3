package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprxtca extends sprkxca {
   public static HashMap<Integer, Integer> spr_u201D_ = new HashMap<>();
   public static HashMap<Integer, Integer> spr_u2031_ = new HashMap<>();

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (char)spr_u2031_.get(i & 0xFF).intValue();
   }

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      if (spr_u201D_.containsKey(i)) {
         return spr_u201D_.get(i).byteValue();
      }

      short short34;
      switch (i) {
         case 161:
            short34 = 33;


            int b346 = 33;
            break;
         case 165:
            byte b345;
            short34 = b345 = 89;
            break;
         case 169:
            byte b344;
            short34 = b344 = 99;
            break;
         case 170:
            byte b343;
            short34 = b343 = 97;
            break;
         case 173:
            byte b342;
            short34 = b342 = 22;
            break;
         case 174:
            byte b341;
            short34 = b341 = 114;
            break;
         case 185:
            byte b340;
            short34 = b340 = 51;
            break;
         case 186:
            byte b339;
            short34 = b339 = 111;
            break;
         case 193:
            byte b338;
            short34 = b338 = 65;
            break;
         case 195:
            byte b337;
            short34 = b337 = 65;
            break;
         case 196:
            byte b336;
            short34 = b336 = 65;
            break;
         case 197:
            byte b335;
            short34 = b335 = 65;
            break;
         case 198:
            byte b334;
            short34 = b334 = 65;
            break;
         case 204:
            byte b333;
            short34 = b333 = 73;
            break;
         case 205:
            byte b332;
            short34 = b332 = 73;
            break;
         case 208:
            byte b331;
            short34 = b331 = 68;
            break;
         case 209:
            byte b330;
            short34 = b330 = 78;
            break;
         case 210:
            byte b329;
            short34 = b329 = 79;
            break;
         case 211:
            byte b328;
            short34 = b328 = 79;
            break;
         case 213:
            byte b327;
            short34 = b327 = 79;
            break;
         case 214:
            byte b326;
            short34 = b326 = 79;
            break;
         case 215:
            byte b325;
            short34 = b325 = 88;
            break;
         case 216:
            byte b324;
            short34 = b324 = 79;
            break;
         case 218:
            byte b323;
            short34 = b323 = 85;
            break;
         case 221:
            byte b322;
            short34 = b322 = 89;
            break;
         case 222:
            byte b321;
            short34 = b321 = 84;
            break;
         case 225:
            byte b320;
            short34 = b320 = 97;
            break;
         case 227:
            byte b319;
            short34 = b319 = 97;
            break;
         case 228:
            byte b318;
            short34 = b318 = 97;
            break;
         case 229:
            byte b317;
            short34 = b317 = 97;
            break;
         case 230:
            byte b316;
            short34 = b316 = 97;
            break;
         case 236:
            byte b315;
            short34 = b315 = 105;
            break;
         case 237:
            byte b314;
            short34 = b314 = 105;
            break;
         case 240:
            byte b313;
            short34 = b313 = 100;
            break;
         case 241:
            byte b312;
            short34 = b312 = 110;
            break;
         case 242:
            byte b311;
            short34 = b311 = 111;
            break;
         case 245:
            byte b310;
            short34 = b310 = 111;
            break;
         case 246:
            byte b309;
            short34 = b309 = 111;
            break;
         case 248:
            byte b308;
            short34 = b308 = 111;
            break;
         case 253:
            byte b307;
            short34 = b307 = 121;
            break;
         case 254:
            byte b306;
            short34 = b306 = 116;
            break;
         case 255:
            byte b305;
            short34 = b305 = 121;
            break;
         case 256:
            byte b304;
            short34 = b304 = 65;
            break;
         case 257:
            byte b303;
            short34 = b303 = 97;
            break;
         case 258:
            byte b302;
            short34 = b302 = 65;
            break;
         case 259:
            byte b301;
            short34 = b301 = 97;
            break;
         case 260:
            byte b300;
            short34 = b300 = 65;
            break;
         case 261:
            byte b299;
            short34 = b299 = 97;
            break;
         case 262:
            byte b298;
            short34 = b298 = 67;
            break;
         case 263:
            byte b297;
            short34 = b297 = 99;
            break;
         case 264:
            byte b296;
            short34 = b296 = 67;
            break;
         case 265:
            byte b295;
            short34 = b295 = 99;
            break;
         case 266:
            byte b294;
            short34 = b294 = 67;
            break;
         case 267:
            byte b293;
            short34 = b293 = 99;
            break;
         case 268:
            byte b292;
            short34 = b292 = 67;
            break;
         case 269:
            byte b291;
            short34 = b291 = 99;
            break;
         case 270:
            byte b290;
            short34 = b290 = 68;
            break;
         case 271:
            byte b289;
            short34 = b289 = 100;
            break;
         case 272:
            byte b288;
            short34 = b288 = 68;
            break;
         case 273:
            byte b287;
            short34 = b287 = 100;
            break;
         case 274:
            byte b286;
            short34 = b286 = 69;
            break;
         case 275:
            byte b285;
            short34 = b285 = 101;
            break;
         case 276:
            byte b284;
            short34 = b284 = 69;
            break;
         case 277:
            byte b283;
            short34 = b283 = 101;
            break;
         case 278:
            byte b282;
            short34 = b282 = 69;
            break;
         case 279:
            byte b281;
            short34 = b281 = 101;
            break;
         case 280:
            byte b280;
            short34 = b280 = 69;
            break;
         case 281:
            byte b279;
            short34 = b279 = 101;
            break;
         case 282:
            byte b278;
            short34 = b278 = 69;
            break;
         case 283:
            byte b277;
            short34 = b277 = 101;
            break;
         case 284:
            byte b276;
            short34 = b276 = 71;
            break;
         case 285:
            byte b275;
            short34 = b275 = 103;
            break;
         case 286:
            byte b274;
            short34 = b274 = 71;
            break;
         case 287:
            byte b273;
            short34 = b273 = 103;
            break;
         case 288:
            byte b272;
            short34 = b272 = 71;
            break;
         case 289:
            byte b271;
            short34 = b271 = 103;
            break;
         case 290:
            byte b270;
            short34 = b270 = 71;
            break;
         case 291:
            byte b269;
            short34 = b269 = 103;
            break;
         case 292:
            byte b268;
            short34 = b268 = 72;
            break;
         case 293:
            byte b267;
            short34 = b267 = 104;
            break;
         case 294:
            byte b266;
            short34 = b266 = 72;
            break;
         case 295:
            byte b265;
            short34 = b265 = 104;
            break;
         case 296:
            byte b264;
            short34 = b264 = 73;
            break;
         case 297:
            byte b263;
            short34 = b263 = 105;
            break;
         case 298:
            byte b262;
            short34 = b262 = 73;
            break;
         case 299:
            byte b261;
            short34 = b261 = 105;
            break;
         case 300:
            byte b260;
            short34 = b260 = 73;
            break;
         case 301:
            byte b259;
            short34 = b259 = 105;
            break;
         case 302:
            byte b258;
            short34 = b258 = 73;
            break;
         case 303:
            byte b257;
            short34 = b257 = 105;
            break;
         case 304:
            byte b256;
            short34 = b256 = 73;
            break;
         case 305:
            byte b255;
            short34 = b255 = 105;
            break;
         case 308:
            byte b254;
            short34 = b254 = 74;
            break;
         case 309:
            byte b253;
            short34 = b253 = 106;
            break;
         case 310:
            byte b252;
            short34 = b252 = 75;
            break;
         case 311:
            byte b251;
            short34 = b251 = 107;
            break;
         case 313:
            byte b250;
            short34 = b250 = 76;
            break;
         case 314:
            byte b249;
            short34 = b249 = 108;
            break;
         case 315:
            byte b248;
            short34 = b248 = 76;
            break;
         case 316:
            byte b247;
            short34 = b247 = 108;
            break;
         case 317:
            byte b246;
            short34 = b246 = 76;
            break;
         case 318:
            byte b245;
            short34 = b245 = 108;
            break;
         case 321:
            byte b244;
            short34 = b244 = 76;
            break;
         case 322:
            byte b243;
            short34 = b243 = 108;
            break;
         case 323:
            byte b242;
            short34 = b242 = 78;
            break;
         case 324:
            byte b241;
            short34 = b241 = 110;
            break;
         case 325:
            byte b240;
            short34 = b240 = 78;
            break;
         case 326:
            byte b239;
            short34 = b239 = 110;
            break;
         case 327:
            byte b238;
            short34 = b238 = 78;
            break;
         case 328:
            byte b237;
            short34 = b237 = 110;
            break;
         case 332:
            byte b236;
            short34 = b236 = 79;
            break;
         case 333:
            byte b235;
            short34 = b235 = 111;
            break;
         case 334:
            byte b234;
            short34 = b234 = 79;
            break;
         case 335:
            byte b233;
            short34 = b233 = 111;
            break;
         case 336:
            byte b232;
            short34 = b232 = 79;
            break;
         case 337:
            byte b231;
            short34 = b231 = 111;
            break;
         case 338:
            byte b230;
            short34 = b230 = 79;
            break;
         case 339:
            byte b229;
            short34 = b229 = 111;
            break;
         case 340:
            byte b228;
            short34 = b228 = 82;
            break;
         case 341:
            byte b227;
            short34 = b227 = 114;
            break;
         case 342:
            byte b226;
            short34 = b226 = 82;
            break;
         case 343:
            byte b225;
            short34 = b225 = 114;
            break;
         case 344:
            byte b224;
            short34 = b224 = 82;
            break;
         case 345:
            byte b223;
            short34 = b223 = 114;
            break;
         case 346:
            byte b222;
            short34 = b222 = 83;
            break;
         case 347:
            byte b221;
            short34 = b221 = 115;
            break;
         case 348:
            byte b220;
            short34 = b220 = 83;
            break;
         case 349:
            byte b219;
            short34 = b219 = 115;
            break;
         case 350:
            byte b218;
            short34 = b218 = 83;
            break;
         case 351:
            byte b217;
            short34 = b217 = 115;
            break;
         case 352:
            byte b216;
            short34 = b216 = 83;
            break;
         case 353:
            byte b215;
            short34 = b215 = 115;
            break;
         case 354:
            byte b214;
            short34 = b214 = 84;
            break;
         case 355:
            byte b213;
            short34 = b213 = 116;
            break;
         case 356:
            byte b212;
            short34 = b212 = 84;
            break;
         case 357:
            byte b211;
            short34 = b211 = 116;
            break;
         case 358:
            byte b210;
            short34 = b210 = 84;
            break;
         case 359:
            byte b209;
            short34 = b209 = 116;
            break;
         case 360:
            byte b208;
            short34 = b208 = 85;
            break;
         case 361:
            byte b207;
            short34 = b207 = 117;
            break;
         case 362:
            byte b206;
            short34 = b206 = 85;
            break;
         case 363:
            byte b205;
            short34 = b205 = 117;
            break;
         case 364:
            byte b204;
            short34 = b204 = 85;
            break;
         case 365:
            byte b203;
            short34 = b203 = 117;
            break;
         case 366:
            byte b202;
            short34 = b202 = 85;
            break;
         case 367:
            byte b201;
            short34 = b201 = 117;
            break;
         case 368:
            byte b200;
            short34 = b200 = 85;
            break;
         case 369:
            byte b199;
            short34 = b199 = 117;
            break;
         case 370:
            byte b198;
            short34 = b198 = 85;
            break;
         case 371:
            byte b197;
            short34 = b197 = 117;
            break;
         case 372:
            byte b196;
            short34 = b196 = 87;
            break;
         case 373:
            byte b195;
            short34 = b195 = 119;
            break;
         case 374:
            byte b194;
            short34 = b194 = 89;
            break;
         case 375:
            byte b193;
            short34 = b193 = 121;
            break;
         case 376:
            byte b192;
            short34 = b192 = 89;
            break;
         case 377:
            byte b191;
            short34 = b191 = 90;
            break;
         case 378:
            byte b190;
            short34 = b190 = 122;
            break;
         case 379:
            byte b189;
            short34 = b189 = 90;
            break;
         case 380:
            byte b188;
            short34 = b188 = 122;
            break;
         case 381:
            byte b187;
            short34 = b187 = 90;
            break;
         case 382:
            byte b186;
            short34 = b186 = 122;
            break;
         case 384:
            byte b185;
            short34 = b185 = 98;
            break;
         case 393:
            byte b184;
            short34 = b184 = 68;
            break;
         case 401:
            short short33;
            short34 = short33 = 159;
            break;
         case 407:
            byte b183;
            short34 = b183 = 73;
            break;
         case 410:
            byte b182;
            short34 = b182 = 108;
            break;
         case 415:
            byte b181;
            short34 = b181 = 79;
            break;
         case 416:
            byte b180;
            short34 = b180 = 79;
            break;
         case 417:
            byte b179;
            short34 = b179 = 111;
            break;
         case 425:
            short short32;
            short34 = short32 = 228;
            break;
         case 427:
            byte b178;
            short34 = b178 = 116;
            break;
         case 430:
            byte b177;
            short34 = b177 = 84;
            break;
         case 431:
            byte b176;
            short34 = b176 = 85;
            break;
         case 432:
            byte b175;
            short34 = b175 = 117;
            break;
         case 438:
            byte b174;
            short34 = b174 = 122;
            break;
         case 448:
            short short31;
            short34 = short31 = 179;
            break;
         case 451:
            byte b173;
            short34 = b173 = 33;
            break;
         case 461:
            byte b172;
            short34 = b172 = 65;
            break;
         case 462:
            byte b171;
            short34 = b171 = 97;
            break;
         case 463:
            byte b170;
            short34 = b170 = 73;
            break;
         case 464:
            byte b169;
            short34 = b169 = 105;
            break;
         case 465:
            byte b168;
            short34 = b168 = 79;
            break;
         case 466:
            byte b167;
            short34 = b167 = 111;
            break;
         case 467:
            byte b166;
            short34 = b166 = 85;
            break;
         case 468:
            byte b165;
            short34 = b165 = 117;
            break;
         case 469:
            byte b164;
            short34 = b164 = 85;
            break;
         case 470:
            byte b163;
            short34 = b163 = 117;
            break;
         case 471:
            byte b162;
            short34 = b162 = 85;
            break;
         case 472:
            byte b161;
            short34 = b161 = 117;
            break;
         case 473:
            byte b160;
            short34 = b160 = 85;
            break;
         case 474:
            byte b159;
            short34 = b159 = 117;
            break;
         case 475:
            byte b158;
            short34 = b158 = 85;
            break;
         case 476:
            byte b157;
            short34 = b157 = 117;
            break;
         case 478:
            byte b156;
            short34 = b156 = 65;
            break;
         case 479:
            byte b155;
            short34 = b155 = 97;
            break;
         case 484:
            byte b154;
            short34 = b154 = 71;
            break;
         case 485:
            byte b153;
            short34 = b153 = 103;
            break;
         case 486:
            byte b152;
            short34 = b152 = 71;
            break;
         case 487:
            byte b151;
            short34 = b151 = 103;
            break;
         case 488:
            byte b150;
            short34 = b150 = 75;
            break;
         case 489:
            byte b149;
            short34 = b149 = 107;
            break;
         case 490:
            byte b148;
            short34 = b148 = 79;
            break;
         case 491:
            byte b147;
            short34 = b147 = 111;
            break;
         case 492:
            byte b146;
            short34 = b146 = 79;
            break;
         case 493:
            byte b145;
            short34 = b145 = 111;
            break;
         case 496:
            byte b144;
            short34 = b144 = 106;
            break;
         case 609:
            byte b143;
            short34 = b143 = 103;
            break;
         case 632:
            short short30;
            short34 = short30 = 237;
            break;
         case 697:
            byte b142;
            short34 = b142 = 34;
            break;
         case 698:
            byte b141;
            short34 = b141 = 39;
            break;
         case 700:
            byte b140;
            short34 = b140 = 39;
            break;
         case 708:
            byte b139;
            short34 = b139 = 94;
            break;
         case 710:
            byte b138;
            short34 = b138 = 94;
            break;
         case 712:
            byte b137;
            short34 = b137 = 39;
            break;
         case 713:
            byte b136;
            short34 = b136 = 22;
            break;
         case 714:
            short short29;
            short34 = short29 = 161;
            break;
         case 715:
            byte b135;
            short34 = b135 = 96;
            break;
         case 717:
            byte b134;
            short34 = b134 = 95;
            break;
         case 730:
            short short28;
            short34 = short28 = 248;
            break;
         case 732:
            byte b133;
            short34 = b133 = 126;
            break;
         case 768:
            byte b132;
            short34 = b132 = 96;
            break;
         case 769:
            short short27;
            short34 = short27 = 161;
            break;
         case 770:
            byte b131;
            short34 = b131 = 94;
            break;
         case 771:
            byte b130;
            short34 = b130 = 126;
            break;
         case 772:
            byte b129;
            short34 = b129 = 22;
            break;
         case 773:
            byte b128;
            short34 = b128 = 22;
            break;
         case 776:
            short short26;
            short34 = short26 = 164;
            break;
         case 778:
            short short25;
            short34 = short25 = 248;
            break;
         case 782:
            short short24;
            short34 = short24 = 164;
            break;
         case 807:
            short short23;
            short34 = short23 = 165;
            break;
         case 817:
            byte b127;
            short34 = b127 = 95;
            break;
         case 818:
            byte b126;
            short34 = b126 = 95;
            break;
         case 894:
            byte b125;
            short34 = b125 = 59;
            break;
         case 913:
            short short22;
            short34 = short22 = 224;
            break;
         case 916:
            short short21;
            short34 = short21 = 235;
            break;
         case 917:
            short short20;
            short34 = short20 = 238;
            break;
         case 928:
            short short19;
            short34 = short19 = 227;
            break;
         case 932:
            short short18;
            short34 = short18 = 231;
            break;
         case 946:
            short short17;
            short34 = short17 = 225;
            break;
         case 956:
            short short16;
            short34 = short16 = 230;
            break;
         case 1211:
            byte b124;
            short34 = b124 = 104;
            break;
         case 1417:
            byte b123;
            short34 = b123 = 58;
            break;
         case 1642:
            byte b122;
            short34 = b122 = 37;
            break;
         case 8192:
            byte b121;
            short34 = b121 = 32;
            break;
         case 8193:
            byte b120;
            short34 = b120 = 32;
            break;
         case 8194:
            byte b119;
            short34 = b119 = 32;
            break;
         case 8195:
            byte b118;
            short34 = b118 = 32;
            break;
         case 8196:
            byte b117;
            short34 = b117 = 32;
            break;
         case 8197:
            byte b116;
            short34 = b116 = 32;
            break;
         case 8198:
            byte b115;
            short34 = b115 = 32;
            break;
         case 8208:
            byte b114;
            short34 = b114 = 45;
            break;
         case 8209:
            byte b113;
            short34 = b113 = 45;
            break;
         case 8211:
            byte b112;
            short34 = b112 = 45;
            break;
         case 8212:
            byte b111;
            short34 = b111 = 45;
            break;
         case 8216:
            byte b110;
            short34 = b110 = 39;
            break;
         case 8217:
            byte b109;
            short34 = b109 = 39;
            break;
         case 8218:
            byte b108;
            short34 = b108 = 39;
            break;
         case 8220:
            byte b107;
            short34 = b107 = 34;
            break;
         case 8221:
            byte b106;
            short34 = b106 = 34;
            break;
         case 8222:
            byte b105;
            short34 = b105 = 34;
            break;
         case 8224:
            short short15;
            short34 = short15 = 197;
            break;
         case 8225:
            short short14;
            short34 = short14 = 216;
            break;
         case 8226:
            byte b104;
            short34 = b104 = 7;
            break;
         case 8228:
            byte b103;
            short34 = b103 = 7;
            break;
         case 8230:
            byte b102;
            short34 = b102 = 7;
            break;
         case 8240:
            byte b101;
            short34 = b101 = 37;
            break;
         case 8242:
            byte b100;
            short34 = b100 = 39;
            break;
         case 8245:
            byte b99;
            short34 = b99 = 39;
            break;
         case 8249:
            byte b98;
            short34 = b98 = 60;
            break;
         case 8250:
            byte b97;
            short34 = b97 = 62;
            break;
         case 8252:
            byte b96;
            short34 = b96 = 19;
            break;
         case 8260:
            byte b95;
            short34 = b95 = 47;
            break;
         case 8304:
            byte b94;
            short34 = b94 = 48;
            break;
         case 8308:
            byte b93;
            short34 = b93 = 52;
            break;
         case 8309:
            byte b92;
            short34 = b92 = 53;
            break;
         case 8310:
            byte b91;
            short34 = b91 = 54;
            break;
         case 8311:
            byte b90;
            short34 = b90 = 55;
            break;
         case 8312:
            byte b89;
            short34 = b89 = 56;
            break;
         case 8320:
            byte b88;
            short34 = b88 = 48;
            break;
         case 8321:
            byte b87;
            short34 = b87 = 49;
            break;
         case 8322:
            short short13;
            short34 = short13 = 253;
            break;
         case 8323:
            short short12;
            short34 = short12 = 166;
            break;
         case 8324:
            byte b86;
            short34 = b86 = 52;
            break;
         case 8325:
            byte b85;
            short34 = b85 = 53;
            break;
         case 8326:
            byte b84;
            short34 = b84 = 54;
            break;
         case 8327:
            byte b83;
            short34 = b83 = 55;
            break;
         case 8328:
            byte b82;
            short34 = b82 = 56;
            break;
         case 8329:
            byte b81;
            short34 = b81 = 57;
            break;
         case 8356:
            short short11;
            short34 = short11 = 156;
            break;
         case 8359:
            byte b80;
            short34 = b80 = 80;
            break;
         case 8413:
            byte b79;
            short34 = b79 = 79;
            break;
         case 8450:
            byte b78;
            short34 = b78 = 67;
            break;
         case 8455:
            byte b77;
            short34 = b77 = 69;
            break;
         case 8458:
            byte b76;
            short34 = b76 = 103;
            break;
         case 8459:
            byte b75;
            short34 = b75 = 72;
            break;
         case 8460:
            byte b74;
            short34 = b74 = 72;
            break;
         case 8461:
            byte b73;
            short34 = b73 = 72;
            break;
         case 8462:
            byte b72;
            short34 = b72 = 104;
            break;
         case 8464:
            byte b71;
            short34 = b71 = 73;
            break;
         case 8465:
            byte b70;
            short34 = b70 = 73;
            break;
         case 8466:
            byte b69;
            short34 = b69 = 76;
            break;
         case 8467:
            byte b68;
            short34 = b68 = 108;
            break;
         case 8469:
            byte b67;
            short34 = b67 = 78;
            break;
         case 8472:
            byte b66;
            short34 = b66 = 112;
            break;
         case 8473:
            byte b65;
            short34 = b65 = 80;
            break;
         case 8474:
            byte b64;
            short34 = b64 = 81;
            break;
         case 8475:
            byte b63;
            short34 = b63 = 82;
            break;
         case 8476:
            byte b62;
            short34 = b62 = 82;
            break;
         case 8477:
            byte b61;
            short34 = b61 = 82;
            break;
         case 8482:
            byte b60;
            short34 = b60 = 116;
            break;
         case 8484:
            byte b59;
            short34 = b59 = 90;
            break;
         case 8486:
            short short10;
            short34 = short10 = 234;
            break;
         case 8488:
            byte b58;
            short34 = b58 = 90;
            break;
         case 8490:
            byte b57;
            short34 = b57 = 75;
            break;
         case 8491:
            byte b56;
            short34 = b56 = 65;
            break;
         case 8492:
            byte b55;
            short34 = b55 = 66;
            break;
         case 8493:
            byte b54;
            short34 = b54 = 67;
            break;
         case 8494:
            byte b53;
            short34 = b53 = 101;
            break;
         case 8495:
            byte b52;
            short34 = b52 = 101;
            break;
         case 8496:
            byte b51;
            short34 = b51 = 69;
            break;
         case 8497:
            byte b50;
            short34 = b50 = 70;
            break;
         case 8499:
            byte b49;
            short34 = b49 = 77;
            break;
         case 8500:
            byte b48;
            short34 = b48 = 111;
            break;
         case 8592:
            byte b47;
            short34 = b47 = 27;
            break;
         case 8593:
            byte b46;
            short34 = b46 = 24;
            break;
         case 8594:
            byte b45;
            short34 = b45 = 26;
            break;
         case 8595:
            byte b44;
            short34 = b44 = 25;
            break;
         case 8596:
            byte b43;
            short34 = b43 = 29;
            break;
         case 8597:
            byte b42;
            short34 = b42 = 18;
            break;
         case 8616:
            byte b41;
            short34 = b41 = 23;
            break;
         case 8709:
            byte b40;
            short34 = b40 = 79;
            break;
         case 8721:
            short short9;
            short34 = short9 = 228;
            break;
         case 8722:
            byte b39;
            short34 = b39 = 95;
            break;
         case 8723:
            short short8;
            short34 = short8 = 241;
            break;
         case 8725:
            byte b38;
            short34 = b38 = 47;
            break;
         case 8726:
            byte b37;
            short34 = b37 = 92;
            break;
         case 8727:
            byte b36;
            short34 = b36 = 42;
            break;
         case 8728:
            short short7;
            short34 = short7 = 248;
            break;
         case 8735:
            byte b35;
            short34 = b35 = 28;
            break;
         case 8739:
            byte b34;
            short34 = b34 = 124;
            break;
         case 8758:
            byte b33;
            short34 = b33 = 58;
            break;
         case 8764:
            byte b32;
            short34 = b32 = 126;
            break;
         case 8810:
            short short6;
            short34 = short6 = 174;
            break;
         case 8811:
            short short5;
            short34 = short5 = 175;
            break;
         case 8901:
            byte b31;
            short34 = b31 = 7;
            break;
         case 8962:
            byte b30;
            short34 = b30 = 127;
            break;
         case 8963:
            byte b29;
            short34 = b29 = 94;
            break;
         case 9001:
            byte b28;
            short34 = b28 = 60;
            break;
         case 9002:
            byte b27;
            short34 = b27 = 62;
            break;
         case 9644:
            byte b26;
            short34 = b26 = 22;
            break;
         case 9650:
            byte b25;
            short34 = b25 = 30;
            break;
         case 9658:
            byte b24;
            short34 = b24 = 16;
            break;
         case 9660:
            byte b23;
            short34 = b23 = 31;
            break;
         case 9668:
            byte b22;
            short34 = b22 = 17;
            break;
         case 9675:
            byte b21;
            short34 = b21 = 9;
            break;
         case 9688:
            byte b20;
            short34 = b20 = 8;
            break;
         case 9689:
            byte b19;
            short34 = b19 = 10;
            break;
         case 9786:
            byte b18;
            short34 = b18 = 1;
            break;
         case 9787:
            byte b17;
            short34 = b17 = 2;
            break;
         case 9788:
            byte b16;
            short34 = b16 = 15;
            break;
         case 9792:
            byte b15;
            short34 = b15 = 12;
            break;
         case 9794:
            byte b14;
            short34 = b14 = 11;
            break;
         case 9824:
            byte b13;
            short34 = b13 = 6;
            break;
         case 9827:
            byte b12;
            short34 = b12 = 5;
            break;
         case 9829:
            byte b11;
            short34 = b11 = 3;
            break;
         case 9830:
            byte b10;
            short34 = b10 = 4;
            break;
         case 9834:
            byte b9;
            short34 = b9 = 13;
            break;
         case 9835:
            byte b8;
            short34 = b8 = 14;
            break;
         case 10003:
            short short4;
            short34 = short4 = 251;
            break;
         case 10072:
            short short3;
            short34 = short3 = 179;
            break;
         case 12288:
            byte b7;
            short34 = b7 = 32;
            break;
         case 12295:
            byte b6;
            short34 = b6 = 79;
            break;
         case 12296:
            byte b5;
            short34 = b5 = 60;
            break;
         case 12297:
            byte b4;
            short34 = b4 = 62;
            break;
         case 12298:
            short short2;
            short34 = short2 = 174;
            break;
         case 12299:
            short short1;
            short34 = short1 = 175;
            break;
         case 12314:
            byte b3;
            short34 = b3 = 91;
            break;
         case 12315:
            byte b2;
            short34 = b2 = 93;
            break;
         case 12539:
            byte b1;
            short34 = b1 = 7;
            break;
         default:
            byte b0;
            short34 = b0 = 63;
      }

      return (byte)short34;
   }

   static {
      spr_u2031_.put(0, 0);
      spr_u2031_.put(1, 1);
      spr_u2031_.put(2, 2);
      spr_u2031_.put(3, 3);
      spr_u2031_.put(4, 4);
      spr_u2031_.put(5, 5);
      spr_u2031_.put(6, 6);
      spr_u2031_.put(7, 7);
      spr_u2031_.put(8, 8);
      spr_u2031_.put(9, 9);
      spr_u2031_.put(10, 10);
      spr_u2031_.put(11, 11);
      spr_u2031_.put(12, 12);
      spr_u2031_.put(13, 13);
      spr_u2031_.put(14, 14);
      spr_u2031_.put(15, 15);
      spr_u2031_.put(16, 16);
      spr_u2031_.put(17, 17);
      spr_u2031_.put(18, 18);
      spr_u2031_.put(19, 19);
      spr_u2031_.put(20, 20);
      spr_u2031_.put(21, 21);
      spr_u2031_.put(22, 22);
      spr_u2031_.put(23, 23);
      spr_u2031_.put(24, 24);
      spr_u2031_.put(25, 25);
      spr_u2031_.put(26, 26);
      spr_u2031_.put(27, 27);
      spr_u2031_.put(28, 28);
      spr_u2031_.put(29, 29);
      spr_u2031_.put(30, 30);
      spr_u2031_.put(31, 31);
      spr_u2031_.put(32, 32);
      spr_u2031_.put(33, 33);
      spr_u2031_.put(34, 34);
      spr_u2031_.put(35, 35);
      spr_u2031_.put(36, 36);
      spr_u2031_.put(37, 37);
      spr_u2031_.put(38, 38);
      spr_u2031_.put(39, 39);
      spr_u2031_.put(40, 40);
      spr_u2031_.put(41, 41);
      spr_u2031_.put(42, 42);
      spr_u2031_.put(43, 43);
      spr_u2031_.put(44, 44);
      spr_u2031_.put(45, 45);
      spr_u2031_.put(46, 46);
      spr_u2031_.put(47, 47);
      spr_u2031_.put(48, 48);
      spr_u2031_.put(49, 49);
      spr_u2031_.put(50, 50);
      spr_u2031_.put(51, 51);
      spr_u2031_.put(52, 52);
      spr_u2031_.put(53, 53);
      spr_u2031_.put(54, 54);
      spr_u2031_.put(55, 55);
      spr_u2031_.put(56, 56);
      spr_u2031_.put(57, 57);
      spr_u2031_.put(58, 58);
      spr_u2031_.put(59, 59);
      spr_u2031_.put(60, 60);
      spr_u2031_.put(61, 61);
      spr_u2031_.put(62, 62);
      spr_u2031_.put(63, 63);
      spr_u2031_.put(64, 64);
      spr_u2031_.put(65, 65);
      spr_u2031_.put(66, 66);
      spr_u2031_.put(67, 67);
      spr_u2031_.put(68, 68);
      spr_u2031_.put(69, 69);
      spr_u2031_.put(70, 70);
      spr_u2031_.put(71, 71);
      spr_u2031_.put(72, 72);
      spr_u2031_.put(73, 73);
      spr_u2031_.put(74, 74);
      spr_u2031_.put(75, 75);
      spr_u2031_.put(76, 76);
      spr_u2031_.put(77, 77);
      spr_u2031_.put(78, 78);
      spr_u2031_.put(79, 79);
      spr_u2031_.put(80, 80);
      spr_u2031_.put(81, 81);
      spr_u2031_.put(82, 82);
      spr_u2031_.put(83, 83);
      spr_u2031_.put(84, 84);
      spr_u2031_.put(85, 85);
      spr_u2031_.put(86, 86);
      spr_u2031_.put(87, 87);
      spr_u2031_.put(88, 88);
      spr_u2031_.put(89, 89);
      spr_u2031_.put(90, 90);
      spr_u2031_.put(91, 91);
      spr_u2031_.put(92, 92);
      spr_u2031_.put(93, 93);
      spr_u2031_.put(94, 94);
      spr_u2031_.put(95, 95);
      spr_u2031_.put(96, 96);
      spr_u2031_.put(97, 97);
      spr_u2031_.put(98, 98);
      spr_u2031_.put(99, 99);
      spr_u2031_.put(100, 100);
      spr_u2031_.put(101, 101);
      spr_u2031_.put(102, 102);
      spr_u2031_.put(103, 103);
      spr_u2031_.put(104, 104);
      spr_u2031_.put(105, 105);
      spr_u2031_.put(106, 106);
      spr_u2031_.put(107, 107);
      spr_u2031_.put(108, 108);
      spr_u2031_.put(109, 109);
      spr_u2031_.put(110, 110);
      spr_u2031_.put(111, 111);
      spr_u2031_.put(112, 112);
      spr_u2031_.put(113, 113);
      spr_u2031_.put(114, 114);
      spr_u2031_.put(115, 115);
      spr_u2031_.put(116, 116);
      spr_u2031_.put(117, 117);
      spr_u2031_.put(118, 118);
      spr_u2031_.put(119, 119);
      spr_u2031_.put(120, 120);
      spr_u2031_.put(121, 121);
      spr_u2031_.put(122, 122);
      spr_u2031_.put(123, 123);
      spr_u2031_.put(124, 124);
      spr_u2031_.put(125, 125);
      spr_u2031_.put(126, 126);
      spr_u2031_.put(127, 127);
      spr_u2031_.put(128, 199);
      spr_u2031_.put(129, 252);
      spr_u2031_.put(130, 233);
      spr_u2031_.put(131, 226);
      spr_u2031_.put(132, 194);
      spr_u2031_.put(133, 224);
      spr_u2031_.put(134, 182);
      spr_u2031_.put(135, 231);
      spr_u2031_.put(136, 234);
      spr_u2031_.put(137, 235);
      spr_u2031_.put(138, 232);
      spr_u2031_.put(139, 239);
      spr_u2031_.put(140, 238);
      spr_u2031_.put(141, 8215);
      spr_u2031_.put(142, 192);
      spr_u2031_.put(143, 167);
      spr_u2031_.put(144, 201);
      spr_u2031_.put(145, 200);
      spr_u2031_.put(146, 202);
      spr_u2031_.put(147, 244);
      spr_u2031_.put(148, 203);
      spr_u2031_.put(149, 207);
      spr_u2031_.put(150, 251);
      spr_u2031_.put(151, 249);
      spr_u2031_.put(152, 164);
      spr_u2031_.put(153, 212);
      spr_u2031_.put(154, 220);
      spr_u2031_.put(155, 162);
      spr_u2031_.put(156, 163);
      spr_u2031_.put(157, 217);
      spr_u2031_.put(158, 219);
      spr_u2031_.put(159, 402);
      spr_u2031_.put(160, 166);
      spr_u2031_.put(161, 180);
      spr_u2031_.put(162, 243);
      spr_u2031_.put(163, 250);
      spr_u2031_.put(164, 168);
      spr_u2031_.put(165, 184);
      spr_u2031_.put(166, 179);
      spr_u2031_.put(167, 175);
      spr_u2031_.put(168, 206);
      spr_u2031_.put(169, 8976);
      spr_u2031_.put(170, 172);
      spr_u2031_.put(171, 189);
      spr_u2031_.put(172, 188);
      spr_u2031_.put(173, 190);
      spr_u2031_.put(174, 171);
      spr_u2031_.put(175, 187);
      spr_u2031_.put(176, 9617);
      spr_u2031_.put(177, 9618);
      spr_u2031_.put(178, 9619);
      spr_u2031_.put(179, 9474);
      spr_u2031_.put(180, 9508);
      spr_u2031_.put(181, 9569);
      spr_u2031_.put(182, 9570);
      spr_u2031_.put(183, 9558);
      spr_u2031_.put(184, 9557);
      spr_u2031_.put(185, 9571);
      spr_u2031_.put(186, 9553);
      spr_u2031_.put(187, 9559);
      spr_u2031_.put(188, 9565);
      spr_u2031_.put(189, 9564);
      spr_u2031_.put(190, 9563);
      spr_u2031_.put(191, 9488);
      spr_u2031_.put(192, 9492);
      spr_u2031_.put(193, 9524);
      spr_u2031_.put(194, 9516);
      spr_u2031_.put(195, 9500);
      spr_u2031_.put(196, 9472);
      spr_u2031_.put(197, 9532);
      spr_u2031_.put(198, 9566);
      spr_u2031_.put(199, 9567);
      spr_u2031_.put(200, 9562);
      spr_u2031_.put(201, 9556);
      spr_u2031_.put(202, 9577);
      spr_u2031_.put(203, 9574);
      spr_u2031_.put(204, 9568);
      spr_u2031_.put(205, 9552);
      spr_u2031_.put(206, 9580);
      spr_u2031_.put(207, 9575);
      spr_u2031_.put(208, 9576);
      spr_u2031_.put(209, 9572);
      spr_u2031_.put(210, 9573);
      spr_u2031_.put(211, 9561);
      spr_u2031_.put(212, 9560);
      spr_u2031_.put(213, 9554);
      spr_u2031_.put(214, 9555);
      spr_u2031_.put(215, 9579);
      spr_u2031_.put(216, 9578);
      spr_u2031_.put(217, 9496);
      spr_u2031_.put(218, 9484);
      spr_u2031_.put(219, 9608);
      spr_u2031_.put(220, 9604);
      spr_u2031_.put(221, 9612);
      spr_u2031_.put(222, 9616);
      spr_u2031_.put(223, 9600);
      spr_u2031_.put(224, 945);
      spr_u2031_.put(225, 223);
      spr_u2031_.put(226, 915);
      spr_u2031_.put(227, 960);
      spr_u2031_.put(228, 931);
      spr_u2031_.put(229, 963);
      spr_u2031_.put(230, 181);
      spr_u2031_.put(231, 964);
      spr_u2031_.put(232, 934);
      spr_u2031_.put(233, 920);
      spr_u2031_.put(234, 937);
      spr_u2031_.put(235, 948);
      spr_u2031_.put(236, 8734);
      spr_u2031_.put(237, 966);
      spr_u2031_.put(238, 949);
      spr_u2031_.put(239, 8745);
      spr_u2031_.put(240, 8801);
      spr_u2031_.put(241, 177);
      spr_u2031_.put(242, 8805);
      spr_u2031_.put(243, 8804);
      spr_u2031_.put(244, 8992);
      spr_u2031_.put(245, 8993);
      spr_u2031_.put(246, 247);
      spr_u2031_.put(247, 8776);
      spr_u2031_.put(248, 176);
      spr_u2031_.put(249, 8729);
      spr_u2031_.put(250, 183);
      spr_u2031_.put(251, 8730);
      spr_u2031_.put(252, 8319);
      spr_u2031_.put(253, 178);
      spr_u2031_.put(254, 9632);
      spr_u2031_.put(255, 160);
      Iterator iterator = spr_u2031_.entrySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spr_u201D_.put((Integer)entry.getValue(), (Integer)entry.getKey());
      }
   }

   public sprxtca() {
      super(863);
   }
}
