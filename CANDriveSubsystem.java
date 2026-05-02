

package frc.robot.subsystems;
//Bu satır dosyanın hangi pakette olduğunu söyler.

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
//Bunlar dış kütüphaneleri içeri alır. Drivetrain’i çalıştırmak için gerekli motor kontrolcüleri ve ayar sınıflarıdır

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
//Bu sınıfın bir Subsystem olduğunu belirtmek için gerekir.
import static frc.robot.Constants.DriveConstants.*;
//Buradaki sabitleri Constants sınıfından alır. Örneğin motor ID’leri ve akım limiti gibi değerler burada gelir.


public class CANDriveSubsystem extends SubsystemBase {

    //Bu satır yeni bir subsystem oluşturur.
    private final SparkMax leftLeader;
    private final SparkMax leftFollower;
    private final SparkMax rightLeader;
    private final SparkMax rightFollower;

    private final DifferentialDrive drive; //Bu, WPILib’in sağ/sol tarafı sürmek için kullandığı yardımcı sınıftır.

    public CANDriveSubsystem() { //Sınıf oluşturulunca çalışacak kurucu başlar.
    
        leftLeader = new SparkMax(LEFT_LEADER_ID, MotorType.kBrushed);
        leftFollower = new SparkMax(LEFT_FOLLOWER_ID, MotorType.kBrushed);
        rightLeader = new SparkMax(RIGHT_LEADER_ID, MotorType.kBrushed);
        rightFollower = new SparkMax(RIGHT_FOLLOWER_ID, MotorType.kBrushed);
        //Motor kontrolcüleri oluşturur ve CAN ID’lerini bağlar.

  
        drive = new DifferentialDrive(leftLeader, rightLeader); //Bu satır sürüş yardımcı yapısını kurar. Sol ve sağ lider motorları bir sürüş sistemi olarak bağlar.

   
        leftLeader.setCANTimeout(250);
        rightLeader.setCANTimeout(250);
        leftFollower.setCANTimeout(250);
        rightFollower.setCANTimeout(250);
        //CAN üzerinden ayar gönderirken bekleme süresi belirler.


        
        SparkMaxConfig config = new SparkMaxConfig(); //Bir ayar nesnesi oluşturur.
        //Bunlar motor davranış ayarlarıdır.
        config.voltageCompensation(12); //pil voltajı değişince motor tepkisi çok değişmesin diye
        config.smartCurrentLimit(DRIVE_MOTOR_CURRENT_LIMIT); //akım sınırı koymak için
        config.idleMode(IdleMode.kBrake); //motor bırakılınca robotun daha çok fren etkisi göstermesi için

  
        config.follow(leftLeader);
        leftFollower.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        config.follow(rightLeader);
        rightFollower.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        //Follower motorları leader motorlara bağlanır.
    

   
        config.disableFollowerMode();
        rightLeader.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        //Follower modunu kapatıp sağ lider motora ayar uygular.
  
        config.inverted(true);
        leftLeader.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        //Sol tarafı ters çevirir. Çünkü bazı drivetrainlerde sağ ve sol tarafın fiziksel yönü farklı olduğu için aynı komutta ikisi de ileri gitmelidir.
    }

  
    public void driveArcade(double xSpeed, double zRotation) {
        drive.arcadeDrive(xSpeed, zRotation);
        //Joystick gibi bir yerden gelen ileri-geri ve dönme değerlerini sürüşe çevirir.
    }

}
