package utils;

import model.*;
import java.util.*;
import java.util.concurrent.*;

/**
 * A storage class for managing and accessing channels and programs.
 */
public class InfoSaver {
    private final List<Channel> channels = new CopyOnWriteArrayList<>();
    private final Map<Integer, Channel> loadedChannels = new ConcurrentHashMap<>();
    private final Map<Integer, Program> loadedPrograms = new ConcurrentHashMap<>();


    public InfoSaver() {

    }
    /**
     * Adds a new channel to the list of channels.
     *
     * @param channel the channel to be added.
     */
    public void addChannel(Channel channel) {
        channels.add(channel);
    }

    /**
     * A method to return all the channels in the channels list.
     * @return a list of channels
     */
    public List<Channel> getChannels() {
        return new ArrayList<>(channels);
    }

    /**
     * Saves a channel object to a hashmap to get faster loading times. Differs from add channel as this is the final
     * channel object with schedules.
     * @param channel object to save.
     */
    public void saveChannel(Channel channel) {
        loadedChannels.put(channel.getID(), channel);
    }

    /**
     * Clears the loadedChannels Hashmap.
     */
    public void clearChannels() {
        loadedChannels.clear();
    }

    /**
     * A method to return a specific loaded channel.
     *
     * @param id Key for the loaded channel (Channel ID)
     * @return the loaded channel.
     */
    public Channel getLoadedChannel(int id) {
        return loadedChannels.get(id);
    }

    /**
     * Checkcs if a channel has been loaded.
     *
     * @param id the key for the loaded channel (Channel ID)
     * @return true if the channel has already been loaded.
     */
    public boolean isChannelLoaded(int id) {
        return loadedChannels.containsKey(id);
    }

    /**
     * Saves a program object to a hashmap to get faster loading times.
     * @param program
     */
    public void saveProgram(Program program) {
        loadedPrograms.put(program.getId(), program);
    }

    /**
     * Clears the loadedPrograms hashmap.
     */
    public void clearPrograms() {
        loadedPrograms.clear();
    }

    /**
     * A method to return a specific loaded program.
     * @param id Key for loaded program (Program ID)
     * @return the loaded program.
     */
    public Program getLoadedProgram(int id) {
        return loadedPrograms.get(id);
    }

    /**
     * Checks if a program has been loaded
     *
     * @param id the key for the loaded program (Program ID)
     * @return true if the program has already been loaded.
     */
    public boolean isProgramLoaded(int id) {
        return loadedPrograms.containsKey(id);
    }

}
