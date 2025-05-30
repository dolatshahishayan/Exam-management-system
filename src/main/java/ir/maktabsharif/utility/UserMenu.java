package ir.maktabsharif.utility;

import ir.maktabsharif.dto.*;
import ir.maktabsharif.model.Student;
import ir.maktabsharif.model.User;
import ir.maktabsharif.model.enums.Role;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class UserMenu {
    private final Scanner scanner = new Scanner(System.in);

    public void login() {
        System.out.println("Please enter your username: ");
        String username = scanner.next();
        System.out.println("Please enter your password: ");
        String password = scanner.next();
        User user = ApplicationContext.getUserService().login(username, password);
        Session.setCurrentUser(user);
        System.out.println("You logged in!");
        mainMenu();
    }

    private void mainMenu() {
        while (true) {
            printMainMenu();
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    if (Session.getCurrentUser() != null) {
                        if (Session.getCurrentUser().getRole() == Role.ADMIN) {
                            approveUser();
                            break;
                        } else
                            System.out.println("Access denied");
                        break;
                    } else
                        System.out.println("You have not logged in");
                    break;
                case 2:
                    if (Session.getCurrentUser() != null) {
                        if (Session.getCurrentUser().getRole() == Role.ADMIN) {
                            editUser();
                            break;
                        } else
                            System.out.println("Access denied");
                        break;
                    } else
                        System.out.println("You have not logged in");
                    break;
                case 3:
                    if (Session.getCurrentUser() != null) {
                        if (Session.getCurrentUser().getRole() == Role.ADMIN) {
                            findUser();
                            break;
                        } else
                            System.out.println("Access denied");
                        break;
                    } else
                        System.out.println("You have not logged in");
                    break;
                case 4:
                    if (Session.getCurrentUser() != null) {
                        if (Session.getCurrentUser().getRole() == Role.ADMIN) {
                            createCourse();
                            break;
                        } else
                            System.out.println("Access denied");
                        break;
                    } else
                        System.out.println("You have not logged in");
                    break;
                case 5:
                    if (Session.getCurrentUser() != null) {
                        if (Session.getCurrentUser().getRole() == Role.ADMIN) {
                            assignTeacherToCourse();
                            break;
                        } else
                            System.out.println("Access denied");
                        break;
                    } else
                        System.out.println("You have not logged in");
                    break;
                case 6:
                    if (Session.getCurrentUser() != null) {
                        if (Session.getCurrentUser().getRole() == Role.ADMIN) {
                            assignStudentToCourse();
                            break;
                        } else
                            System.out.println("Access denied");
                        break;
                    } else
                        System.out.println("You have not logged in");
                    break;
                case 7:
                    if (Session.getCurrentUser() != null) {
                        if (Session.getCurrentUser().getRole() == Role.ADMIN) {
                            removeTeacherFromCourse();
                            break;
                        } else
                            System.out.println("Access denied");
                        break;
                    } else
                        System.out.println("You have not logged in");
                    break;
                    case 8:
                        if (Session.getCurrentUser() != null) {
                            if (Session.getCurrentUser().getRole() == Role.ADMIN) {
                                removeStudentFromCourse();
                                break;
                            } else
                                System.out.println("Access denied");
                            break;
                        } else
                            System.out.println("You have not logged in");
                        break;
                        case 9:
                            if (Session.getCurrentUser() != null) {
                                if (Session.getCurrentUser().getRole() == Role.TEACHER) {
                                    createExam();
                                    break;
                                } else
                                    System.out.println("Access denied");
                                break;
                            } else
                                System.out.println("You have not logged in");
                            break;
            }
            }
        }

    private void createExam() {

    }

    private void removeStudentFromCourse() {
        System.out.println("Please enter the student ID: ");
        int studentID = scanner.nextInt();
        System.out.println("Please enter the course ID: ");
        int courseID = scanner.nextInt();
        ApplicationContext.getCourseService().removeStudentFromCourse(courseID,studentID);
        System.out.println("Student has been removed from course!");
    }


    private void removeTeacherFromCourse() {
        System.out.println("Please enter course ID: ");
        int courseID = scanner.nextInt();
        ApplicationContext.getCourseService().removeTeacherFromCourse(courseID);
        System.out.println("Teacher removed from course");
    }

    private void assignStudentToCourse() {
        System.out.println("Please enter course id: ");
        int courseId = scanner.nextInt();
        System.out.println("Please enter student id: ");
        int studentId = scanner.nextInt();
        ApplicationContext.getCourseService().enrollStudentInCourse(courseId,studentId);
        System.out.println("You have enrolled student with id: " + studentId);
    }

    private void assignTeacherToCourse() {
        System.out.println("Please enter course ID: ");
        int courseID = scanner.nextInt();
        System.out.println("Please enter teacher ID: ");
        int teacherID = scanner.nextInt();
        ApplicationContext.getCourseService().assignTeacherToCourse(courseID, teacherID);
        System.out.println("Teacher assigned!");
    }

    private void createCourse() {
        System.out.println("Please enter course title: ");
        String courseTitle = scanner.next();
        System.out.println("Please enter course description: ");
        String courseDescription = scanner.next();
        System.out.println("Please enter course start date: ");
        LocalDateTime startDate = getLocalDateTime();
        System.out.println("Please enter course end date: ");
        LocalDateTime endDate = getLocalDateTime();
        CourseFindDTO course = ApplicationContext.getCourseService().createCourse(new CourseSaveDTO(courseTitle, courseDescription, startDate, endDate));
        if (course != null) {
            System.out.println("Course created");
            return;
        }
        System.out.println("Course not created");
    }

    private LocalDateTime getLocalDateTime() {
        System.out.println("Enter year: ");
        int year = scanner.nextInt();
        System.out.println("Enter month: ");
        int month = scanner.nextInt();
        System.out.println("Enter day: ");
        int day = scanner.nextInt();
        return LocalDateTime.of(year, month, day, 0, 0);
    }

    private void findUser() {
        System.out.println("Please enter user's firstName: ");
        String firstName = scanner.next();
        System.out.println("Please enter user's lastName: ");
        String lastName = scanner.next();
        System.out.println("Please choose user's role: ");
        System.out.println("1.Admin");
        System.out.println("2.Teacher");
        System.out.println("3.Student");
        int choice = scanner.nextInt();
        Role role;
        role = switch (choice) {
            case 1 -> Role.ADMIN;
            case 2 -> Role.TEACHER;
            case 3 -> Role.STUDENT;
            default -> null;
        };
        if (role == null) {
            System.out.println("Invalid choice");
            return;
        }
        List<UserFindDTO> userFindDTOs = ApplicationContext.getUserService().findUserByNameAndRole(firstName, lastName, role.name());
        if (userFindDTOs.isEmpty()) {
            System.out.println("No user found");
            return;
        }
        for (UserFindDTO userFindDTO : userFindDTOs) {
            System.out.println(userFindDTO);
        }
    }


    private void editUser() {
        System.out.println("Please enter an id: ");
        int id = scanner.nextInt();
        UserFindDTO userFindDTO = ApplicationContext.getUserService().findById(id);
        if (userFindDTO == null) {
            System.out.println("User not found");
            return;
        }
        System.out.println("User's information: ");
        System.out.println(userFindDTO);
        System.out.println("Do you want to change user's role? (y/n)");
        String answer = scanner.next();
        Role role;
        if (answer.equals("y")) {
            System.out.println("Please choose your role: ");
            System.out.println("1.Admin");
            System.out.println("2.Teacher");
            System.out.println("3.Student");
            int choice1 = scanner.nextInt();
            role = switch (choice1) {
                case 1 -> Role.ADMIN;
                case 2 -> Role.TEACHER;
                case 3 -> Role.STUDENT;
                default -> null;
            };
            if (role == null) {
                System.out.println("Wrong choice");
                return;
            }
            UserFindDTO update = ApplicationContext.getUserService().update(new UserUpdateDTO(userFindDTO.getId(), userFindDTO.getFirstName(), userFindDTO.getLastName(), userFindDTO.getUsername(), userFindDTO.getPassword(), role, userFindDTO.getStatus()));
            if (update == null) {
                System.out.println("User has not been updated");
                return;
            }
            System.out.println("User has been updated");
        }
    }

    private void approveUser() {
        List<UserFindDTO> userFindDTOS = ApplicationContext.getUserService().getPendingUsers();
        if (userFindDTOS.isEmpty()) {
            System.out.println("No user found");
            return;
        }
        System.out.println("List of pending users: ");
        for (UserFindDTO userFindDTO : userFindDTOS) {
            System.out.println(userFindDTO);
        }
        System.out.println("Please select an Id: ");
        int id = scanner.nextInt();
        ApplicationContext.getUserService().approveUser(id);
        System.out.println("User approved!");
    }

    private void printMainMenu() {
        System.out.println("Welcome to the main menu!");
        System.out.println("Please select one of the following options:");
        System.out.println("1.Approve user by Admin");
        System.out.println("2.Edit user by Admin");
        System.out.println("3.Search and filter user by name and role");
        System.out.println("4.Create new course");
        System.out.println("5.Assign teacher to course");
        System.out.println("6.Assign student to course");
        System.out.println("7.Remove teacher from course");
        System.out.println("8.Remove student from course");
        System.out.println("9.Create an exam");
        System.out.println("10.Assign question to exam");
        System.out.println("11.View question bank by teacher");
        System.out.println("12.Set default score for a question");
        System.out.println("13.View student's exams");
        System.out.println("14.Set score for an exam");
        System.out.println("15.Log out");
    }

    public void register() {
        System.out.println("Please enter your first name: ");
        String firstName = scanner.next();
        System.out.println("Please enter your last name: ");
        String lastName = scanner.next();
        System.out.println("Please enter your username: ");
        String username = scanner.next();
        System.out.println("Please enter your password: ");
        String password = scanner.next();
        System.out.println("Please choose your role: ");
        System.out.println("1.Student");
        System.out.println("2.Teacher");
        int choice = scanner.nextInt();
        Role role = switch (choice) {
            case 1 -> Role.STUDENT;
            case 2 -> Role.TEACHER;
            default -> null;
        };
        if (role == Role.STUDENT) {
            StudentSaveDTO student = new StudentSaveDTO(firstName, lastName, username, password, role,null);
            ApplicationContext.getStudentService().save(student);
            System.out.println("Student registered!");
            return;
        }
        if (role == Role.TEACHER) {
            TeacherSaveDTO teacher = new TeacherSaveDTO(firstName, lastName, username, password, role,null);
            ApplicationContext.getTeacherService().save(teacher);
            System.out.println("Teacher registered!");
        }
        mainMenu();
    }
}

