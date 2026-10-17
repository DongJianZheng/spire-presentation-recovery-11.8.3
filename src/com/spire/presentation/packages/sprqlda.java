package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprqlda extends sprkxca {
   public static HashMap<Integer, Integer> spr_u201D_ = new HashMap<>();
   public static HashMap<Integer, Integer> spr_u2031_ = new HashMap<>();

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (char)spr_u201D_.get(i & 0xFF).intValue();
   }

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      if (spr_u2031_.containsKey(i)) {
         return spr_u2031_.get(i).byteValue();
      }

      char c7;
      switch (i) {
         case 376:
            c7 = 232;


            int short9 = 232;
            break;
         case 8254:
            short short8;
            c7 = (char)(short8 = 188);
            break;
         case 65281:
            byte b25;
            c7 = (char)(b25 = 90);
            break;
         case 65282:
            byte b24;
            c7 = (char)(b24 = 127);
            break;
         case 65283:
            byte b23;
            c7 = (char)(b23 = 123);
            break;
         case 65284:
            byte b22;
            c7 = (char)(b22 = 91);
            break;
         case 65285:
            byte b21;
            c7 = (char)(b21 = 108);
            break;
         case 65286:
            byte b20;
            c7 = (char)(b20 = 80);
            break;
         case 65287:
            byte b19;
            c7 = (char)(b19 = 125);
            break;
         case 65288:
            byte b18;
            c7 = (char)(b18 = 77);
            break;
         case 65289:
            byte b17;
            c7 = (char)(b17 = 93);
            break;
         case 65290:
            byte b16;
            c7 = (char)(b16 = 92);
            break;
         case 65291:
            byte b15;
            c7 = (char)(b15 = 78);
            break;
         case 65292:
            byte b14;
            c7 = (char)(b14 = 107);
            break;
         case 65293:
            byte b13;
            c7 = (char)(b13 = 96);
            break;
         case 65294:
            byte b12;
            c7 = (char)(b12 = 75);
            break;
         case 65295:
            byte b11;
            c7 = (char)(b11 = 97);
            break;
         case 65296:
         case 65297:
         case 65298:
         case 65299:
         case 65300:
         case 65301:
         case 65302:
         case 65303:
         case 65304:
         case 65305:
            char c6;
            c7 = c6 = (char)(i - 65056);
            break;
         case 65306:
            byte b10;
            c7 = (char)(b10 = 122);
            break;
         case 65307:
            byte b9;
            c7 = (char)(b9 = 94);
            break;
         case 65308:
            byte b8;
            c7 = (char)(b8 = 76);
            break;
         case 65309:
            byte b7;
            c7 = (char)(b7 = 126);
            break;
         case 65310:
            byte b6;
            c7 = (char)(b6 = 110);
            break;
         case 65311:
            byte b5;
            c7 = (char)(b5 = 111);
            break;
         case 65312:
            byte b4;
            c7 = (char)(b4 = 124);
            break;
         case 65313:
         case 65314:
         case 65315:
         case 65316:
         case 65317:
         case 65318:
         case 65319:
         case 65320:
         case 65321:
            char c5;
            c7 = c5 = (char)(i - 65120);
            break;
         case 65322:
         case 65323:
         case 65324:
         case 65325:
         case 65326:
         case 65327:
         case 65328:
         case 65329:
         case 65330:
            char c4;
            c7 = c4 = (char)(i - 65113);
            break;
         case 65331:
         case 65332:
         case 65333:
         case 65334:
         case 65335:
         case 65336:
         case 65337:
         case 65338:
            char c3;
            c7 = c3 = (char)(i - 65105);
            break;
         case 65339:
            short short7;
            c7 = (char)(short7 = 186);
            break;
         case 65340:
            short short6;
            c7 = (char)(short6 = 224);
            break;
         case 65341:
            short short5;
            c7 = (char)(short5 = 187);
            break;
         case 65342:
            short short4;
            c7 = (char)(short4 = 176);
            break;
         case 65343:
            byte b3;
            c7 = (char)(b3 = 109);
            break;
         case 65344:
            byte b2;
            c7 = (char)(b2 = 121);
            break;
         case 65345:
         case 65346:
         case 65347:
         case 65348:
         case 65349:
         case 65350:
         case 65351:
         case 65352:
         case 65353:
            char c2;
            c7 = c2 = (char)(i - 65216);
            break;
         case 65354:
         case 65355:
         case 65356:
         case 65357:
         case 65358:
         case 65359:
         case 65360:
         case 65361:
         case 65362:
            char c1;
            c7 = c1 = (char)(i - 65209);
            break;
         case 65363:
         case 65364:
         case 65365:
         case 65366:
         case 65367:
         case 65368:
         case 65369:
         case 65370:
            char c0;
            c7 = c0 = (char)(i - 65201);
            break;
         case 65371:
            short short3;
            c7 = (char)(short3 = 192);
            break;
         case 65372:
            byte b1;
            c7 = (char)(b1 = 79);
            break;
         case 65373:
            short short2;
            c7 = (char)(short2 = 208);
            break;
         case 65374:
            short short1;
            c7 = (char)(short1 = 161);
            break;
         default:
            byte b0;
            c7 = (char)(b0 = 111);
      }

      return (byte)c7;
   }

   static {
      spr_u201D_.put(0, 0);
      spr_u201D_.put(1, 1);
      spr_u201D_.put(2, 2);
      spr_u201D_.put(3, 3);
      spr_u201D_.put(4, 156);
      spr_u201D_.put(5, 9);
      spr_u201D_.put(6, 134);
      spr_u201D_.put(7, 127);
      spr_u201D_.put(8, 151);
      spr_u201D_.put(9, 141);
      spr_u201D_.put(10, 142);
      spr_u201D_.put(11, 11);
      spr_u201D_.put(12, 12);
      spr_u201D_.put(13, 13);
      spr_u201D_.put(14, 14);
      spr_u201D_.put(15, 15);
      spr_u201D_.put(16, 16);
      spr_u201D_.put(17, 17);
      spr_u201D_.put(18, 18);
      spr_u201D_.put(19, 19);
      spr_u201D_.put(20, 157);
      spr_u201D_.put(21, 133);
      spr_u201D_.put(22, 8);
      spr_u201D_.put(23, 135);
      spr_u201D_.put(24, 24);
      spr_u201D_.put(25, 25);
      spr_u201D_.put(26, 146);
      spr_u201D_.put(27, 143);
      spr_u201D_.put(28, 28);
      spr_u201D_.put(29, 29);
      spr_u201D_.put(30, 30);
      spr_u201D_.put(31, 31);
      spr_u201D_.put(32, 128);
      spr_u201D_.put(33, 129);
      spr_u201D_.put(34, 130);
      spr_u201D_.put(35, 131);
      spr_u201D_.put(36, 132);
      spr_u201D_.put(37, 10);
      spr_u201D_.put(38, 23);
      spr_u201D_.put(39, 27);
      spr_u201D_.put(40, 136);
      spr_u201D_.put(41, 137);
      spr_u201D_.put(42, 138);
      spr_u201D_.put(43, 139);
      spr_u201D_.put(44, 140);
      spr_u201D_.put(45, 5);
      spr_u201D_.put(46, 6);
      spr_u201D_.put(47, 7);
      spr_u201D_.put(48, 144);
      spr_u201D_.put(49, 145);
      spr_u201D_.put(50, 22);
      spr_u201D_.put(51, 147);
      spr_u201D_.put(52, 148);
      spr_u201D_.put(53, 149);
      spr_u201D_.put(54, 150);
      spr_u201D_.put(55, 4);
      spr_u201D_.put(56, 152);
      spr_u201D_.put(57, 153);
      spr_u201D_.put(58, 154);
      spr_u201D_.put(59, 155);
      spr_u201D_.put(60, 20);
      spr_u201D_.put(61, 21);
      spr_u201D_.put(62, 158);
      spr_u201D_.put(63, 26);
      spr_u201D_.put(64, 32);
      spr_u201D_.put(65, 160);
      spr_u201D_.put(66, 226);
      spr_u201D_.put(67, 228);
      spr_u201D_.put(68, 224);
      spr_u201D_.put(69, 225);
      spr_u201D_.put(70, 227);
      spr_u201D_.put(71, 229);
      spr_u201D_.put(72, 231);
      spr_u201D_.put(73, 241);
      spr_u201D_.put(74, 162);
      spr_u201D_.put(75, 46);
      spr_u201D_.put(76, 60);
      spr_u201D_.put(77, 40);
      spr_u201D_.put(78, 43);
      spr_u201D_.put(79, 124);
      spr_u201D_.put(80, 38);
      spr_u201D_.put(81, 233);
      spr_u201D_.put(82, 234);
      spr_u201D_.put(83, 235);
      spr_u201D_.put(84, 232);
      spr_u201D_.put(85, 237);
      spr_u201D_.put(86, 238);
      spr_u201D_.put(87, 239);
      spr_u201D_.put(88, 236);
      spr_u201D_.put(89, 223);
      spr_u201D_.put(90, 33);
      spr_u201D_.put(91, 36);
      spr_u201D_.put(92, 42);
      spr_u201D_.put(93, 41);
      spr_u201D_.put(94, 59);
      spr_u201D_.put(95, 172);
      spr_u201D_.put(96, 45);
      spr_u201D_.put(97, 47);
      spr_u201D_.put(98, 194);
      spr_u201D_.put(99, 196);
      spr_u201D_.put(100, 192);
      spr_u201D_.put(101, 193);
      spr_u201D_.put(102, 195);
      spr_u201D_.put(103, 197);
      spr_u201D_.put(104, 199);
      spr_u201D_.put(105, 209);
      spr_u201D_.put(106, 166);
      spr_u201D_.put(107, 44);
      spr_u201D_.put(108, 37);
      spr_u201D_.put(109, 95);
      spr_u201D_.put(110, 62);
      spr_u201D_.put(111, 63);
      spr_u201D_.put(112, 248);
      spr_u201D_.put(113, 201);
      spr_u201D_.put(114, 202);
      spr_u201D_.put(115, 203);
      spr_u201D_.put(116, 200);
      spr_u201D_.put(117, 205);
      spr_u201D_.put(118, 206);
      spr_u201D_.put(119, 207);
      spr_u201D_.put(120, 204);
      spr_u201D_.put(121, 96);
      spr_u201D_.put(122, 58);
      spr_u201D_.put(123, 35);
      spr_u201D_.put(124, 64);
      spr_u201D_.put(125, 39);
      spr_u201D_.put(126, 61);
      spr_u201D_.put(127, 34);
      spr_u201D_.put(128, 216);
      spr_u201D_.put(129, 97);
      spr_u201D_.put(130, 98);
      spr_u201D_.put(131, 99);
      spr_u201D_.put(132, 100);
      spr_u201D_.put(133, 101);
      spr_u201D_.put(134, 102);
      spr_u201D_.put(135, 103);
      spr_u201D_.put(136, 104);
      spr_u201D_.put(137, 105);
      spr_u201D_.put(138, 171);
      spr_u201D_.put(139, 187);
      spr_u201D_.put(140, 240);
      spr_u201D_.put(141, 253);
      spr_u201D_.put(142, 254);
      spr_u201D_.put(143, 177);
      spr_u201D_.put(144, 176);
      spr_u201D_.put(145, 106);
      spr_u201D_.put(146, 107);
      spr_u201D_.put(147, 108);
      spr_u201D_.put(148, 109);
      spr_u201D_.put(149, 110);
      spr_u201D_.put(150, 111);
      spr_u201D_.put(151, 112);
      spr_u201D_.put(152, 113);
      spr_u201D_.put(153, 114);
      spr_u201D_.put(154, 170);
      spr_u201D_.put(155, 186);
      spr_u201D_.put(156, 230);
      spr_u201D_.put(157, 184);
      spr_u201D_.put(158, 198);
      spr_u201D_.put(159, 164);
      spr_u201D_.put(160, 181);
      spr_u201D_.put(161, 126);
      spr_u201D_.put(162, 115);
      spr_u201D_.put(163, 116);
      spr_u201D_.put(164, 117);
      spr_u201D_.put(165, 118);
      spr_u201D_.put(166, 119);
      spr_u201D_.put(167, 120);
      spr_u201D_.put(168, 121);
      spr_u201D_.put(169, 122);
      spr_u201D_.put(170, 161);
      spr_u201D_.put(171, 191);
      spr_u201D_.put(172, 208);
      spr_u201D_.put(173, 221);
      spr_u201D_.put(174, 222);
      spr_u201D_.put(175, 174);
      spr_u201D_.put(176, 94);
      spr_u201D_.put(177, 163);
      spr_u201D_.put(178, 165);
      spr_u201D_.put(179, 183);
      spr_u201D_.put(180, 169);
      spr_u201D_.put(181, 167);
      spr_u201D_.put(182, 182);
      spr_u201D_.put(183, 188);
      spr_u201D_.put(184, 189);
      spr_u201D_.put(185, 190);
      spr_u201D_.put(186, 91);
      spr_u201D_.put(187, 93);
      spr_u201D_.put(188, 175);
      spr_u201D_.put(189, 168);
      spr_u201D_.put(190, 180);
      spr_u201D_.put(191, 215);
      spr_u201D_.put(192, 123);
      spr_u201D_.put(193, 65);
      spr_u201D_.put(194, 66);
      spr_u201D_.put(195, 67);
      spr_u201D_.put(196, 68);
      spr_u201D_.put(197, 69);
      spr_u201D_.put(198, 70);
      spr_u201D_.put(199, 71);
      spr_u201D_.put(200, 72);
      spr_u201D_.put(201, 73);
      spr_u201D_.put(202, 173);
      spr_u201D_.put(203, 244);
      spr_u201D_.put(204, 246);
      spr_u201D_.put(205, 242);
      spr_u201D_.put(206, 243);
      spr_u201D_.put(207, 245);
      spr_u201D_.put(208, 125);
      spr_u201D_.put(209, 74);
      spr_u201D_.put(210, 75);
      spr_u201D_.put(211, 76);
      spr_u201D_.put(212, 77);
      spr_u201D_.put(213, 78);
      spr_u201D_.put(214, 79);
      spr_u201D_.put(215, 80);
      spr_u201D_.put(216, 81);
      spr_u201D_.put(217, 82);
      spr_u201D_.put(218, 185);
      spr_u201D_.put(219, 251);
      spr_u201D_.put(220, 252);
      spr_u201D_.put(221, 249);
      spr_u201D_.put(222, 250);
      spr_u201D_.put(223, 255);
      spr_u201D_.put(224, 92);
      spr_u201D_.put(225, 247);
      spr_u201D_.put(226, 83);
      spr_u201D_.put(227, 84);
      spr_u201D_.put(228, 85);
      spr_u201D_.put(229, 86);
      spr_u201D_.put(230, 87);
      spr_u201D_.put(231, 88);
      spr_u201D_.put(232, 89);
      spr_u201D_.put(233, 90);
      spr_u201D_.put(234, 178);
      spr_u201D_.put(235, 212);
      spr_u201D_.put(236, 214);
      spr_u201D_.put(237, 210);
      spr_u201D_.put(238, 211);
      spr_u201D_.put(239, 213);
      spr_u201D_.put(240, 48);
      spr_u201D_.put(241, 49);
      spr_u201D_.put(242, 50);
      spr_u201D_.put(243, 51);
      spr_u201D_.put(244, 52);
      spr_u201D_.put(245, 53);
      spr_u201D_.put(246, 54);
      spr_u201D_.put(247, 55);
      spr_u201D_.put(248, 56);
      spr_u201D_.put(249, 57);
      spr_u201D_.put(250, 179);
      spr_u201D_.put(251, 219);
      spr_u201D_.put(252, 220);
      spr_u201D_.put(253, 217);
      spr_u201D_.put(254, 218);
      spr_u201D_.put(255, 159);
      Iterator iterator = spr_u201D_.entrySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spr_u2031_.put((Integer)entry.getValue(), ((Integer)entry.getValue()).intValue() == 63 ? 111 : (Integer)entry.getKey());
      }
   }

   public sprqlda() {
      super(37);
   }
}
