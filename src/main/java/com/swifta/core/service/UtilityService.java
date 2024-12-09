package com.swifta.core.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;
import com.swifta.core.enums.UserType;
import com.swifta.core.errors.BadRequestException;
import com.swifta.core.models.AuthUser;
import com.swifta.core.repository.AuthUserRepository;
import com.swifta.core.responses.PaginatedResponse;
import com.swifta.core.security.AppAuthenticationToken;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.SecureRandom;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.time.*;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import static java.util.Objects.isNull;

@Slf4j
@Component
@RequiredArgsConstructor
public class UtilityService {

    private final AuthUserRepository authUserRepository;

    public static Timestamp getCurrentTimeStamp() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Africa/Lagos"));
        return new Timestamp(calendar.getTimeInMillis());
    }

    public static String convertToJson(Object o) {
        if (isNull(o)) {
            return null;
        }
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.writeValueAsString(o);
        } catch (JsonProcessingException e) {
            log.error("convertToJson", e);
            return null;
        }
    }

    public static <T> T convertToObject(String value, Class<T> o) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.readValue(value, o);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }


    public static String convertMobileToInternationalFormat(String phoneNumber) {

        if (phoneNumber.startsWith("+234")) {
            if (!isValidMobileNo(phoneNumber)) {
                throw new BadRequestException("Mobile No. not valid");
            }
            return phoneNumber;
        }

        if (!phoneNumber.startsWith("0"))
            throw new BadRequestException("Mobile No. not valid format");


        return convertMobileToInternationalFormat(phoneNumber.replaceFirst("0", "+234"));
    }

    public static String generateOtp(int length) {
        Random random = new Random();
        String pattern = "0123456789";

        StringBuilder sb = new StringBuilder();

        return random.ints(0, pattern.length()).mapToObj(pattern::charAt).limit(length)
                .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append).toString();
    }

    public static String generateRandomChars(int length) {
        Random random = new Random();
        String pattern = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

        StringBuilder sb = new StringBuilder();

        return random.ints(0, pattern.length()).mapToObj(pattern::charAt).limit(length)
                .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append).toString();
    }

    public static String getTransactionSuffix() {

        LocalDateTime date = LocalDateTime.now(ZoneId.of("Africa/Lagos"));
        int year = date.getYear();
        int month = date.getMonthValue();
        int dayOfMonth = date.getDayOfMonth();
        int hour = date.getHour();
        int minute = date.getMinute();
        int second = date.getSecond();

        return String.format("%s%s%s%s", year, month, dayOfMonth, hour);

    }

    public static BigDecimal getCBNTransferFees(BigDecimal amount) {
        BigDecimal fee;
        if (amount.intValue() < 5000) {
            fee = new BigDecimal("10");
        } else if (amount.intValue() <= 50000) {
            fee = new BigDecimal("26");
        } else {
            fee = new BigDecimal("50");
        }
        return fee;
    }

    public static Timestamp getNext24Hours() {

        LocalDateTime today = LocalDateTime.now();

        today = today.plusHours(24);

        return Timestamp.valueOf(today);
    }

    public static Timestamp getWeekStart() {

        LocalDate today = LocalDate.now();

        LocalDate weekStart = null;
        while (today.getDayOfWeek() != DayOfWeek.MONDAY) {
            today = today.minusDays(1);
        }
        weekStart = today;

        return Timestamp.valueOf(weekStart.atStartOfDay());
    }

    public static Timestamp getWeekEnd() {

        LocalDate today = LocalDate.now();

        LocalDate weekEnd = null;
        while (today.getDayOfWeek() != DayOfWeek.SUNDAY) {
            today = today.plusDays(1);
        }
        weekEnd = today;

        return Timestamp.valueOf(weekEnd.atTime(23, 59, 59));
    }

    public static Timestamp getLastWeekStart() {

        LocalDate today = LocalDate.now().minusWeeks(1);

        LocalDate weekStart = null;
        while (today.getDayOfWeek() != DayOfWeek.MONDAY) {
            today = today.minusDays(1);
        }
        weekStart = today;

        return Timestamp.valueOf(weekStart.atStartOfDay());
    }

    public static Timestamp getLastWeekEnd() {

        LocalDate today = LocalDate.now().minusWeeks(1);

        LocalDate weekEnd = null;
        while (today.getDayOfWeek() != DayOfWeek.SUNDAY) {
            today = today.plusDays(1);
        }

        weekEnd = today;

        return Timestamp.valueOf(weekEnd.atTime(23, 59, 59));
    }

    public static Timestamp getTodayStart() {

        LocalDate today = LocalDate.now();

        return Timestamp.valueOf(today.atStartOfDay());
    }

    public static Timestamp getTodayEnd() {

        LocalDate today = LocalDate.now();

        return Timestamp.valueOf(today.atTime(23, 59, 59));
    }

    public static Timestamp getMonthStart() {

        LocalDate today = LocalDate.now();

        today = today.withDayOfMonth(1);

        return Timestamp.valueOf(today.atStartOfDay());
    }

    public static Timestamp getMonthEnd() {

        LocalDate today = LocalDate.now();

        int lengthOfMonth = today.lengthOfMonth();
        today = today.withDayOfMonth(lengthOfMonth);

        return Timestamp.valueOf(today.atTime(23, 59, 59));
    }

    public static Timestamp getNextMonthStart() {

        LocalDate today = LocalDate.now().plusMonths(1);

        today = today.withDayOfMonth(1);

        return Timestamp.valueOf(today.atStartOfDay());
    }

    public static Timestamp getNextMonthEnd() {

        LocalDate today = LocalDate.now().plusMonths(1);

        int lengthOfMonth = today.lengthOfMonth();
        today = today.withDayOfMonth(lengthOfMonth);

        return Timestamp.valueOf(today.atTime(23, 59, 59));
    }

    public static Timestamp getStartDateTimestamp(long startTimestamp) {

        LocalDate startDate = Instant.ofEpochMilli(startTimestamp)
                .atZone(ZoneId.of("Africa/Lagos")).toLocalDate();

        startDate.atTime(0, 0, 1);

        return Timestamp.valueOf(startDate.atStartOfDay());
    }

    public static Timestamp getEndDateTimestamp(long endTimestamp) {

        LocalDate endDate = Instant.ofEpochMilli(endTimestamp)
                .atZone(ZoneId.of("Africa/Lagos")).toLocalDate();

        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
        return Timestamp.valueOf(endDateTime);
    }

    public static Timestamp addMonthToDate(int months) {

        LocalDateTime now = LocalDateTime.now(ZoneId.of("Africa/Lagos")).plusMonths(months);

        return Timestamp.valueOf(now);
    }

    public static Timestamp addMonthToDate(Timestamp timestamp, int months) {

        LocalDateTime now = timestamp.toLocalDateTime().plusMonths(months);

        return Timestamp.valueOf(now);
    }

    public static Timestamp getLastMonthStart() {

        LocalDate today = LocalDate.now().minusMonths(1);

        today = today.withDayOfMonth(1);

        return Timestamp.valueOf(today.atStartOfDay());
    }

    public static Timestamp getLastMonthEnd() {

        LocalDate today = LocalDate.now().minusMonths(1);

        int lengthOfMonth = today.lengthOfMonth();
        today = today.withDayOfMonth(lengthOfMonth);

        return Timestamp.valueOf(today.atTime(23, 59, 59));
    }

    public static Timestamp getDateStart(Timestamp timestamp) {

        LocalDate localDate = timestamp.toLocalDateTime().toLocalDate();

        return Timestamp.valueOf(localDate.atStartOfDay());
    }

    public static Timestamp getTimestamp(long startTimestamp) {

        LocalDateTime startDate = Instant.ofEpochMilli(startTimestamp)
                .atZone(ZoneId.of("Africa/Lagos")).toLocalDateTime();

        return Timestamp.valueOf(startDate);
    }

    public static String formatMobileToE164(String mobile) {

        PhoneNumberUtil phoneUtil = PhoneNumberUtil.getInstance();
        String formattedMobile = null;
        try {
            Phonenumber.PhoneNumber nigerianNumberProto = phoneUtil.parse(mobile, "NG");
            formattedMobile = phoneUtil.format(nigerianNumberProto, PhoneNumberUtil.PhoneNumberFormat.E164);
        } catch (NumberParseException e) {
            log.info("Number formatting error code => {}", e.getLocalizedMessage());
//            System.err.println("NumberParseException was thrown: " + e.toString());
        }
        return formattedMobile;
    }

    public static boolean isValidMobileNo(String mobile) {
        PhoneNumberUtil phoneUtil = PhoneNumberUtil.getInstance();
        boolean isvalidNumber = false;
        try {
            Phonenumber.PhoneNumber nigerianNumberProto = phoneUtil.parse(mobile, "NG");
            isvalidNumber = phoneUtil.isValidNumberForRegion(nigerianNumberProto, "NG");
        } catch (NumberParseException e) {
            log.info("Mobile Number exception => {}", e.getLocalizedMessage());
//            System.err.println("NumberParseException was thrown: " + e.toString());
        }
        return isvalidNumber;
    }

    public static String convertToTitleCaseIteratingChars(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        StringBuilder converted = new StringBuilder();

        boolean convertNext = true;
        for (char ch : text.toCharArray()) {
            if (Character.isSpaceChar(ch)) {
                convertNext = true;
            } else if (convertNext) {
                ch = Character.toTitleCase(ch);
                convertNext = false;
            } else {
                ch = Character.toLowerCase(ch);
            }
            converted.append(ch);
        }

        return converted.toString();
    }

    public static boolean validImageFile(MultipartFile file) {

        String[] filePaths = file.getOriginalFilename().split("\\.");
        String fileExtension = filePaths[filePaths.length - 1];

        String[] validExtensions = new String[]{"JPG", "JPEG", "PNG", "GIF"};
        List<String> imageExtensions = Arrays.asList(validExtensions);

        return imageExtensions.contains(fileExtension.toUpperCase());
    }

    public static boolean validAudioFile(MultipartFile file) {

        String[] filePaths = file.getOriginalFilename().split("\\.");
        String fileExtension = filePaths[filePaths.length - 1];

        String[] validExtensions = new String[]{"MP3", "MPEG", "AAC", "WMA"};
        List<String> audioExtensions = Arrays.asList(validExtensions);

        return audioExtensions.contains(fileExtension.toUpperCase());
    }

    public static String toHex(String[] rgbArr) {

        String hex = "#";

        for (int i = 0; i < 3; i++) {

            int rgb = Integer.parseInt(rgbArr[i]);
            StringBuilder builder = new StringBuilder(Integer.toHexString(rgb & 0xff));
            while (builder.length() < 2) {
                builder.append("0");
            }
            hex = hex.concat(builder.toString().toUpperCase());
        }

        return hex;
    }

    public static <T, R> PaginatedResponse<R> getPaginatedResponse(Page<T> pageObject, int page, int pageSize, List<R> data) {

        long totalRecords = pageObject.getTotalElements();
        long totalPages = pageObject.getTotalPages();
        boolean isLast = pageObject.isLast();
        boolean isFirst = pageObject.isFirst();

        return PaginatedResponse.<R>builder()
                .totalRecords(totalRecords)
                .totalPages(totalPages)
                .page(page)
                .pageSize(pageSize)
                .isLast(isLast)
                .isFirst(isFirst)
                .content(data)
                .build();
    }

    public AuthUser getLoggedInUser() {

        AppAuthenticationToken authentication = (AppAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            String email = authentication.getPrincipal().toString();
            UserType userType = authentication.getUserType();
            log.info("LOGGED INFO -> {},{}", userType, email);

            AuthUser authUser = authUserRepository.findByEmail(email)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found"));

            authUser.setLoggedInUserType(userType);

            return authUser;
        }

        return null;
    }

    /*@SneakyThrows
    public String convertImageFileToBase64(File file) {
        byte[] fileContent = FileUtils.readFileToByteArray(file);
        return Base64.getEncoder().encodeToString(fileContent);
    }

    @SneakyThrows
    public File convertBase64ToImageFile(String base64) {
        byte[] imageBytes = Base64.getDecoder().decode(base64);
        File file = new File("");
        FileUtils.writeByteArrayToFile(file, imageBytes);
        return file;
    }*/

    public String generateTransactionId() {
        int length = 16;
        SecureRandom random = new SecureRandom();
        String pattern = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

        StringBuilder sb = new StringBuilder();
        sb.append("SWID-");

        while (length > 0) {
            length--;
            sb.append(pattern.charAt(random.nextInt(pattern.length())));
        }

        sb.append("-");
        sb.append(UtilityService.getTransactionSuffix());

        String transactionRef = sb.toString();

        /*Optional<Transaction> transaction = transactionRepository.findByTransactionRef(transactionRef);
        if (transaction.isPresent()) {
            this.generateTransactionId();
        }*/

        return transactionRef;
    }

    public static String toNumberFormat(Object value) {
        return NumberFormat.getInstance().format(value);
    }

    public static <T> Collector<T, ?, T> toSingleElement(T defaultValue) {
        return Collectors.collectingAndThen(
                Collectors.toList(),
                list -> {
                    if (list.size() != 1) {
                        if (list.size() == 0) {
                            return defaultValue;
                        }
                        throw new IllegalStateException();
                    }
                    return list.get(0);
                }
        );
    }

}
