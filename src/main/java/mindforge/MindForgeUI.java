package mindforge;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;
import java.util.List;

/** Small playable Java Swing prototype; no external UI dependency. */
public final class MindForgeUI extends JFrame {
    private static final Color BG = new Color(14, 20, 39);
    private static final Color PANEL = new Color(30, 39, 64);
    private static final Color ACCENT = new Color(153, 122, 250);
    private static final Color TEXT = new Color(239, 242, 255);
    private static final Color MUTED = new Color(169, 183, 209);
    private static final Color SUCCESS = new Color(80, 217, 172);
    private final ProfileStore store = new ProfileStore();
    private final JPanel root = new JPanel(new BorderLayout());
    private UserProfile profile;
    private Game activeGame;
    private List<Question> activeQuestions;
    private int questionIndex, correctAnswers, secondsRemaining;
    private Timer timer;

    public MindForgeUI() {
        super("MIND//FORGE — Level Up Your Mind");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(990, 700);
        setMinimumSize(new Dimension(720, 530));
        setLocationRelativeTo(null);
        root.setBackground(BG);
        setContentPane(root);
        showWelcome();
    }

    private static JLabel label(String text, int size, Color color) {
        JLabel component = new JLabel(text);
        component.setFont(new Font("SansSerif", Font.BOLD, size));
        component.setForeground(color);
        return component;
    }
    private static JPanel panel(LayoutManager layout) {
        JPanel component = new JPanel(layout);
        component.setBackground(BG);
        return component;
    }
    private static JPanel card(LayoutManager layout) {
        JPanel component = new JPanel(layout);
        component.setBackground(PANEL);
        component.setBorder(new EmptyBorder(18, 20, 18, 20));
        return component;
    }
    private static JButton button(String text) {
        JButton component = new JButton(text);
        component.setFont(new Font("SansSerif", Font.BOLD, 15));
        component.setForeground(Color.WHITE);
        component.setBackground(new Color(98, 71, 181));
        component.setFocusPainted(false);
        component.setOpaque(true);
        component.setBorder(new EmptyBorder(13, 20, 13, 20));
        component.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return component;
    }
    private static JTextArea paragraph(String text) {
        JTextArea area = new JTextArea(text);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setOpaque(false);
        area.setFont(new Font("SansSerif", Font.PLAIN, 17));
        area.setForeground(TEXT);
        area.setFocusable(false);
        return area;
    }
    private void display(JPanel screen) {
        if (timer != null) { timer.stop(); timer=null; }
        root.removeAll();
        root.add(screen, BorderLayout.CENTER);
        root.revalidate(); root.repaint();
    }
    private JPanel page(String heading, String subtitle) {
        JPanel page = panel(new BorderLayout(0, 22));
        page.setBorder(new EmptyBorder(34, 44, 30, 44));
        JPanel top = panel(new GridLayout(2, 1, 0, 8));
        top.add(label(heading, 32, TEXT));
        top.add(label(subtitle, 14, MUTED));
        page.add(top, BorderLayout.NORTH);
        return page;
    }
    private void showWelcome() {
        JPanel page = page("MIND//FORGE", "LEVEL UP YOUR MIND  ·  A daily skill-training prototype");
        JPanel center = card(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx=0;c.gridy=0;c.insets=new Insets(12, 12, 12, 12);c.fill=GridBagConstraints.HORIZONTAL;
        center.add(label("Create or open a local player profile", 22, TEXT), c);
        c.gridy++;
        center.add(label("Username: 3–20 letters, numbers or underscores", 13, MUTED), c);
        c.gridy++;
        JTextField username=new JTextField(22);
        username.setFont(new Font("SansSerif",Font.PLAIN,19));
        center.add(username,c);
        c.gridy++;
        JButton enter=button("ENTER THE ARENA");
        center.add(enter,c);
        Runnable action=()->{
            try {
                profile=store.loadOrCreate(username.getText().trim());
                showDashboard();
            } catch (IllegalArgumentException | IOException ex) {
                JOptionPane.showMessageDialog(this,ex.getMessage(),"Profile problem",JOptionPane.WARNING_MESSAGE);
            }
        };
        enter.addActionListener(e->action.run());
        username.addActionListener(e->action.run());
        page.add(center,BorderLayout.CENTER);
        page.add(label("Progress stays on this computer. Usernames are not password-protected accounts.",12,MUTED), BorderLayout.SOUTH);
        display(page);
    }
    private void showDashboard() {
        JPanel page = page("Welcome back, @"+profile.username(), "CHOOSE A MISSION  ·  Train for five questions, then review what you learned");
        JPanel center = panel(new BorderLayout(0,22));
        JPanel stats=panel(new GridLayout(1,3,14,14));
        stats.add(statCard("TOTAL XP",Integer.toString(profile.xp())));
        stats.add(statCard("LEVEL",Integer.toString(profile.xp()/500+1)));
        stats.add(statCard("DAY STREAK",Integer.toString(profile.streak())));
        center.add(stats,BorderLayout.NORTH);
        JPanel content=panel(new GridLayout(1,2,18,18));
        JPanel games=card(new GridLayout(5,1,0,13));
        games.add(label("CHOOSE YOUR GAME",19,TEXT));
        for (Game game : List.of(new LogicGame(),new AptitudeGame(),new PatternGame())) {
            JButton b=button(game.title()+"  ·  5 questions");
            b.addActionListener(e->startGame(game));
            games.add(b);
        }
        JButton switchUser=button("SWITCH PLAYER");
        switchUser.addActionListener(e->showWelcome());
        games.add(switchUser);
        content.add(games);
        JPanel skillCard=card(new GridLayout(7,1,0,10));
        skillCard.add(label("YOUR SKILL DASHBOARD",19,TEXT));
        for (Skill skill : Skill.values()) {
            skillCard.add(label(skill.label()+"  ·  "+profile.accuracy(skill)+"% ("+profile.attempts(skill)+" attempts)",13,MUTED));
            JProgressBar progress=new JProgressBar(0,100);
            progress.setValue(profile.accuracy(skill));
            progress.setStringPainted(true);
            progress.setForeground(ACCENT);
            progress.setBackground(BG);
            skillCard.add(progress);
        }
        content.add(skillCard);
        center.add(content,BorderLayout.CENTER);
        page.add(center,BorderLayout.CENTER);
        page.add(label("MIND//FORGE  ·  Offline Java Swing prototype  ·  XP reflects in-game results only",12,MUTED),BorderLayout.SOUTH);
        display(page);
    }
    private JPanel statCard(String title, String value) {
        JPanel card=card(new GridLayout(2,1,0,8));
        card.add(label(title,13,MUTED));
        card.add(label(value,29,ACCENT));
        return card;
    }
    private void startGame(Game game) {
        activeGame=game;
        activeQuestions=game.questions();
        questionIndex=0;
        correctAnswers=0;
        showQuestion();
    }
    private void showQuestion() {
        if (questionIndex >= activeQuestions.size()) { finishRound();return; }
        Question q=activeQuestions.get(questionIndex);
        JPanel page=page(activeGame.title(),"QUESTION "+(questionIndex+1)+" OF "+activeQuestions.size()+"  ·  "+activeGame.skill().label());
        JPanel center=card(new BorderLayout(0,22));
        JPanel head=panel(new BorderLayout());
        head.setBackground(PANEL);
        head.add(label("MISSION "+(questionIndex+1),15,ACCENT),BorderLayout.WEST);
        JLabel clock=label("TIME LEFT: 25s",16,SUCCESS);
        head.add(clock,BorderLayout.EAST);
        center.add(head,BorderLayout.NORTH);
        JPanel question=panel(new BorderLayout(0,22));
        question.setBackground(PANEL);
        question.add(paragraph(q.prompt()),BorderLayout.NORTH);
        JPanel options=panel(new GridLayout(2,2,14,14));
        options.setBackground(PANEL);
        JButton[] buttons=new JButton[4];
        for(int i=0;i<4;i++) {
            final int choice=i;
            buttons[i]=button((char)('A'+i)+". "+q.options().get(i));
            buttons[i].addActionListener(e->resolveAnswer(choice,buttons,center,clock,q));
            options.add(buttons[i]);
        }
        question.add(options,BorderLayout.CENTER);
        center.add(question,BorderLayout.CENTER);
        page.add(center,BorderLayout.CENTER);
        page.add(label("Hint: take your time to understand the pattern; explanations appear after each answer.",12,MUTED),BorderLayout.SOUTH);
        display(page);
        secondsRemaining=25;
        timer=new Timer(1000,e->{
            secondsRemaining--;
            clock.setText("TIME LEFT: "+secondsRemaining+"s");
            if(secondsRemaining<=0)resolveAnswer(-1,buttons,center,clock,q);
        });
        timer.start();
    }
    private void resolveAnswer(int chosen, JButton[] buttons, JPanel center, JLabel clock, Question q) {
        if(timer==null) return;
        timer.stop();timer=null;
        for(JButton b:buttons)b.setEnabled(false);
        boolean correct=q.isCorrect(chosen);
        if(correct) correctAnswers++;
        clock.setText(chosen<0?"TIME'S UP":correct?"CORRECT +100 XP":"NOT QUITE");
        clock.setForeground(correct?SUCCESS:new Color(255,178,130));
        JPanel bottom=panel(new BorderLayout(0,12));bottom.setBackground(PANEL);
        JTextArea explain=paragraph("EXPLANATION: "+q.explanation());
        bottom.add(explain,BorderLayout.CENTER);
        JButton next=button(questionIndex==activeQuestions.size()-1?"VIEW ROUND RESULTS":"NEXT QUESTION");
        next.addActionListener(e->{questionIndex++;showQuestion();});
        bottom.add(next,BorderLayout.SOUTH);
        center.add(bottom,BorderLayout.SOUTH);
        center.revalidate();center.repaint();
    }
    private void finishRound() {
        profile.recordRound(activeGame.skill(),correctAnswers,activeQuestions.size());
        String saveResult="Progress saved on this computer.";
        try { store.save(profile); }
        catch(IOException ex) { saveResult="Could not save progress: "+ex.getMessage(); }
        JPanel page=page("MISSION COMPLETE",activeGame.title()+"  ·  ROUND SUMMARY");
        JPanel center=card(new GridLayout(6,1,0,18));
        center.add(label("Great effort, @"+profile.username()+"!",24,TEXT));
        center.add(label("Correct answers: "+correctAnswers+" / "+activeQuestions.size(),20,TEXT));
        center.add(label("XP earned: +"+(correctAnswers*100),22,SUCCESS));
        center.add(label("Total XP: "+profile.xp(),19,ACCENT));
        center.add(label(saveResult,12,MUTED));
        JButton back=button("BACK TO DASHBOARD");
        back.addActionListener(e->showDashboard());
        center.add(back);
        page.add(center,BorderLayout.CENTER);
        display(page);
    }
}
