package com.omni.GenerateRequestTime;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.omni.GenerateRequestTime.entity.AccountHolder;
import com.omni.GenerateRequestTime.service.MiddleWareServiceImpl;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MiddleWareServiceImplTest {

    @TempDir
    Path tempDir; // Temporary directory injected by JUnit

    private File testFile;
    private MiddleWareServiceImpl service;
    private ObjectMapper realMapper;

    @BeforeEach
    void setup() {
        testFile = tempDir.resolve("AccountHolders.json").toFile();
        realMapper = new ObjectMapper();
        service = new MiddleWareServiceImpl(testFile.getAbsolutePath(), realMapper);
    }

    @Test
    void defaultConstructor_initializesFields() {
        MiddleWareServiceImpl instance = new MiddleWareServiceImpl();
        assertNotNull(instance);
        // Just call to ensure no exceptions (file probably doesn't exist)
        assertDoesNotThrow(instance::readAccountHolders);
    }

    @Test
    void readAccountHolders_fileDoesNotExist_returnsEmptyList() {
        assertFalse(testFile.exists());
        List<AccountHolder> list = service.readAccountHolders();
        assertNotNull(list);
        assertTrue(list.isEmpty());
    }

    @Test
    void readAccountHolders_fileExistsWithValidJson_returnsList() throws Exception {
        String json = """
                [
                  {
                    "id":1,
                    "name":"John Doe",
                    "accountType":"Savings",
                    "phone":1234567890,
                    "requestTime":"2025-09-12T10:00:00"
                  },
                  {
                    "id":2,
                    "name":"Jane Smith",
                    "accountType":"Checking",
                    "phone":9876543210,
                    "requestTime":"2025-09-12T11:00:00"
                  }
                ]
                """;

        try (FileWriter fw = new FileWriter(testFile)) {
            fw.write(json);
        }

        assertTrue(testFile.exists());

        List<AccountHolder> holders = service.readAccountHolders();

        assertEquals(2, holders.size());
        assertEquals("John Doe", holders.get(0).getName());
        assertEquals("Checking", holders.get(1).getAccountType());
    }

    @Test
    void readAccountHolders_fileExistsWithMalformedJson_throwsRuntimeException() throws Exception {
        try (FileWriter fw = new FileWriter(testFile)) {
            fw.write("invalid json content");
        }

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.readAccountHolders());
        assertTrue(ex.getMessage().contains("Error reading json file"));
        assertNotNull(ex.getCause());
    }

    @Test
    void writeAccountHolder_writesFileSuccessfully_andReadWorks() {
        AccountHolder holder = new AccountHolder(100L, "Alice", "Current", 1112223333L, "2025-09-12T09:30:00");
        List<AccountHolder> listToWrite = List.of(holder);

        service.writeAccountHolder(listToWrite);

        assertTrue(testFile.exists());

        List<AccountHolder> holdersRead = service.readAccountHolders();

        assertEquals(1, holdersRead.size());
        assertEquals("Alice", holdersRead.get(0).getName());
        assertEquals("Current", holdersRead.get(0).getAccountType());
    }

    @Test
    void writeAccountHolder_whenMapperThrowsException_shouldThrowRuntimeException() throws Exception {
        // Mock ObjectWriter to throw exception on write
        var mockWriter = mock(com.fasterxml.jackson.databind.ObjectWriter.class);
        doThrow(new RuntimeException("Mocked write exception")).when(mockWriter).writeValue(any(File.class), any());

        // Mock ObjectMapper to return mocked ObjectWriter
        var mockMapper = mock(ObjectMapper.class);
        when(mockMapper.writerWithDefaultPrettyPrinter()).thenReturn(mockWriter);

        // Create service with mock mapper and real testFile path
        MiddleWareServiceImpl brokenService = new MiddleWareServiceImpl(testFile.getAbsolutePath(), mockMapper);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> brokenService.writeAccountHolder(List.of(new AccountHolder())));
        assertTrue(ex.getMessage().contains("Error Writing json file"));
        assertNotNull(ex.getCause());
    }
}
