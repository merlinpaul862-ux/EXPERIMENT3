
#include<stdio.h>
#include<malloc.h>
#include<stdlib.h>
struct Node
{
 int data;
 //self referential pointer
 struct Node *next;
}* start=NULL, *ptr;
// function prototype
void create_list(int d);
void display();
void insertbegin(int d);
void insertbetween(int t, int v);
void deleteend();
void deletebegin();
void deleteBetween(int target);
void search(int d);
void count(int d);
int main()
{
 int choice, n,val,i;
 int running = 1;
 printf("\n---------------------------------------------------------------------------------------------------------\n\n");
 while(running){
 printf("1. Create a list(insert at the end)\n");
 printf("2. Insertion at the begining\n");
 printf("3. Insertion in between - before/after\n");
 printf("4. Deletion at the end\n");
 printf("5. Deletion in the begining\n");
 printf("6. Deletion index/before/after\n");
 printf("7. Search a given node in the list\n");
 printf("8. Count a given node in the list\n");
 printf("9. Display the contents of the list\n");
 printf("10.Quit\n\n");
 printf("Enter your choice:");
 scanf("%d",&choice);
 switch(choice){
 case 1:printf("Enter number of nodes for the linked list: ");
 scanf("%d",&n);
 for (i=0;i<n;i++)
 {
 printf("Enter the value to be added to the node:");
 scanf("%d",&val);
 create_list(val);
 }
 break;
 case 2:
 int d;
 printf("Enter the value to be inserted at begining: ");
 scanf("%d",&d);
 insertbegin(d);
 break;
 case 3:
 int t,v;
 printf("Enter the node ''After'' which insertion will happen (position): ");
 scanf("%d",&t);
 printf("Enter the value: ");
 scanf("%d",&v);
 insertbetween(t,v);
 break;
 case 4:
 deleteend();
 break;
 case 5:
 deletebegin();
 break;
 case 6:
 int b;
 printf("Enter the position 'After' which deletion will happen: ");
 scanf("%d",&b);
 deleteBetween(b);
 break;
 case 7:
 int e;
 printf("Enter the value that is to be searched: ");
 scanf("%d",&e);
 search(e);
 break;
 case 8:
 int f;
 printf("Enter the value that is to be counted: ");
 scanf("%d",&f);
 count(f);
 break;
 case 9:display();
 break;
 case 10:
 printf("Exiting");
 running = 0;
 break;
 default: printf("invalid choice\n");
 }//end of switch
 printf("\n---------------------------------------------------------------------------------------------------------\n\n");
 }//end of while
}//end of main
void create_list(int d){
struct Node *temp;
temp= malloc(sizeof(struct Node));
temp-> data=d;
temp-> next=NULL;
if(start==NULL)
 start=temp;
else {//traversing
 ptr=start;
 while(ptr->next!=NULL){
 ptr=ptr->next;
 }
 ptr->next=temp;
}
}//end of void create list
void display(){
if(start==NULL)
 printf("warning: linked list is empty");
 else {//traversing
 ptr=start;
 while(ptr!=NULL){
 printf("The node value is:%d\n",ptr->data);
 ptr=ptr->next;
 }
 }
}
void search(int d) {
 struct Node *ptr = start;
 while (ptr != NULL) {
 if (ptr->data == d) {
 printf("Found '%d'\n", d);
 return;
 }
 ptr = ptr->next;
 }
 printf("%d not found\n", d);
}
void insertbegin(int d){
 struct Node *temp;
 temp= malloc(sizeof(struct Node));
 temp-> data=d;
 temp -> next = start;
 start = temp;
}
void deletebegin(){
 if (start == NULL) {
 printf("List is empty\n");
 return;
 }
 ptr = start;
 printf("The deleted element is: %d\n", ptr->data);
 start = start->next;
 free(ptr);
}
void deleteend(){
 struct Node *prev;
 ptr = start;
 while(ptr->next!=NULL){
 prev = ptr;
 ptr=ptr->next;
 }
 prev->next=NULL;
 printf("Element deleted : %d",ptr->data);
 free(ptr);
}
void count(int d) {
 int counter = 0;
 struct Node *ptr = start;
 while (ptr != NULL) {
 if (ptr->data == d) {
 counter = counter + 1;
 }
 ptr = ptr->next;
 }
 printf("%d count is: %d\n", d, counter);
}
void insertbetween(int t, int v) {
 struct Node* newNode = malloc(sizeof(struct Node));
 newNode->data = v;
 newNode->next = NULL;
 struct Node* ptr = start;
 while (ptr != NULL) {
 if (ptr->data == t) {
 newNode->next = ptr->next;
 ptr->next = newNode;
 printf("Inserted %d after %d\n", v, t);
 return;
 }
 ptr = ptr->next;
 }
 printf("Value %d not found in the list.\n", t);
}
void deleteBetween(int target) {
 struct Node *ptr = start;
 struct Node *prev = NULL;
 // Traverse to find the node
 while (ptr != NULL && ptr->data != target) {
 prev = ptr;
 ptr = ptr->next;
 }
 // If node not found
 if (ptr == NULL) {
 printf("Value %d not found in the list.\n", target);
 return;
 }
 // Delete the node
 prev->next = ptr->next;
 printf("Deleted node with value: %d\n", ptr->data);
 free(ptr);
}
