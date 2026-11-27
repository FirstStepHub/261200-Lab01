//Lab1.1 Part2
//public class Main {
//    public static void main(String[] args) {
//        Turtle bobby = new Turtle();
//        for(int i=0; i<6; i++) {
//            if(i%2==0)
//                bobby.penColor("lightblue");
//            else
//                bobby.penColor("blue");
//            bobby.forward(100);
//            bobby.left(60);
//        }
//        bobby.up();
//        bobby.home();
//    }
//}



//Lab1.1 Part2
//public class Main {
//    public static void main(String[] args) {
//        Turtle poppy = new Turtle();
//        poppy.speed(0);
//        poppy.penColor("darkblue");
//        poppy.width(2);
//        int totalOvals = 15;
//        double rotateAngle = 360.0 / totalOvals;
//        for (int i = 0; i < totalOvals; i++) {
//            for (int half = 0; half < 2; half++) {
//                for (int step = 0; step < 45; step++) {
//                    poppy.forward(4.2);
//                    poppy.left(2);
//                }
//                for (int step = 0; step < 45; step++) {
//                    poppy.forward(1.8);
//                    poppy.left(2);
//                }
//            }
//            poppy.left(rotateAngle);
//        }
//        poppy.home();
//    }
//}



//Lab1.2
public class Main {
    public static void main(String[] args) {
        Turtle pokemonBall = new Turtle();
        pokemonBall.speed(0); //ความเร็วการวาด ยิ่งน้อยยิ่งไว (0แหละดีแล้ว)

        //ถมพื้นหลังสีเทาเพื่อให้เห็นสีขาว
        String bgColor = "silver";
        Turtle.bgcolor(bgColor);
        pokemonBall.up();
        pokemonBall.setPosition(-500, 0);
        pokemonBall.penColor(bgColor);
        pokemonBall.width(1000);
        pokemonBall.down();
        pokemonBall.forward(1000);
        pokemonBall.up();

        //ขนาดของรูปหกเหลี่ยมและระยะห่างระหว่างจุดศูนย์กลาง
        double hexRadius = 4.2;
        double stepSize = 7.2;

        //ตำแหน่งศูนย์กลางทั้ง 3 ลูก (0 = PokeBall, 1 = GreatBall, 2 = UltraBall)
        double[] centerX = {-155, 155, 0};
        double[] centerY = {105, 105, -110};
        double scale = 0.85; //ย่อขนาด

        //วนลูปวาดเกล็ดหิมะทีละลูกตามประเภทของบอล
        for (int ballType = 0; ballType < 3; ballType++) {
            double cx = centerX[ballType];
            double cy = centerY[ballType];

            //กำหนดสีหลักฝาบนตามชนิดบอล
            String topColor = "red"; //PokeBall
            if (ballType == 1) {
                topColor = "royalblue"; //Great Ball
            } else if (ballType == 2) {
                topColor = "black";     //Ultra Ball
            }

            //เก็บข้อมูลเส้นตรงทั้งหมดที่จะนำรูปหกเหลี่ยมมาเรียงต่อกัน: {x1, y1, x2, y2, รหัสสี}
            //รหัสสี: 0 = ดำ, 1 = สีหลักฝาบน, 2 = ขาว, 3 = สีตกแต่งพิเศษ (แดง หรือ เหลืองทอง)
            java.util.ArrayList<double[]> segments = new java.util.ArrayList<>();

            //เก็บข้อมูลจุดหกเหลี่ยมเดี่ยวๆ (ปุ่มตรงกลาง และจุดยอดสีเหลืองของ Ultra Ball): {x, y, รหัสสี, ตัวคูณขนาด}
            java.util.ArrayList<double[]> singleHexes = new java.util.ArrayList<>();

            //แกนหลัก 6 แฉก และกิ่งย่อย 2 ชั้น
            for (int i = 0; i < 6; i++) {
                double angleDeg = i * 60.0;
                double rad = Math.toRadians(angleDeg);
                double colorCode = (i == 0 || i == 3) ? 0 : ((i == 1 || i == 2) ? 1 : 2);

                double rStart = 36 * scale; //จุดเริ่มจากขอบหกเหลี่ยมตรงกลาง
                double rEnd = 112 * scale;  //จุดปลายของแฉก
                double rMid = 67 * scale;   //จุดแบ่งครึ่งสีของGreatBall

                //แกนพื้นฐานของแต่ละแฉก
                if (ballType == 1 && (i == 1 || i == 2)) {
                    segments.add(new double[]{
                            cx + rStart * Math.cos(rad), cy + rStart * Math.sin(rad),
                            cx + rMid * Math.cos(rad),   cy + rMid * Math.sin(rad),
                            1
                    });
                } else {
                    segments.add(new double[]{
                            cx + rStart * Math.cos(rad), cy + rStart * Math.sin(rad),
                            cx + rEnd * Math.cos(rad),   cy + rEnd * Math.sin(rad),
                            colorCode
                    });
                }

                //กิ่งย่อยคู่ที่ 1
                double rBranch1 = 78 * scale;
                double bx1 = cx + rBranch1 * Math.cos(rad);
                double by1 = cy + rBranch1 * Math.sin(rad);
                double len1 = 24 * scale;
                for (int side = -1; side <= 1; side += 2) {
                    double bRad = Math.toRadians(angleDeg + side * 45);
                    double twigColor = colorCode;

                    //UltraBall: กิ่งย่อยชั้นในฝั่งด้านบนของแฉกเฉียงบนเป็นสีเหลือง
                    if (ballType == 2 && ((i == 1 && side == 1) || (i == 2 && side == -1))) {
                        twigColor = 3;
                    }

                    segments.add(new double[]{
                            bx1, by1,
                            bx1 + len1 * Math.cos(bRad), by1 + len1 * Math.sin(bRad),
                            twigColor
                    });
                }

                //กิ่งย่อยคู่ที่ 2
                double rBranch2 = 96 * scale;
                double bx2 = cx + rBranch2 * Math.cos(rad);
                double by2 = cy + rBranch2 * Math.sin(rad);
                double len2 = 15 * scale;
                for (int side = -1; side <= 1; side += 2) {
                    double bRad = Math.toRadians(angleDeg + side * 45);
                    segments.add(new double[]{
                            bx2, by2,
                            bx2 + len2 * Math.cos(bRad), by2 + len2 * Math.sin(bRad),
                            colorCode
                    });
                }

                //GreatBall: ทำแถบสีแดงครึ่งนอกทีหลัง เพื่อไม่ให้โคนกิ่งสีน้ำเงินมาทับจนสีแทรก
                if (ballType == 1 && (i == 1 || i == 2)) {
                    segments.add(new double[]{
                            cx + rMid * Math.cos(rad), cy + rMid * Math.sin(rad),
                            cx + rEnd * Math.cos(rad), cy + rEnd * Math.sin(rad),
                            3
                    });
                }
            }

            //กรอบสี่เหลี่ยมข้าวหลามตัด 6 ช่องระหว่างแฉก
            for (int i = 0; i < 6; i++) {
                double midDeg = 30.0 + (i * 60.0);
                double midRad = Math.toRadians(midDeg);
                double baseColorCode = (i < 3) ? 1 : 2;

                //พิกัดมุมทั้ง 4 ของสี่เหลี่ยมข้าวหลามตัด
                double p1x = cx + 45 * scale * Math.cos(midRad);
                double p1y = cy + 45 * scale * Math.sin(midRad);

                double leftRad = Math.toRadians(midDeg + 30);
                double rightRad = Math.toRadians(midDeg - 30);
                double sideLen = 34 * scale;

                double p2x = p1x + sideLen * Math.cos(leftRad);
                double p2y = p1y + sideLen * Math.sin(leftRad);

                double p4x = p1x + sideLen * Math.cos(rightRad);
                double p4y = p1y + sideLen * Math.sin(rightRad);

                double p3x = p2x + sideLen * Math.cos(rightRad);
                double p3y = p2y + sideLen * Math.sin(rightRad);

                double edge12Color = baseColorCode;
                double edge41Color = baseColorCode;

                //Ultra Ball: ขอบด้านในของสี่เหลี่ยมข้าวหลามตัดซ้ายและขวาเป็นสีเหลืองทอง
                if (ballType == 2 && i == 0) {
                    edge12Color = 3;
                } else if (ballType == 2 && i == 2) {
                    edge41Color = 3;
                }

                segments.add(new double[]{p1x, p1y, p2x, p2y, edge12Color});
                segments.add(new double[]{p2x, p2y, p3x, p3y, baseColorCode});
                segments.add(new double[]{p3x, p3y, p4x, p4y, baseColorCode});
                segments.add(new double[]{p4x, p4y, p1x, p1y, edge41Color});

                //Ultra Ball: จุดยอดบนสุดของสี่เหลี่ยมข้าวหลามตัดตรงกลางเป็นสีเหลืองทอง
                if (ballType == 2 && i == 1) {
                    singleHexes.add(new double[]{p3x, p3y + 2 * scale, 3, 1.35});
                }
            }

            //กรอบหกเหลี่ยมสีดำตรงกลาง และขีดยื่นเข้าด้านใน 6 มุม
            double hexFrameR = 36 * scale;
            for (int i = 0; i < 6; i++) {
                double rad1 = Math.toRadians(i * 60.0);
                double rad2 = Math.toRadians((i + 1) * 60.0);
                double vx1 = cx + hexFrameR * Math.cos(rad1);
                double vy1 = cy + hexFrameR * Math.sin(rad1);
                double vx2 = cx + hexFrameR * Math.cos(rad2);
                double vy2 = cy + hexFrameR * Math.sin(rad2);

                segments.add(new double[]{vx1, vy1, vx2, vy2, 0});
                segments.add(new double[]{
                        cx + 18 * scale * Math.cos(rad1), cy + 18 * scale * Math.sin(rad1),
                        vx1, vy1, 0
                });
            }

            //รูปหกเหลี่ยมเล็กๆ มาเรียงต่อกันตามแนวเส้นทั้งหมด
            for (int k = 0; k < segments.size(); k++) {
                double[] seg = segments.get(k);
                double x1 = seg[0];
                double y1 = seg[1];
                double x2 = seg[2];
                double y2 = seg[3];
                int cCode = (int) seg[4];

                String color = "black";
                if (cCode == 1) color = topColor;
                else if (cCode == 2) color = "white";
                else if (cCode == 3) color = (ballType == 1) ? "red" : "gold";

                double dist = Math.hypot(x2 - x1, y2 - y1);
                int steps = Math.max(1, (int) Math.round(dist / (stepSize * scale)));

                for (int s = 0; s <= steps; s++) {
                    double t = (double) s / steps;
                    double hx = x1 + (x2 - x1) * t;
                    double hy = y1 + (y2 - y1) * t;

                    //วาดรูปหกเหลี่ยมแบบลงสีทึบ (วาดซ้อนจากขอบนอกเข้าหาจุดศูนย์กลาง)
                    pokemonBall.penColor(color);
                    pokemonBall.width(1.6);
                    for (double r = hexRadius * scale; r >= 1.0; r -= 1.4) {
                        pokemonBall.up();
                        pokemonBall.setPosition(hx, hy + r);
                        pokemonBall.setDirection(-30);
                        pokemonBall.down();
                        for (int side = 0; side < 6; side++) {
                            pokemonBall.forward(r);
                            pokemonBall.right(60);
                        }
                    }
                }
            }

            //วาดปุ่มวงแหวนสีขาวตรงกลาง (6 หกเหลี่ยม)
            for (int i = 0; i < 6; i++) {
                double rad = Math.toRadians(i * 60.0 + 30.0);
                double hx = cx + 8.5 * scale * Math.cos(rad);
                double hy = cy + 8.5 * scale * Math.sin(rad);
                singleHexes.add(new double[]{hx, hy, 2, 1.0});
            }
            //จุดหกเหลี่ยมเดี่ยวทั้งหมด (ปุ่มตรงกลาง และจุดยอดของ UltraBall)
            for (int k = 0; k < singleHexes.size(); k++) {
                double[] dot = singleHexes.get(k);
                double hx = dot[0];
                double hy = dot[1];
                int cCode = (int) dot[2];
                double sizeMult = dot[3];
                String color = "black";
                if (cCode == 1) color = topColor;
                else if (cCode == 2) color = "white";
                else if (cCode == 3) color = (ballType == 1) ? "red" : "gold";
                pokemonBall.penColor(color);
                pokemonBall.width(1.6);
                for (double r = (hexRadius * sizeMult) * scale; r >= 1.0; r -= 1.4) {
                    pokemonBall.up();
                    pokemonBall.setPosition(hx, hy + r);
                    pokemonBall.setDirection(-30);
                    pokemonBall.down();
                    for (int side = 0; side < 6; side++) {
                        pokemonBall.forward(r);
                        pokemonBall.right(60);
                    }
                }
            }
        }
        pokemonBall.up();
        pokemonBall.hide();
    }
}



